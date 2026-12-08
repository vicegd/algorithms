// Added to every Javadoc page (javadoc --add-script): use the site icon in the browser tab.
// ICO/PNG first for Safari, which does not support SVG favicons.
(function () {
  [
    {href: '/algorithms/favicon.ico?v=3', sizes: '48x48'},
    {href: '/algorithms/favicon-32.png?v=3', sizes: '32x32', type: 'image/png'},
    {href: '/algorithms/favicon.svg?v=3', sizes: 'any', type: 'image/svg+xml'},
  ].forEach(function (icon) {
    var link = document.createElement('link');
    link.rel = 'icon';
    link.href = icon.href;
    link.sizes = icon.sizes;
    if (icon.type) link.type = icon.type;
    document.head.appendChild(link);
  });
})();
