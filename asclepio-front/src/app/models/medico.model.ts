import { Pessoa } from './pessoa.model';

export class Medico extends Pessoa {
    conselho?: number;
    ocupacao?: number;
    registro?: string;
}

export class MedicoDetalhe {
    id?: number;
    conselhoNome?: string;
    ocupacaoNome?: string;
    telefoneCelular?: string;
    registro?: string;
    nome?: string;
}
