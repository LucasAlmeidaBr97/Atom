export enum Status {
  ACTIVE = "ACTIVE",
  INACTIVE = "INACTIVE"
}

export interface Plugin {
  id: number;
  name: string;
  price: number;
  status: Status;
  localImage?: string;
  commandActivate: string;
}

export interface UserPluginDTO {
  plugin: Plugin;
  enable: boolean;
  status: Status;
}