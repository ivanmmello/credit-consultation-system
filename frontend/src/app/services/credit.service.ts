import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Credit } from '../models/credit.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CreditService {
  private apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getCreditsByNfse(numeroNfse: string): Observable<Credit[]> {
    return this.http.get<Credit[]>(`${this.apiUrl}/api/creditos/${numeroNfse}`)
      .pipe(catchError(this.handleError));
  }

  getCreditByNumber(numeroCredito: string): Observable<Credit> {
    return this.http.get<Credit>(`${this.apiUrl}/api/creditos/credito/${numeroCredito}`)
      .pipe(catchError(this.handleError));
  }

  checkCreditExists(numeroCredito: string): Observable<boolean> {
    return this.http.get<boolean>(`${this.apiUrl}/api/creditos/credito/${numeroCredito}/exists`)
      .pipe(catchError(this.handleError));
  }

  countCreditsByNfse(numeroNfse: string): Observable<number> {
    return this.http.get<number>(`${this.apiUrl}/api/creditos/${numeroNfse}/count`)
      .pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse) {
    let errorMessage = 'Erro desconhecido';
    
    if (error.error instanceof ErrorEvent) {
      errorMessage = `Erro: ${error.error.message}`;
    } else {
      errorMessage = error.error?.message || `Erro ${error.status}: ${error.statusText}`;
    }
    
    return throwError(() => errorMessage);
  }
}