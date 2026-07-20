import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { InsurancePlan } from '../../models/insurance-plan.model';

@Component({
  selector: 'app-plan-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './plan-list.component.html',
  styleUrl: './plan-list.component.css'
})
export class PlanListComponent {
  @Input() plans: InsurancePlan[] = [];
  @Input() selectedIds: Set<number> = new Set<number>();
  @Input() maxSelection = 3;

  @Output() selectionChange = new EventEmitter<Set<number>>();

  isSelected(id: number): boolean {
    return this.selectedIds.has(id);
  }

  isSelectionLimitReached(id: number): boolean {
    return !this.isSelected(id) && this.selectedIds.size >= this.maxSelection;
  }

  toggleSelection(id: number, checked: boolean): void {
    const updated = new Set(this.selectedIds);
    if (checked) {
      if (updated.size >= this.maxSelection) {
        return;
      }
      updated.add(id);
    } else {
      updated.delete(id);
    }
    this.selectionChange.emit(updated);
  }

  typeLabel(type: string): string {
    return type === 'BASIC' ? 'Base (LAMal)' : 'Complémentaire (LCA)';
  }
}
