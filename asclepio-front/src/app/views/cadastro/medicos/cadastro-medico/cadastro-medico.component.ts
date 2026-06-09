import { Component, OnInit } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { Medico } from 'src/app/models/medico.model';
import { MedicoService } from 'src/app/services/medico.service';
import { Router } from '@angular/router';

@Component({
  selector: 'icl-cadastro-medico',
  templateUrl: './cadastro-medico.component.html'
})
export class CadastroMedicoComponent implements OnInit {
  medicoForm: FormGroup;

  constructor(private cadastroService: MedicoService, private router: Router) { }

  ngOnInit() {
    this.medicoForm = new FormGroup({});
  }

  onSubmit() {
    const medico: Medico = this.medicoForm.value;
    this.cadastroService.adicionarMedico(medico)
    .subscribe( data => {
      this.router.navigate(['/cadastro/medico']);
    });
  }

}
