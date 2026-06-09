export class Prescricao {
    id?: number;
    consulta?: number;
    descricao?: string;
    medico_nome?: string;
    paciente_nome?: string;
    data_criacao?: Date;
    itens?: ItemPrescricao[];
}

export class ItemPrescricao {
    id?: number;
    prescricao?: number;
    medicamento?: number;
    medicamento_nome?: string;
    unidade?: string;
    posologia?: string;
    quantidade?: number;
}
