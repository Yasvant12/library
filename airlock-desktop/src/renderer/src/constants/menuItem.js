// src/data/menuItems.js

export const menuItems = [
    {
      icon: `<svg
                class="fill-current"
                width="18"
                height="18"
                viewBox="0 0 18 18"
                fill="none"
                xmlns="http://www.w3.org/2000/svg"
              >
                <!-- SVG Paths here -->
              </svg>`,
      label: "VDI Request",
      type: "svg",
      route: "/layout/VdiRequest",
    },
    {
      icon: `pi pi-user-plus`,
      label: "Project Registration",
      type: "primeIcon",
      route: "/layout/VdiRequest",
    },
    {
      icon: `pi pi-folder-open`,
      label: "Shared File",
      type: "primeIcon",
      route: "/sharedFile",
    },
    {
      icon: `<svg
                class="fill-current"
                width="18"
                height="18"
                viewBox="0 0 18 18"
                fill="none"
                xmlns="http://www.w3.org/2000/svg"
              >
                <!-- SVG Paths here -->
              </svg>`,
      label: "Forms",
      route: "#",
      children: [
        { label: "New Form", route: "/layout/FormLinks" },
        { label: "Submitted Form", route: "/layout/submmitedForm" },
        { label: "Draft", route: "/layout/FormLinks" },
      ],
    },
  ];
  