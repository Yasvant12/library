import { createRouter, createWebHashHistory } from "vue-router";
import layout from "../layout/layout.vue";
import exportApproval from "../views/exportApproval.vue";
import importApproval from "../views/importApproval.vue";
import signIn from "../views/signIn.vue";
import VdiRequestTable from "../views/vdi/VdiRequestTable.vue";
import fileInjection from "../views/fileInjection/fileInjection.vue";
import dataRequest from "../views/dataRequest/dataRequest.vue";
const routes = [
  {
    path: "/layout/import-approval",
    component: layout,
    children: [
      {
        path: "/layout/export-approval",
        name: "ExportApproval",
        component: exportApproval,
      },
      {
        path: "/layout/import-approval",
        name: "Import-Approval",
        component: importApproval,
      },
      {
        path: "/layout/vdi-request",
        name: "vdi-approval",
        component: VdiRequestTable,
      },
      {
        path: "/layout/File-Injection",
        name: "File-Injection",
        component: fileInjection,
      },
      {
        path: "/layout/Data-Request",
        name: "Data-Request",
        component: dataRequest,
      },
    ],
  },
  {
    path: "/",
    component: signIn,
  },
];

const router = createRouter({
  history: createWebHashHistory(),
  scrollBehavior() {
    return { top: 0 };
  },
  routes,
});

export default router;
