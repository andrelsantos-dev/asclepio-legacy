import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import {NgxPrintModule} from 'ngx-print';

import { ConsultaRoutingModule } from './consulta-routing.module';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { TabsModule } from 'ngx-bootstrap/tabs';
import { NgSelectModule } from '@ng-select/ng-select';
import { NgxMaskModule } from 'ngx-mask';
import { PacienteAtendimentoComponent } from './paciente-atendimento/paciente-atendimento.component';
import { ConsultaComponent } from './consulta/consulta.component';
import { AnamneseComponent } from './anamnese/anamnese.component';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { PrescricaoComponent } from './prescricao/prescricao.component';
import { PrescricaoHistoricoComponent } from './historicos/prescricao-historico/prescricao-historico.component';
import { PacienteHistoricoComponent } from './historicos/paciente-historico/paciente-historico.component';
import { ExibirPacientesComponent } from './historicos/exibir-pacientes/exibir-pacientes.component';
import { RequisicaoExameComponent } from './requisicao-exame/requisicao-exame.component';
import { RequisicaoHistoricoComponent } from './historicos/requisicao-historico/requisicao-historico.component';

@NgModule({
  declarations: [
    PacienteAtendimentoComponent,
    ConsultaComponent,
    AnamneseComponent,
    PrescricaoComponent,
    PrescricaoHistoricoComponent,
    AnamneseComponent,
    PacienteHistoricoComponent,
    ExibirPacientesComponent,
    RequisicaoExameComponent,
    RequisicaoHistoricoComponent
],
  imports: [
    CommonModule,
    ConsultaRoutingModule,
    ReactiveFormsModule,
    FormsModule,
    TabsModule.forRoot(),
    NgSelectModule,
    NgxMaskModule.forRoot(),
    NgbModule,
    NgxPrintModule
  ]
})
export class ConsultaModule { }
