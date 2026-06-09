import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { HomeComponent } from './home.component';
import { AlterarSenhaComponent } from '../auth/alterar-senha/alterar-senha.component';

const routes: Routes = [
  {
    path: '',
    component: HomeComponent
  }
  ,
  {
    path: 'alteracao',
    component: AlterarSenhaComponent,
    data: {
      title: 'Alteração de Senha'
    }
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class HomeRoutingModule { }
