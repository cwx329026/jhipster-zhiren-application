export interface ISolarTime {
  id?: number;
  seqNo?: number | null;
  solarName?: string | null;
  solarTime?: string | null;
  lunarTime?: string | null;
}

export class SolarTime implements ISolarTime {
  constructor(
    public id?: number,
    public seqNo?: number | null,
    public solarName?: string | null,
    public solarTime?: string | null,
    public lunarTime?: string | null,
  ) {}
}
