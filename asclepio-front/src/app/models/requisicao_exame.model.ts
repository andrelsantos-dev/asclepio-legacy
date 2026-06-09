export class RequisicaoExame {
    id?: number;
    consulta?: number;
    medico_nome?: string;
    paciente_nome?: string;
    data_criacao?: Date;
    itens?: ItemRequisicaoExame[];
}

export class ItemRequisicaoExame {
    id?: number;
    requisicao_exame?: number;
    exame?: number;
    exame_nome?: string;
    laudo?: string;
}
