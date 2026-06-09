import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { CadastroMedicoComponent } from './medicos/cadastro-medico/cadastro-medico.component';
import { ManterMedicoComponent } from './medicos/manter-medico/manter-medico.component';
import { EditarMedicoComponent } from './medicos/cadastro-medico/editar-medico.component';
import { ManterPacienteComponent } from './pacientes/manter-paciente/manter-paciente.component';
import { CadastroPacienteComponent } from './pacientes/cadastro-paciente/cadastro-paciente.component';
import { EditarPacienteComponent } from './pacientes/cadastro-paciente/editar-paciente.component';
import { AgendaComponent } from '../agenda/agenda.component';
import { ManterMedicamentoComponent } from './auxiliares/medicamentos/manter-medicamento/manter-medicamento.component';
import { CadastroMedicamentoComponent } from './auxiliares/medicamentos/cadastro-medicamento/cadastro-medicamento.component';
import { CadastroColaboradorComponent } from './colaboradores/cadastro-colaborador/cadastro-colaborador.component';
import { ManterColaboradorComponent } from './colaboradores/manter-colaborador/manter-colaborador.component';
import { EditarColaboradorComponent } from './colaboradores/cadastro-colaborador/editar-colaborador.component';
import { ExibirMedicosComponent } from './medicos/exibir-medicos/exibir-medicos.component';

const routes: Routes = [
  {
    path: '',
    data: {
      title: 'Cadastro'
    },
    children: [
      {
        path: 'medicamentos',
        component: ManterMedicamentoComponent,
        data: {
          title: 'Manter Medicamentos'
        }
      },
      {
        path: 'medicamentos/novo',
        component: CadastroMedicamentoComponent,
        data: {
          title: 'Novo Medicamento'
        }
      },
      {
        path: 'medicamentos/:id',
        component: CadastroMedicamentoComponent,
        data: {
          title: 'Editar Medicamento'
        }
      },
      {
        path: 'medico_lista',
        component: ExibirMedicosComponent,
        data: {
          title: 'Quadro de Medicos'
        }
      },
      {
        path: 'medico_lista/agenda/:id',
        component: AgendaComponent,
        data: {
          title: 'Manter Agenda'
        }
      },
      {
        path: 'agenda',
        component: AgendaComponent,
        data: {
          title: 'Manter Agenda'
        }
      },
      {
        path: 'medico',
        component: ManterMedicoComponent,
        data: {
          title: 'Manter Medicos'
        }
      }
      ,
      {
        path: 'medico/novo',
        component: CadastroMedicoComponent,
        data: {
          title: 'Novo Medico'
        }
      }
      ,
      {
        path: 'medico/:id',
        component: EditarMedicoComponent,
        data: {
          title: 'Editar Medico'
        }
      },
      {
        path: 'medico/agenda/:id',
        component: AgendaComponent,
        data: {
          title: 'Manter Agenda'
        }
      },
      {
        path: 'paciente',
        component: ManterPacienteComponent,
        data: {
          title: 'Manter Pacientes'
        }
      }
      ,
      {
        path: 'paciente/novo',
        component: CadastroPacienteComponent,
        data: {
          title: 'Novo Paciente'
        }
      }
      ,
      {
        path: 'paciente/:id',
        component: EditarPacienteComponent,
        data: {
          title: 'Editar Paciente'
        }
      }
      ,
      {
        path: 'recepcionista',
        component: ManterColaboradorComponent,
        data: {
          title: 'Manter Recepcionista'
        }
      }
      ,
      {
        path: 'recepcionista/novo',
        component: CadastroColaboradorComponent,
        data: {
          title: 'Novo Recepcionista'
        }
      }
      ,
      {
        path: 'recepcionista/:id',
        component: EditarColaboradorComponent,
        data: {
          title: 'Editar Recepcionista'
        }
      }
,
      {
        path: 'administrador',
        component: ManterColaboradorComponent,
        data: {
          title: 'Manter Administrador'
        }
      }
      ,
      {
        path: 'administrador/novo',
        component: CadastroColaboradorComponent,
        data: {
          title: 'Novo Administrador'
        }
      }
      ,
      {
        path: 'administrador/:id',
        component: EditarColaboradorComponent,
        data: {
          title: 'Editar Administrador'
        }
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class CadastroRoutingModule { }
