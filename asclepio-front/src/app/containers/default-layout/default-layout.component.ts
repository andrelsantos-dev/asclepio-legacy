import { Component, OnDestroy, Inject, OnInit} from '@angular/core';
import { DOCUMENT, LocationStrategy } from '@angular/common';
import { navItems, NavData } from './../../_nav';
import { AuthService } from 'src/app/views/auth/auth.service';
import { Router } from '@angular/router';


@Component({
  selector: 'icl-home',
  templateUrl: './default-layout.component.html',
  styleUrls: ['./default-layout.component.css']
})
export class DefaultLayoutComponent implements OnDestroy, OnInit {
  public navItems: NavData[];
  public sidebarMinimized = true;
  private changes: MutationObserver;
  public element: HTMLElement;
  constructor(
    private authService: AuthService,
    private router: Router,
     @Inject(DOCUMENT) _document?: any) {

    this.changes = new MutationObserver((mutations) => {
      this.sidebarMinimized = _document.body.classList.contains('sidebar-minimized');
    });
    this.element = _document.body;
    this.changes.observe(<Element>this.element, {
      attributes: true,
      attributeFilter: ['class']
    });
  }

  ngOnInit() {
    this.navItems = this.authService.getNavegacacao();
    this.authService.currentUser.subscribe( user =>
        this.navItems = this.authService.getNavegacacao()
    );
  }

  ngOnDestroy(): void {
    this.changes.disconnect();
  }

  getNome() {
    return this.authService.currentUserValue.nome;
  }

  logout() {
    this.authService.logout();
    this.router.navigate(['/login']);
}

alterarSenha() {
  this.router.navigate(['/dashboard/alteracao']);
}

}
