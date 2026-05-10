export interface IStems10 {
  id?: number;
  seqNo?: number | null;
  name?: string | null;
  emolument?: string | null;
  lodging?: string | null;
  fiveElement?: string | null;
}

export class Stems10 implements IStems10 {
  constructor(
    public id?: number,
    public seqNo?: number | null,
    public name?: string | null,
    public emolument?: string | null,
    public lodging?: string | null,
    public fiveElement?: string | null,
  ) {}
}
