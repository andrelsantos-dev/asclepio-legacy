import { Component, OnInit, HostListener } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { AuthService } from '../auth.service';
import { ActivatedRoute, Router } from '@angular/router';
import { first } from 'rxjs/operators';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'icl-login',
  templateUrl: './login.component.html'
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  returnUrl: string;
  submitted = false;
  loading = false; // para exibir uma espera
  error: string; // sera exibido um texto em caso de erro
  capsOn: boolean;

  @HostListener('window:keyup', ['$event'])
  keyEvent(event: KeyboardEvent) {
    this.capsOn = event.getModifierState && event.getModifierState('CapsLock');
  }

  constructor(private authService: AuthService,
              private tostr: ToastrService,
              private route: ActivatedRoute,
              private router: Router) { }

  ngOnInit() {
    this.loginForm = new FormGroup({
      'username' : new FormControl(null, [Validators.required]),
      'password' : new FormControl(null, [Validators.required])
    });

    // para limpar os dados da sessao
    this.authService.logout();

    // desta forma caso ocorra um logout poderemos retorna para a mesma pagina apos o login
    this.returnUrl = this.route.snapshot.queryParams['returnUrl'] || '/';
  }

  onSubmit() {
    this.submitted = true;

    // verifica se o preenchimento ocorreu corretamente
    if (this.loginForm.invalid) {
      return;
   }

   this.loading = true;

   this.authService.login(this.loginForm.value)
          .pipe(first())
          .subscribe(
            data => {
              this.router.navigate([this.returnUrl]);
            },
            error => {
              this.tostr.error('Dados Invalidos');
              this.error = error;
              this.loading = false;
            }
          );

  }

}
