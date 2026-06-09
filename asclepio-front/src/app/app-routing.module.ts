import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { DefaultLayoutComponent } from './containers/default-layout/default-layout.component';
import { LoginComponent } from './views/auth/login/login.component';
import { AuthGuard } from './guards/auth.guard';
import { AlterarSenhaComponent } from './views/auth/alterar-senha/alterar-senha.component';
import { PaginaNaoEncontradaComponent } from './views/auth/pagina-nao-encontrada/pagina-nao-encontrada.component';

const routes: Routes = [
  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full',
  },
  {
    path: 'login',
    component: LoginComponent,
    data: {
      title: 'Pagina Login'
    }
  },
  {
    path: '',
    component: DefaultLayoutComponent,
    canActivate : [AuthGuard],
    data: {
      title: 'Home'
    },
    children: [
      {
        path: 'cadastro',
        loadChildren: './views/cadastro/cadastro.module#CadastroModule'
      },
      {
        path: 'atendimento',
        loadChildren: './views/consultas/consulta.module#ConsultaModule'
      },
      {
        path: 'dashboard',
        loadChildren: './views/home/home.module#HomeModule'
      }
    ]
  },
  {
    path: '404',
    component: PaginaNaoEncontradaComponent
  },
  {
      path: '**',
      redirectTo: '/404'
  }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
