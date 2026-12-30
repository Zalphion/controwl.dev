/**
* Template Name: Landia
* Template URL: https://bootstrapmade.com/landia-bootstrap-landing-page-template/
* Updated: Mar 25 2026 with Bootstrap v5.3.8
* Author: BootstrapMade.com
* License: https://bootstrapmade.com/license/
*/

(function() {
  "use strict";

  /**
   * Mobile nav toggle
   */
  const mobileNavToggleBtn = document.querySelector('.mobile-nav-toggle');

  function setMobileNavOpen(open) {
    document.body.classList.toggle('mobile-nav-active', open);
    if (mobileNavToggleBtn) {
      mobileNavToggleBtn.classList.toggle('bi-list', !open);
      mobileNavToggleBtn.classList.toggle('bi-x', open);
      mobileNavToggleBtn.setAttribute('aria-expanded', open ? 'true' : 'false');
    }
  }

  function mobileNavToogle() {
    const isOpen = document.body.classList.contains('mobile-nav-active');
    setMobileNavOpen(!isOpen);
  }

  if (mobileNavToggleBtn) {
    mobileNavToggleBtn.addEventListener('click', mobileNavToogle);
  }

  document.addEventListener('keydown', function(e) {
    if (e.key === 'Escape' && document.body.classList.contains('mobile-nav-active')) {
      setMobileNavOpen(false);
      if (mobileNavToggleBtn) {
        mobileNavToggleBtn.focus();
      }
    }
  });

  /**
   * Hide mobile nav on same-page/hash links
   */
  document.querySelectorAll('.navmenu a').forEach(navmenulink => {
    navmenulink.addEventListener('click', () => {
      if (document.body.classList.contains('mobile-nav-active') && !navmenulink.classList.contains('toggle-dropdown')) {
        setMobileNavOpen(false);
      }
    });
  });

  /**
   * Toggle mobile nav dropdowns
   */
  document.querySelectorAll('.navmenu .toggle-dropdown').forEach(navmenu => {
    navmenu.addEventListener('click', function(e) {
      e.preventDefault();
      this.parentNode.classList.toggle('active');
      this.parentNode.nextElementSibling.classList.toggle('dropdown-active');
      e.stopImmediatePropagation();
    });
  });

  /**
   * Correct scrolling position upon page load for URLs containing hash links.
   */
  window.addEventListener('load', function(e) {
    if (window.location.hash) {
      if (document.querySelector(window.location.hash)) {
        setTimeout(() => {
          let section = document.querySelector(window.location.hash);
          let scrollMarginTop = getComputedStyle(section).scrollMarginTop;
          window.scrollTo({
            top: section.offsetTop - parseInt(scrollMarginTop),
            behavior: 'smooth'
          });
        }, 100);
      }
    }
  });
})();