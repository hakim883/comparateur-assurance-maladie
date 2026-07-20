import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Canton, InsurancePlan, PlanFilter, PlanType } from '../models/insurance-plan.model';

@Injectable({ providedIn: 'root' })
export class InsurancePlanService {
  private readonly baseUrl = `${environment.apiBaseUrl}/plans`;
  private readonly metadataUrl = `${environment.apiBaseUrl}/metadata`;

  constructor(private http: HttpClient) {}

  listPlans(filter: PlanFilter): Observable<InsurancePlan[]> {
    let params = new HttpParams();
    if (filter.canton) {
      params = params.set('canton', filter.canton);
    }
    if (filter.type) {
      params = params.set('type', filter.type);
    }
    if (filter.minDeductible !== null && filter.minDeductible !== undefined) {
      params = params.set('minDeductible', filter.minDeductible);
    }
    if (filter.maxDeductible !== null && filter.maxDeductible !== undefined) {
      params = params.set('maxDeductible', filter.maxDeductible);
    }
    return this.http.get<InsurancePlan[]>(this.baseUrl, { params });
  }

  getPlan(id: number): Observable<InsurancePlan> {
    return this.http.get<InsurancePlan>(`${this.baseUrl}/${id}`);
  }

  comparePlans(ids: number[]): Observable<InsurancePlan[]> {
    const params = new HttpParams().set('ids', ids.join(','));
    return this.http.get<InsurancePlan[]>(`${this.baseUrl}/compare`, { params });
  }

  getCantons(): Observable<Canton[]> {
    return this.http.get<Canton[]>(`${this.metadataUrl}/cantons`);
  }

  getPlanTypes(): Observable<PlanType[]> {
    return this.http.get<PlanType[]>(`${this.metadataUrl}/plan-types`);
  }
}
