import { Component, OnInit } from '@angular/core';
import { Router, ActivatedRoute } from '@angular/router';
import { MedicoDetalhe } from 'src/app/models/medico.model';
import { MedicoService } from 'src/app/services/medico.service';

@Component({
  selector: 'icl-exibir-medicos',
  templateUrl: './exibir-medicos.component.html',
  styleUrls: ['./exibir-medicos.component.css']
})
export class ExibirMedicosComponent implements OnInit {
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

  exibirAgenda(medico: MedicoDetalhe) {
    this.router.navigate(['agenda', medico.id], {relativeTo: this.route});
  }

}
