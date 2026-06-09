import { Injectable, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, config } from 'rxjs';
import { map } from 'rxjs/operators';
import { User, LoginUser, AlterarSenhaUser } from 'src/app/models/auth';
import { NavData, navItemsDoctor, navItems, navItemsRecepcionist } from 'src/app/_nav';
import { ApiResponse } from 'src/app/models/api.response';
import { Constantes } from 'src/app/models/select.values';

@Injectable({
    providedIn: 'root'
})
export class AuthService implements OnInit {
    private base_url = Constantes.baseUrl + 'auth';

    private currentUserSubject: BehaviorSubject<User>;
    public currentUser: Observable<User>;

    constructor(private http: HttpClient) {
        this.currentUserSubject = new BehaviorSubject<User>(JSON.parse(sessionStorage.getItem('currentUser')));
        this.currentUser = this.currentUserSubject.asObservable();
    }

    ngOnInit() {

    }

    public get currentUserValue(): User {
        return this.currentUserSubject.value;
    }

    login(loginUser: LoginUser) {
        return this.http.post<User>(this.base_url + '/signin', loginUser)
            .pipe(map(user => {
                if (user && user.token) {
                    sessionStorage.setItem('currentUser', JSON.stringify(user));
                    this.currentUserSubject.next(user);
                }
                return user;
            }));
    }

    alterarSenha(dto: AlterarSenhaUser): Observable<ApiResponse> {
        return this.http.post<ApiResponse>(this.base_url + '/changePassword', dto);
    }

    logout() {
        sessionStorage.removeItem('currentUser');
        this.currentUserSubject.next(null);
    }

    getNavegacacao(): NavData[] {
        let retorno: NavData[] = navItems;
        const user: User = this.currentUserSubject.value;

        if (user) {
            if (user.roles.indexOf('ROLE_DOCTOR') !== -1) {
                retorno = navItemsDoctor;
            } else if (user.roles.indexOf('ROLE_ADMIN') !== -1) {
                retorno = navItems;
            } else if (user.roles.indexOf('ROLE_RECEPCIONIST') !== -1) {
                retorno = navItemsRecepcionist;
            }
        }

        return retorno;
    }

    isMedico(): boolean {
        const user: User = this.currentUserSubject.value;
        return user.roles.indexOf('ROLE_DOCTOR') !== -1;
    }

    isRecepcionista(): boolean {
        const user: User = this.currentUserSubject.value;
        return user.roles.indexOf('ROLE_RECEPCIONIST') !== -1;
    }

}
