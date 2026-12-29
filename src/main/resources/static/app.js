const api='/api';
async function request(path, options={}) {
  const r=await fetch(api+path,{headers:{'Content-Type':'application/json'},...options});
  if(!r.ok){const msg=await r.text();throw new Error(msg||`Request failed (${r.status})`)}
  return r.status===204?null:r.json();
}
function esc(s=''){return String(s).replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]))}
function pill(s){return `<span class="pill">${esc(s)}</span>`}
async function load(){
 const [tests,bugs]=await Promise.all([request('/testcases'),request('/bugs')]);
 document.querySelector('#testCount').textContent=tests.length;
 document.querySelector('#bugCount').textContent=bugs.length;
 document.querySelector('#passCount').textContent=tests.filter(t=>t.status==='Pass').length;
 document.querySelector('#testRows').innerHTML=tests.length?tests.map(t=>`<tr><td>#${t.id}</td><td><b>${esc(t.title)}</b><br><small>${esc(t.steps||'')}</small></td><td>${esc(t.moduleName||'-')}</td><td>${pill(t.priority)}</td><td>${pill(t.status)}</td><td><select onchange="testStatus(${t.id},this.value)"><option ${t.status==='Not Run'?'selected':''}>Not Run</option><option ${t.status==='Pass'?'selected':''}>Pass</option><option ${t.status==='Fail'?'selected':''}>Fail</option><option ${t.status==='Blocked'?'selected':''}>Blocked</option></select></td></tr>`).join(''):'<tr><td colspan="6" class="empty">No test cases yet. Add your first one above.</td></tr>';
 document.querySelector('#bugRows').innerHTML=bugs.length?bugs.map(b=>`<tr><td>#${b.id}</td><td><b>${esc(b.title)}</b><br><small>${esc(b.environment||'')}</small></td><td>${pill(b.severity)}</td><td>${pill(b.priority)}</td><td>${pill(b.status)}</td><td><select onchange="bugStatus(${b.id},this.value)">${['Open','In Progress','Fixed','Retest','Closed','Reopened'].map(s=>`<option ${b.status===s?'selected':''}>${s}</option>`).join('')}</select></td></tr>`).join(''):'<tr><td colspan="6" class="empty">No bugs reported yet.</td></tr>';
}
async function testStatus(id,status){try{await request(`/testcases/${id}/status`,{method:'PATCH',body:JSON.stringify({status})});load()}catch(e){alert(e.message)}}
async function bugStatus(id,status){try{await request(`/bugs/${id}/status`,{method:'PATCH',body:JSON.stringify({status})});load()}catch(e){alert(e.message)}}
document.querySelectorAll('.tab').forEach(b=>b.addEventListener('click',()=>{document.querySelectorAll('.tab').forEach(x=>x.classList.remove('active'));b.classList.add('active');document.querySelectorAll('.panel').forEach(p=>p.classList.add('hidden'));document.querySelector('#'+b.dataset.tab).classList.remove('hidden')}));
document.querySelector('#testForm').addEventListener('submit',async e=>{e.preventDefault();const d=Object.fromEntries(new FormData(e.target));try{await request('/testcases',{method:'POST',body:JSON.stringify(d)});e.target.reset();load()}catch(err){alert(err.message)}});
document.querySelector('#bugForm').addEventListener('submit',async e=>{e.preventDefault();const d=Object.fromEntries(new FormData(e.target));try{await request('/bugs',{method:'POST',body:JSON.stringify(d)});e.target.reset();load()}catch(err){alert(err.message)}});
load().catch(e=>alert('Could not load application: '+e.message));
