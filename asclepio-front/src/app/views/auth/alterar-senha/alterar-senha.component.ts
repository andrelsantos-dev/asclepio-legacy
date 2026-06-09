import { Component, OnInit } from '@angular/core';
import { FormGroup, FormControl, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { AuthService } from '../auth.service';
import { ToastrService } from 'ngx-toastr';
import { AlterarSenhaUser } from 'src/app/models/auth';
import { log } from 'util';

@Component({
  selector: 'icl-alterar-senha',
  templateUrl: './alterar-senha.component.html',
  styleUrls: ['./alterar-senha.component.css']
})
export class AlterarSenhaComponent implements OnInit {
  alterarSenhaForm: FormGroup;
  username: string;

  constructor(private authService: AuthService,
    private route: ActivatedRoute,
    private router: Router,
    private toastr: ToastrService) { }

  onSubmit() {
    if ( this.alterarSenhaForm.dirty && this.alterarSenhaForm.valid) {
      const dto: AlterarSenhaUser = this.alterarSenhaForm.value;
      dto.username = this.username;
      this.authService.alterarSenha(dto).subscribe(
        data => {
          if (data.success) {
            this.authService.logout();
            this.toastr.success('Senha Alterada com sucesso');
            this.router.navigate(['/login']);
          } else {
            this.toastr.error(data.message);
          }
        }
      );
  } else {
    this.toastr.error('Dados Incorretos');
  }
}

  ngOnInit() {
    this.username = this.authService.currentUserValue.username;

    this.alterarSenhaForm = new FormGroup({
      'username' : new FormControl(null),
      'password' : new FormControl(null, [Validators.required]),
      'check_password' : new FormControl(null, [Validators.required]),
      'new_password' : new FormControl(null, [Validators.required])
    });
  }
}
