import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { Medicamento } from 'src/app/models/medicamento.model';
import { Router, ActivatedRoute } from '@angular/router';
import { ToastrService } from 'ngx-toastr';
import { AuxiliarService } from 'src/app/services/auxiliar.service';

@Component({
  selector: 'icl-manter-medicamento',
  templateUrl: './manter-medicamento.component.html',
  styleUrls: ['./manter-medicamento.component.css']
})
export class ManterMedicamentoComponent implements OnInit {
  medicamentos: Medicamento[];

  query: string;
  parametro: string;
  paginaAtual = 1;
  totalItems = 0;
  maxSize = 5;


  pageChanged(event: any): void {
    this.paginaAtual = event.page ? event.page : 1;
    this.recarregarLista();
  }

  constructor(private router: Router,
     private route: ActivatedRoute,
     private auxiliarService: AuxiliarService,
     private cdr: ChangeDetectorRef,
     private toastr: ToastrService) { }

  ngOnInit() {
      this.auxiliarService.getTotalMedicamentos().subscribe(
        data => {
          this.totalItems = data.result;
          this.recarregarLista();
        }
      );

  }

  private recarregarLista() {
    this.auxiliarService.getMedicamentos(this.paginaAtual - 1, this.query)
      .subscribe( data => {
          this.medicamentos = data.result;
      }, error => {throw error; });
  }

  adicionar() {
    this.router.navigate(['novo'], {relativeTo: this.route});
  }

  buscar() {
    this.query = this.parametro;
    this.paginaAtual = 1;
    this.recarregarLista();
    this.cdr.detectChanges();
  }

  remover(id: number) {
    this.auxiliarService.removerMedicamento(id)
    .subscribe( data => {
      this.recarregarLista();
    });
  }

  editar(id: number) {
    this.router.navigate([id], {relativeTo: this.route});
  }
}
