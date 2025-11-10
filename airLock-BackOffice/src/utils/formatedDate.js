import moment from "moment";

export function formattedDate(date) {
  return moment(new Date(date)).format("YYYY-MM-DD HH:mm A");
}

export function getSeverity(status) {
  console.log(status, "status");
  switch (status) {
    case "Rejected":
      return "danger";

    case "Approved":
      return "success";

    case "new":
      return "info";

    case "Waiting For Approval":
      return "warning";
    case "Pending":
      return "warning";
    case "renewal":
      return null;
  }
}

export function truncateDescription(description, length) {
  if (description.length > length) {
    return description.substring(0, length) + "...";
  }
  return description;
}
