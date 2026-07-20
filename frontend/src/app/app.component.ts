import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { PlanComparisonComponent } from './components/plan-comparison/plan-comparison.component';
import { PlanFilterComponent } from './components/plan-filter/plan-filter.component';
import { PlanListComponent } from './components/plan-list/plan-list.component';
import { InsurancePlan, PlanFilter } from './models/insurance-plan.model';
import { InsurancePlanService } from './services/insurance-plan.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, PlanFilterComponent, PlanListComponent, PlanComparisonComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  plans: InsurancePlan[] = [];
  comparisonPlans: InsurancePlan[] = [];
  selectedIds = new Set<number>();
  filter: PlanFilter = { canton: '', type: '', minDeductible: null, maxDeductible: null };

  loading = false;
  errorMessage = '';
  showComparison = false;

  constructor(private planService: InsurancePlanService) {}

  ngOnInit(): void {
    this.loadPlans();
  }

  loadPlans(): void {
    this.loading = true;
    this.errorMessage = '';
    this.planService.listPlans(this.filter).subscribe({
      next: plans => {
        this.plans = plans;
        this.loading = false;
      },
      error: () => {
        this.errorMessage =
          "Impossible de contacter le serveur. Vérifiez que le backend Spring Boot tourne sur le port 8080.";
        this.loading = false;
      }
    });
  }

  onFilterChange(filter: PlanFilter): void {
    this.filter = filter;
    this.loadPlans();
  }

  onSelectionChange(selected: Set<number>): void {
    this.selectedIds = selected;
  }

  compareSelected(): void {
    if (this.selectedIds.size < 2) {
      return;
    }
    this.planService.comparePlans(Array.from(this.selectedIds)).subscribe({
      next: plans => {
        this.comparisonPlans = plans;
        this.showComparison = true;
      },
      error: () => {
        this.errorMessage = 'Impossible de comparer ces offres pour le moment.';
      }
    });
  }

  removeFromComparison(id: number): void {
    this.comparisonPlans = this.comparisonPlans.filter(p => p.id !== id);
    const updated = new Set(this.selectedIds);
    updated.delete(id);
    this.selectedIds = updated;
    if (this.comparisonPlans.length === 0) {
      this.showComparison = false;
    }
  }

  closeComparison(): void {
    this.showComparison = false;
  }
}
