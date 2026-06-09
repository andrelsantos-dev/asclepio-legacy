import { Pessoa } from './pessoa.model';

export class Paciente extends Pessoa {
    convenio?: string;
    validade_convenio?: string;
    nome_exibicao?: string;
}

export class PacienteDetalhe {
    id?: number;
    nome?: string;
    telefoneCelular?: string;
    dataNascimento?: string;
    cpf?: string;
}

