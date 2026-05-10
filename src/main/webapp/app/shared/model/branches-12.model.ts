export interface IBranches12 {
  id?: string;
  seqNo?: number | null;
  fiveElement?: string | null;
  solarName?: string | null;
  hiddenStems?: string | null;
  boneWeight?: number | null;
}

export class Branches12 implements IBranches12 {
  constructor(
    public id?: string,
    public seqNo?: number | null,
    public fiveElement?: string | null,
    public solarName?: string | null,
    public hiddenStems?: string | null,
    public boneWeight?: number | null,
  ) {}
}
