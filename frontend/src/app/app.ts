import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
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
  protected left: number | null = null;
  protected right: number | null = null;
  protected operation: CalculationOperation = 'ADD';
  protected readonly result = signal<number | null>(null);
  protected readonly errorMessage = signal<string | null>(null);

  private readonly calculationApi = inject(CalculationApiService);

  protected calculate(): void {
    if (this.left === null || this.right === null) {
      return;
    }

    const request: CalculationRequest = {
      operation: this.operation,
      left: this.left,
      right: this.right,
    };

    this.errorMessage.set(null);
    this.result.set(null);
    this.calculationApi.calculate(request).subscribe({
      next: (response) => this.result.set(response.result),
      error: () => this.errorMessage.set('Не вдалося виконати обчислення.'),
    });
  }
}
