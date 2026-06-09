import { Component, OnInit, OnDestroy } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { MedicoService } from 'src/app/services/medico.service';
import { MedicoDetalhe } from 'src/app/models/medico.model';

@Component({
  selector: 'icl-manter-medico',
  templateUrl: './manter-medico.component.html',
  styleUrls: ['./manter-medico.component.css']
})
export class ManterMedicoComponent implements OnInit {
  medicos: MedicoDetalhe[];

  constructor(private router: Router,
     private route: ActivatedRoute,
     private cadastroService: MedicoService) { }

  ngOnInit() {
    this.recarregarListaMedicos();
  }

  private recarregarListaMedicos() {
    this.cadastroService.getMedicos()
      .subscribe( data => {
          this.medicos = data.result;
      });
  }

  adicionarMedico() {
    this.router.navigate(['novo'], {relativeTo: this.route});
  }

  removerMedico(medico: MedicoDetalhe) {
    this.cadastroService.removerMedico(medico.id)
    .subscribe( data => {
      this.recarregarListaMedicos();
    });
  }

  exibirAgenda(medico: MedicoDetalhe) {
    this.router.navigate(['agenda', medico.id], {relativeTo: this.route});
  }

  editarMedico(medico: MedicoDetalhe) {
    this.router.navigate([medico.id], {relativeTo: this.route});
  }
}
