import { CalendarEvent, EventColor } from 'calendar-utils';

export interface Reserva extends CalendarEvent {
    medico?: number;
    paciente?: number;
    medico_nome?: string;
    paciente_nome?: string;
    descricao?: string;
    tipo?: string;
    bloqueio?: boolean;
    almoco?: boolean;
    data?: string;
    inicio?: string;
    fim?: string;
    inicioTime?: string;
    fimTime?: string;
}

export enum reservaEnum {
    DELETE,
    UPDATE,
    SHOW,
    CREATE
}

