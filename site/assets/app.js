(function(){
  const tabs = document.querySelectorAll('.tab');
  const panels = {
    home: document.getElementById('tab-home'),
    sunny: document.getElementById('tab-sunny'),
    flc: document.getElementById('tab-flc'),
    brands: document.getElementById('tab-brands')
  };

  function activate(name){
    document.querySelectorAll('.tab').forEach(btn=>{
      const isActive = btn.dataset.tab === name;
      btn.classList.toggle('is-active', isActive);
      btn.setAttribute('aria-selected', String(isActive));
    });
    Object.entries(panels).forEach(([key, el]) => {
      if(!el) return;
      el.classList.toggle('is-active', key === name);
    });
    history.replaceState(null, '', `#${name}`);
  }

  tabs.forEach(btn=>btn.addEventListener('click',()=>activate(btn.dataset.tab)));

  const initial = location.hash?.replace('#','');
  if(initial && panels[initial]) activate(initial);

  document.getElementById('year').textContent = new Date().getFullYear();
})();
