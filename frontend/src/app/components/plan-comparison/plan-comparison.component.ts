import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { InsurancePlan } from '../../models/insurance-plan.model';

@Component({
  selector: 'app-plan-comparison',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './plan-comparison.component.html',
  styleUrl: './plan-comparison.component.css'
})
export class PlanComparisonComponent {
  @Input() plans: InsurancePlan[] = [];
  @Output() remove = new EventEmitter<number>();
  @Output() close = new EventEmitter<void>();

  typeLabel(type: string): string {
    return type === 'BASIC' ? 'Base (LAMal)' : 'Complémentaire (LCA)';
  }

  cheapestPremiumId(): number | null {
    if (this.plans.length === 0) {
      return null;
    }
    return this.plans.reduce((min, p) => (p.monthlyPremium < min.monthlyPremium ? p : min)).id;
  }
}
