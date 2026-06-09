import { HomeRoutingModule } from './home-routing.module';
import { HomeComponent } from './home.component';


import { BsDropdownModule } from 'ngx-bootstrap/dropdown';
import { ButtonsModule } from 'ngx-bootstrap/buttons';
import { NgModule } from '@angular/core';
import { TabsModule } from 'ngx-bootstrap/tabs';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { CadastroModule } from '../cadastro/cadastro.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { AlterarSenhaComponent } from '../auth/alterar-senha/alterar-senha.component';

@NgModule({
  imports: [
    HomeRoutingModule,
    FormsModule,
    ReactiveFormsModule,
    BsDropdownModule,
    ButtonsModule.forRoot(),
    TabsModule.forRoot(),
    CadastroModule,
    NgbModule
  ],
  declarations: [ HomeComponent, AlterarSenhaComponent ]
})
export class HomeModule { }
