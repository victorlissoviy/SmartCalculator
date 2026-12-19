import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { finalize } from 'rxjs';
import { CalculationApiService } from './calculation-api.service';
import type { CalculationOperation, CalculationRequest } from './calculation-api.service';

/** Calculator form state and presentation logic. */
@Component({
  imports: [FormsModule],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly operations: readonly CalculationOperation[] = [
    'ADD',
    'SUBTRACT',
    'MULTIPLY',
    'DIVIDE',
  ];
  protected readonly operationLabels: Record<CalculationOperation, string> = {
    ADD: 'Додавання (+)',
    SUBTRACT: 'Віднімання (−)',
    MULTIPLY: 'Множення (×)',
    DIVIDE: 'Ділення (÷)',
  };
  protected left: string | null = null;
  protected right: string | null = null;
  protected operation: CalculationOperation = 'ADD';
  protected readonly result = signal<string | null>(null);
  protected readonly errorMessage = signal<string | null>(null);
  protected readonly isCalculating = signal(false);

  private readonly calculationApi = inject(CalculationApiService);

  protected calculate(): void {
    if (
      this.isCalculating() ||
      this.left === null ||
      this.right === null ||
      this.left.trim().length === 0 ||
      this.right.trim().length === 0
    ) {
      return;
    }

    const request: CalculationRequest = {
      operation: this.operation,
      left: this.left,
      right: this.right,
    };

    this.errorMessage.set(null);
    this.result.set(null);
    this.isCalculating.set(true);
    this.calculationApi
      .calculate(request)
      .pipe(finalize(() => this.isCalculating.set(false)))
      .subscribe({
        next: (response) => this.result.set(response.result),
        error: (error: unknown) => this.errorMessage.set(getCalculationErrorMessage(error)),
      });
  }
}

/** Uses a valid problem detail from the server or a safe user-facing fallback. */
function getCalculationErrorMessage(error: unknown): string {
  const fallback = 'Не вдалося виконати обчислення. Перевірте з’єднання та спробуйте ще раз.';
  if (!(error instanceof HttpErrorResponse)) {
    return fallback;
  }

  return getProblemDetail(error.error) ?? fallback;
}

/** Reads a non-empty `detail` field only from an object-shaped API response. */
function getProblemDetail(response: unknown): string | null {
  if (typeof response !== 'object' || response === null || !('detail' in response)) {
    return null;
  }

  const detail = response.detail;
  return typeof detail === 'string' && detail.trim().length > 0 ? detail : null;
}
