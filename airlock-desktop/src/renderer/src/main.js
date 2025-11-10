import { createApp } from 'vue'
// import './style.css'
import "./assets/css/style.css";
import "./assets/css/satoshi.css";
import App from './App.vue'
import router from './router'
import "primeicons/primeicons.css";
import Lara from "./presets/lara";
import PrimeVue from "primevue/config"
import Divider from 'primevue/divider'
import Button from "primevue/button";
import Avatar from 'primevue/avatar';
import Menu from 'primevue/menu';
import DataTable from 'primevue/datatable';
import Column from 'primevue/column';
import ColumnGroup from 'primevue/columngroup';   // optional
import Row from 'primevue/row';  
import Tag from 'primevue/tag';
import Wind from "./presets/wind"
import Checkbox from 'primevue/checkbox';
import IconField from 'primevue/iconfield';
import InputIcon from 'primevue/inputicon';
import InputText from 'primevue/inputtext';
import { createPinia } from "pinia";
import ToastService from 'primevue/toastservice';
import Toast from 'primevue/toast';
import Dropdown from 'primevue/dropdown';

import Breadcrumb from 'primevue/breadcrumb';
const app = createApp(App)
const pinia = createPinia();
app.use(PrimeVue,{ripple:true,unstyled:true,pt:Lara})
app.use(router)
app.use(ToastService);
app.component("Button", Button);
app.component("Checkbox", Checkbox);
app.component("Divider", Divider);
app.component("Breadcrumb", Breadcrumb);
app.component("Avatar", Avatar);
app.component("Menu", Menu);
app.component("DataTable", DataTable);
app.component("Column", Column);
app.component("ColumnGroup", ColumnGroup);
app.component("Row", Row);
app.component("Tag", Tag);
app.component("IconField", IconField);
app.component("InputIcon", InputIcon);
app.component("InputText", InputText);
app.component("Toast",Toast);
app.component("Dropdown",Dropdown);
app.use(pinia);
app.mount('#app')
