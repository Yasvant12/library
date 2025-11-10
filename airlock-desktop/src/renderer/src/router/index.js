import { createRouter, createWebHashHistory } from "vue-router";
import Login from "../page/Login.vue";
import FormLinks from "../page/FormLinks.vue";
import sharedFile from "../page/SharedFile.vue";
import exportForm from "../page/exportForm.vue";
import DownloadFile from "../page/DownloadFile.vue";
import layout from "../layouts/DefaultLayout.vue";
import submmitedForm from "../page/submittedForm.vue";
import saveForm from "../page/saveForm.vue";
import dataRequest from "../page/dataRequest/dataRequest.vue"
const routes = [
  {
    path: "/layout/FormLinks",
    component: layout,
    children: [
      {
        path: "/layout/FormLinks",
        name: "FormLinks",
        component: FormLinks,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "Form",
              route: "/landing/FormLinks",
            },
          ],
        },
      },
      {
        path: "/layout/submmitedForm",
        name: "submmitedForm",
        component: submmitedForm,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "submmited-Form",
            },
          ],
        },
      },
      {
        path: "/layout/dataRequest",
        name: "dataRequest",
        component:dataRequest,
        meta: {
          breadcrumb: [{ label: "Form-Management" }, { label: "Data-Request" }],
        },
      },
      {
        path: "/sharedFile",
        name: "SharedFile",
        component: sharedFile,
        meta: {
          breadcrumb: [
            {
              label: "File-Management",
            },
            {
              label: "Shared-File",
            },
          ],
        },
      },
      {
        path: "/layout/exportForm",
        name: "exportForm",
        component: exportForm,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "Export-Form",
            },
          ],
        },
      },{
          path: "/layout/savedForm",
          name: "saveForm",
          component: saveForm,
          meta: {
            breadcrumb: [
              {
                label: "Form-Management",
              },
              {
                label: "Save-Form",
              },
            ],
          },
      },
      {
        path: "/layout/DownloadFile",
        name: "downloadFile",
        component: DownloadFile,
        meta: {
          breadcrumb: [
            {
              label: "File-Management",
            },
            {
              label: "Download-File",
            },
          ],
        },
      },
    ],
  },
  {
    path: "/",
    component: Login,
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
