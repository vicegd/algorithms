// Adds the site icon to the browser tab (used by the landing page and, through javadoc --add-script, by every Javadoc page).
(function () {
  var link = document.createElement('link');
  link.rel = 'icon';
  link.type = 'image/svg+xml';
  link.href = '/algorithms/favicon.svg';
  document.head.appendChild(link);
})();
