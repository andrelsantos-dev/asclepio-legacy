import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { PacienteAtendimentoComponent } from './paciente-atendimento/paciente-atendimento.component';
import { ExibirPacientesComponent } from './historicos/exibir-pacientes/exibir-pacientes.component';
import { PacienteHistoricoComponent } from './historicos/paciente-historico/paciente-historico.component';

const routes: Routes = [{
  path: '',
  data: {
    title: 'Atendimento'
  },
  children: [
    {
      path: 'consulta/:id',
      component: PacienteAtendimentoComponent,
      data: {
        title: 'Consulta Medica'
      }
    },
    {
      path: 'paciente',
      component: ExibirPacientesComponent,
      data: {
        title: 'Quadro de Pacientes'
      }
    },
    {
      path: 'paciente/:id',
      component: PacienteHistoricoComponent,
      data: {
        title: 'Historico Médico'
      }
    }
  ]
  }];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class ConsultaRoutingModule { }
