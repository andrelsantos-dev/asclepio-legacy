export class User {
    id?: number;
    pessoa?: number;
    nome?: string;
    username?: string;
    token?: string;
    roles?: string[];
}

export interface LoginUser {
    username: string;
    password: string;
}

export interface AlterarSenhaUser {
    username?: string;
    password: string;
    check_password: string;
    new_password: string;
}
