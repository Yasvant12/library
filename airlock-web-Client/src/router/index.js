import { createRouter, createWebHashHistory } from "vue-router";
import Login from "../page/Login.vue";
import importForm from "../page/importForm.vue";
import FormLinks from "../page/FormLinks.vue";
import sharedFile from "../page/SharedFile.vue";
// import exportForm from "../page/exportForm.vue";
import DownloadFile from "../page/DownloadFile.vue";
import VDIComponent from "../page/VDI/index.vue";
import layout from "../layouts/DefaultLayout.vue";
import profileCard from "../components/profileCard.vue";
import SettingCard from "../components/settingCard.vue";
import submittedForm from "../page/submmitedForm.vue";
import savedForm from "../page/savedForm.vue";
import confirmation from "../page/VDI/confirmation.vue";
import vdiList from "../page/VDI/VdiList.vue";
import Registration from "../page/registration/index.vue";
const routes = [
  {
    path: "/layout/FormLinks",
    component: layout,
    children: [
      {
        path: "/layout/FormLinks",
        name: "Form",
        component: FormLinks,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "Form",
              route: "/layout/FormLinks",
            },
          ],
        },
      },
      {
        path: "/layout/importForm",
        name: "importForm",
        component: importForm,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "Import-Form",
            },
          ],
        },
      },

      {
        path: "/layout/registration",
        name: "registration",
        component: Registration,
        meta: {
          breadcrumb: [
            {
              label: "Registration",
            },
            {
              label: "Registration",
            },
          ],
        },
      },
      {
        path: "/layout/submittedForm",
        name: "submittedForm",
        component: submittedForm,
        meta: {
          breadcrumb: [
            {
              label: "Form-Management",
            },
            {
              label: "submitted-Form",
            },
          ],
        },
      },
      {
        path: "/layout/sharedFile",
        name: "sharedFile",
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
      {
        path: "/layout/VdiRequest",
        name: "VDIComponent",
        component: VDIComponent,
        meta: {
          breadcrumb: [
            {
              label: "VDI",
            },
            {
              label: "VDI-List",
            },
          ],
        },
      },
      {
        path: "/layout/Profile",
        name: "Profile",
        component: profileCard,
        meta: {
          breadcrumb: [
            {
              label: "Profle",
            },
            {
              label: "Profile",
            },
          ],
        },
      },
      {
        path: "/layout/settings",
        name: "Setting",
        component: SettingCard,
        meta: {
          breadcrumb: [
            {
              label: "Setting",
            },
            {
              label: "Setting",
            },
          ],
        },
      },
      {
        path: "/layout/confirmation",
        name: "confirmation",
        component: confirmation,
        meta: {
          breadcrumb: [
            {
              label: "confrimation",
            },
            {
              label: "confirmation",
            },
          ],
        },
      },
      {
        path: "/layout/vdiList",
        name: "vdi",
        component: vdiList,
        meta: {
          breadcrumb: [
            {
              label: "vdi-List",
            },
            {
              label: "vdi-List",
            },
          ],
        },
      },
      {
        path: "/layout/savedForm",
        name: "savedForm",
        component: savedForm,
        meta: {
          breadcrumb: [
            {
              label: "Saved-Form",
            },
            {
              label: "Saved-Form",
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
