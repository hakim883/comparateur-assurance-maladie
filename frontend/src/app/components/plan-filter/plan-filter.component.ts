import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Canton, PlanFilter, PlanType } from '../../models/insurance-plan.model';
import { InsurancePlanService } from '../../services/insurance-plan.service';

@Component({
  selector: 'app-plan-filter',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './plan-filter.component.html',
  styleUrl: './plan-filter.component.css'
})
export class PlanFilterComponent implements OnInit {
  @Input() filter: PlanFilter = { canton: '', type: '', minDeductible: null, maxDeductible: null };
  @Output() filterChange = new EventEmitter<PlanFilter>();

  cantons: Canton[] = [];
  planTypes: PlanType[] = [];

  readonly deductibleOptions = [300, 500, 1000, 1500, 2000, 2500];

  constructor(private planService: InsurancePlanService) {}

  ngOnInit(): void {
    this.planService.getCantons().subscribe(cantons => (this.cantons = cantons));
    this.planService.getPlanTypes().subscribe(types => (this.planTypes = types));
  }

  applyFilters(): void {
    this.filterChange.emit({ ...this.filter });
  }

  resetFilters(): void {
    this.filter = { canton: '', type: '', minDeductible: null, maxDeductible: null };
    this.applyFilters();
  }
}
