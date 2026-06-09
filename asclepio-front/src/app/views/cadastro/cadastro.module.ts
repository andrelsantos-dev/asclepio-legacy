import { NgModule, LOCALE_ID } from '@angular/core';
import { CommonModule, registerLocaleData } from '@angular/common';
import { NgSelectModule } from '@ng-select/ng-select';
import {NgxMaskModule} from 'ngx-mask';
import { UiSwitchModule } from 'ngx-toggle-switch';
import { PaginationModule } from 'ngx-bootstrap';


import { CadastroRoutingModule } from './cadastro-routing.module';
import { CadastroPessoaComponent } from './cadastro-pessoa/cadastro-pessoa.component';
import { CadastroEnderecoComponent } from './cadastro-endereco/cadastro-endereco.component';
import { CadastroMedicoComponent } from './medicos/cadastro-medico/cadastro-medico.component';
import { ReactiveFormsModule } from '@angular/forms';
import { TabsModule } from 'ngx-bootstrap/tabs';
import { ManterMedicoComponent } from './medicos/manter-medico/manter-medico.component';
import { SharedModule } from '../shared/shared.module';
import { DadosProfissionaisComponent } from './medicos/dados-profissionais/dados-profissionais.component';
import { EditarMedicoComponent } from './medicos/cadastro-medico/editar-medico.component';
import { DadosBasicoPacienteComponent } from './pacientes/dados-basico-paciente/dados-basico-paciente.component';
import { CadastroPacienteComponent } from './pacientes/cadastro-paciente/cadastro-paciente.component';
import { ManterPacienteComponent } from './pacientes/manter-paciente/manter-paciente.component';
import { EditarPacienteComponent } from './pacientes/cadastro-paciente/editar-paciente.component';
import { CalendarUtilModule } from '../shared/calendar-utils/calendar-util.module';
import { AgendaComponent } from '../agenda/agenda.component';
import { CalendarModule, DateAdapter } from 'angular-calendar';
import { adapterFactory } from 'angular-calendar/date-adapters/date-fns';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import localePT from '@angular/common/locales/pt';
import { ManterMedicamentoComponent } from './auxiliares/medicamentos/manter-medicamento/manter-medicamento.component';
import { CadastroMedicamentoComponent } from './auxiliares/medicamentos/cadastro-medicamento/cadastro-medicamento.component';
import { ManterColaboradorComponent } from './colaboradores/manter-colaborador/manter-colaborador.component';
import { CadastroColaboradorComponent } from './colaboradores/cadastro-colaborador/cadastro-colaborador.component';
import { EditarColaboradorComponent } from './colaboradores/cadastro-colaborador/editar-colaborador.component';
import { ExibirMedicosComponent } from './medicos/exibir-medicos/exibir-medicos.component';
registerLocaleData(localePT);

@NgModule({
  declarations: [CadastroPessoaComponent,
    CadastroEnderecoComponent,
     CadastroMedicoComponent,
     EditarMedicoComponent,
      ManterMedicoComponent,
       DadosProfissionaisComponent,
       DadosBasicoPacienteComponent,
       CadastroPacienteComponent,
       ManterPacienteComponent,
       ManterColaboradorComponent, CadastroColaboradorComponent, EditarColaboradorComponent,
  EditarPacienteComponent, AgendaComponent,
   ManterMedicamentoComponent,
    CadastroMedicamentoComponent,
     ExibirMedicosComponent],
  imports: [
    CommonModule,
    ReactiveFormsModule,
    TabsModule.forRoot(),
    NgSelectModule,
    NgxMaskModule.forRoot(),
    CadastroRoutingModule,
    SharedModule,
    CalendarUtilModule,
    UiSwitchModule,
    PaginationModule.forRoot(),
    CalendarModule.forRoot({
      provide: DateAdapter,
      useFactory: adapterFactory
    }),
    NgbModule
  ],
  providers: [
    {provide: LOCALE_ID, useValue: 'pt'}
  ],
  exports: [CadastroPessoaComponent, CadastroEnderecoComponent, CadastroMedicoComponent, AgendaComponent]
})
export class CadastroModule { }
