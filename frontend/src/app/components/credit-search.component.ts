import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CreditService } from '../services/credit.service';
import { Credit } from '../models/credit.model';

@Component({
  selector: 'app-credit-search',
  templateUrl: './credit-search.component.html',
  styleUrls: ['./credit-search.component.scss']
})
export class CreditSearchComponent {
  searchForm: FormGroup;
  credits: Credit[] = [];
  singleCredit: Credit | null = null;
  loading = false;
  error = '';
  searchType = 'nfse'; // 'nfse' ou 'credit'

  constructor(
    private fb: FormBuilder,
    private creditService: CreditService
  ) {
    this.searchForm = this.fb.group({
      searchValue: ['', [Validators.required, Validators.maxLength(50)]]
    });
  }

  onSearchTypeChange(type: string) {
    this.searchType = type;
    this.clearResults();
  }

  onSearch() {
    if (this.searchForm.invalid) return;

    const searchValue = this.searchForm.get('searchValue')?.value?.trim();
    if (!searchValue) return;

    this.loading = true;
    this.error = '';
    this.clearResults();

    if (this.searchType === 'nfse') {
      this.searchByNfse(searchValue);
    } else {
      this.searchByCredit(searchValue);
    }
  }

  private searchByNfse(numeroNfse: string) {
    this.creditService.getCreditsByNfse(numeroNfse).subscribe({
      next: (credits) => {
        this.credits = credits;
        this.loading = false;
      },
      error: (error) => {
        this.error = error;
        this.loading = false;
      }
    });
  }

  private searchByCredit(numeroCredito: string) {
    this.creditService.getCreditByNumber(numeroCredito).subscribe({
      next: (credit) => {
        this.singleCredit = credit;
        this.loading = false;
      },
      error: (error) => {
        this.error = error;
        this.loading = false;
      }
    });
  }

  private clearResults() {
    this.credits = [];
    this.singleCredit = null;
    this.error = '';
  }

  formatCurrency(value: number): string {
    return new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL'
    }).format(value);
  }

  formatDate(dateString: string): string {
    return new Date(dateString).toLocaleDateString('pt-BR');
  }
}