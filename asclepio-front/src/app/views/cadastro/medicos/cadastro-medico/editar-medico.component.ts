import { Component, OnInit, AfterViewInit } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { Medico } from 'src/app/models/medico.model';
import { MedicoService } from 'src/app/services/medico.service';
import { Router, ActivatedRoute, Params } from '@angular/router';

@Component({
  selector: 'icl-cadastro-medico',
  templateUrl: './cadastro-medico.component.html'
})
export class EditarMedicoComponent implements OnInit, AfterViewInit {
  medicoForm: FormGroup;
  private id: number;
  podeEditar = false;

  constructor(private cadastroService: MedicoService,
    private router: Router,
    private route: ActivatedRoute) { }

  ngOnInit() {
    this.initForm();
  }

  ngAfterViewInit() {

    this.route.params
      .subscribe(
        (params: Params) => {
          this.id = +params['id'];
          this.cadastroService.getMedicoPeloId(this.id)
            .subscribe(data => {
              const medico: Medico = data.result;
              this.medicoForm.reset();
              this.medicoForm.patchValue(medico);
            });
        }
      );
  }

  private initForm() {
    this.medicoForm = new FormGroup({
      id: new FormControl(null)
    });
  }


  onSubmit() {
    const medico: Medico = this.medicoForm.value;
    this.cadastroService.atualizarMedico(medico, this.id)
      .subscribe(data => {
        this.router.navigate(['/cadastro/medico']);
      },
        error => {
          alert(error);
        });
  }

}
