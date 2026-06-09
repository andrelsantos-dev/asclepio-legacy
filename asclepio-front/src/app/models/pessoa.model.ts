import { Endereco } from './endereco.model';

export class Pessoa {
    id?: number;
    nome?: string;
    cpf?: string;
    telefoneCelular?: string;
    telefoneTrabalho?: string;
    telefoneCasa?: string;
    email?: string;
    observacao?: string;
    dataNascimento?: string;
    endereco?: Endereco;
}
