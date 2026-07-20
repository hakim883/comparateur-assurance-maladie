export type PlanType = 'BASIC' | 'SUPPLEMENTARY';

export type Canton = 'GE' | 'VD' | 'ZH' | 'BE';

export interface InsurancePlan {
  id: number;
  insurerName: string;
  type: PlanType;
  name: string;
  canton: Canton;
  monthlyPremium: number;
  deductible: number;
  coverageDescription: string;
}

export interface PlanFilter {
  canton?: Canton | '';
  type?: PlanType | '';
  minDeductible?: number | null;
  maxDeductible?: number | null;
}
