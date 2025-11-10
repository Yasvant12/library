import moment from "moment";

export function formattedDate(date) {
    return moment(new Date(date)).format("YYYY-MM-DD HH:mm:ss A");
  }

 export function getSeverity(status) {
    switch (status) {
        case 'unqualified':
            return 'danger';

        case 'Approved':
            return 'success';

        case 'new':
            return 'info';

        case 'Pending':
            return 'warning';

        case 'renewal':
            return null;
    }
}

export function truncateDescription(description, length) {
    if (description.length > length) {
      return description.substring(0, length) + "...";
    }
    return description;
  }
  