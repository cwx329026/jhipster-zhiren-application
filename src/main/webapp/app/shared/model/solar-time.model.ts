export interface ISolarTime {
  id?: string;
  seqNo?: number | null;
  solarTime?: string | null;
  lunarTime?: string | null;
}

export class SolarTime implements ISolarTime {
  constructor(
    public id?: string,
    public seqNo?: number | null,
    public solarTime?: string | null,
    public lunarTime?: string | null,
  ) {}
}
