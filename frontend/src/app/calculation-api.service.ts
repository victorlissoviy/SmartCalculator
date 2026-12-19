import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

/** Operation names accepted by the calculator server API. */
export type CalculationOperation = 'ADD' | 'SUBTRACT' | 'MULTIPLY' | 'DIVIDE';

/** JSON request shape expected by `POST /api/calculations`. */
export interface CalculationRequest {
  operation: CalculationOperation;
  left: number;
  right: number;
}

/** JSON response returned by the calculator server. */
export interface CalculationResponse {
  result: number;
}

/** Owns the typed HTTP boundary between the Angular application and calculator API. */
@Injectable({ providedIn: 'root' })
export class CalculationApiService {
  private readonly http = inject(HttpClient);

  /** Sends an arithmetic calculation and emits the result returned by the server. */
  calculate(request: CalculationRequest): Observable<CalculationResponse> {
    return this.http.post<CalculationResponse>('/api/calculations', request);
  }
}