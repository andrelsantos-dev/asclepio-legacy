import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpHandler, HttpRequest, HttpEvent } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { AuthService } from '../views/auth/auth.service';
import { catchError } from 'rxjs/operators';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
    constructor(private authService: AuthService) {}

    intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
        return next.handle(request);
        /*
        .pipe(
            catchError(
                error => {
                    if (error.status === 401) {
                        this.authService.logout();
                        location.reload(true);
                    }
                    const err = error.messaage || error.statusText;
                    return throwError(err);
                }
            )
        );*/
    }
}
