import { Routes } from '@angular/router';
// import { Home } from './home/home';
// import { MultiPrint } from './multi-print/multi-print';
import { MultiV2 } from './multi-v2/multi-v2';

export const routes: Routes = [
//   { path: '', redirectTo: 'home', pathMatch: 'full' },
  // { path: 'home', component: Home },
  // { path: 'multi', component: MultiPrint },
  { path: '', component: MultiV2 }
];
