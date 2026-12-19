import { HttpClient } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

type CalculationOperation = 'ADD' | 'SUBTRACT' | 'MULTIPLY' | 'DIVIDE';

interface CalculationRequest {
  operation: CalculationOperation;
  left: number;
  right: number;
}

interface CalculationResponse {
  result: number;
}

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

  private readonly http = inject(HttpClient);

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
    this.http.post<CalculationResponse>('/api/calculations', request).subscribe({
      next: (response) => this.result.set(response.result),
      error: () => this.errorMessage.set('Не вдалося виконати обчислення.'),
    });
  }
}
