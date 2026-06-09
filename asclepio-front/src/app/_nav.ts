export interface NavData {
  name?: string;
  url?: string;
  icon?: string;
  badge?: any;
  title?: boolean;
  children?: any;
  variant?: string;
  attributes?: object;
  divider?: boolean;
  class?: string;
}

export const navItemsDoctor: NavData[] = [
    {
      name: 'Agenda',
      url: '/cadastro/agenda',
      icon: 'fa fa-calendar'
    },
    {
      name: 'Pacientes',
      url: '/atendimento/paciente',
      icon: 'icon-user'
    }
];

export const navItemsRecepcionist: NavData[] = [
  {
    name: 'Medicos',
    url: '/cadastro/medico_lista',
    icon: 'fa fa-stethoscope'
  },
  {
    name: 'Pacientes',
    url: '/cadastro/paciente',
    icon: 'icon-user'
  }
];

export const navItems: NavData[] = [
  {
    name: 'Cadastros',
    url: '/cadastro',
    icon: 'icon-pencil',
    children: [
      {
        name: 'Medicos',
        url: '/cadastro/medico',
        icon: 'fa fa-stethoscope'
      },
      {
        name: 'Pacientes',
        url: '/cadastro/paciente',
        icon: 'icon-user'
      },
      {
        name: 'Atendentes',
        url: '/cadastro/recepcionista',
        icon: 'fa fa-address-book'
      },
      {
        name: 'Administrador',
        url: '/cadastro/administrador',
        icon: 'fa fa-gavel'
      },
      {
        name: 'Medicamentos',
        url: '/cadastro/medicamentos',
        icon: 'fa fa-circle'
      }
    ]
  }
];
