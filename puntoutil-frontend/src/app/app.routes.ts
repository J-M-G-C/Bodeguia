import { Routes } from '@angular/router';
import { ProductosPage } from './pages/productos/productos';
import { CategoriasPage } from './pages/categorias/categorias';
import { InventarioPage } from './pages/inventario/inventario';
import { VentasPage } from './pages/ventas/ventas';
import { PedidosPage } from './pages/pedidos/pedidos';
import { SeguimientoPage } from './pages/seguimiento/seguimiento';
import { UsuariosPage } from './pages/usuarios/usuarios';
import { LoginPage } from './pages/login/login';
import { authGuard } from './core/auth.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'productos',
    pathMatch: 'full',
  },
  {
    path: 'productos',
    component: ProductosPage,
    title: 'Productos | Bodeguia',
  },
  {
    path: 'categorias',
    component: CategoriasPage,
    title: 'Categorías | Bodeguia',
  },
  {
    path: 'inventario',
    component: InventarioPage,
    title: 'Inventario | Bodeguia',
  },
  {
    path: 'login',
    component: LoginPage,
    title: 'Ingresar | Bodeguia',
  },
  {
    path: 'ventas',
    component: VentasPage,
    canActivate: [authGuard],
    data: { roles: ['ADMINISTRADOR', 'VENDEDOR'] },
    title: 'Ventas | Bodeguia',
  },
  {
    path: 'pedidos',
    component: PedidosPage,
    canActivate: [authGuard],
    data: { roles: ['ADMINISTRADOR', 'VENDEDOR', 'CLIENTE'] },
    title: 'Pedidos | Bodeguia',
  },
  {
    path: 'seguimiento',
    component: SeguimientoPage,
    canActivate: [authGuard],
    data: { roles: ['ADMINISTRADOR', 'VENDEDOR', 'CLIENTE'] },
    title: 'Seguimiento | Bodeguia',
  },
  {
    path: 'usuarios',
    component: UsuariosPage,
    canActivate: [authGuard],
    data: { roles: ['ADMINISTRADOR'] },
    title: 'Usuarios | Bodeguia',
  },
  {
    path: '**',
    redirectTo: 'productos',
  },
];
