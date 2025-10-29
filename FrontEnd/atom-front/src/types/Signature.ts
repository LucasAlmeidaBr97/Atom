export enum Status {
  ACTIVE = "ACTIVE",
  INACTIVE = "INACTIVE",
}
export enum TypeSignature {
  COMMON = "COMMON",
  PREMIUM = "PREMIUM",
}

export interface User {
  id: number;
  nome: string;
  email: string;
}

export interface Signature {
  id: number;
  user: User;
  purchaseDate: string;   // ISO date string
  renewalDate: string;
  expirationDate: string;
  status: Status;
  typeSignature: TypeSignature;
}