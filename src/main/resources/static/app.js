'use strict';
const $=id=>document.getElementById(id), node=(tag,text='')=>{const e=document.createElement(tag);e.textContent=text;return e};let me,modules={},records=[],special=[],current='Animals',editing=null;


function clearSession(){
    me = null;
    modules = {};
    records = [];
    special = [];
    editing = null;
    current = 'Animals';

    $('workspace').hidden = true;
    $('logout').hidden = true;
    $('login').hidden = false;

    for(const id of ['rows','head','nav','stats','fields']){
        $(id).replaceChildren();
    }

    $('identity').textContent = '';

    if($('dialog').open){
        $('dialog').close();
    }
}

async function api(path, method='GET', body){
    const headers = {
        'Content-Type': 'application/json'
    };

    if(!['GET','HEAD','OPTIONS'].includes(method)){
        if(!me?.csrf){
            throw Error('Session expired. Please sign in again.');
        }

        headers['X-CSRF-TOKEN'] = me.csrf;
    }

    const r = await fetch('/api/' + path,{
        method,
        headers,
        credentials:'same-origin',
        cache:'no-store',
        ...(body === undefined ? {} : {
            body:JSON.stringify(body)
        })
    });

    const d = await r.json().catch(()=>({}));

    if(r.status === 429){
        throw Error('Too many login attempts. Try again later.');
    }

    if(r.status === 401){
        clearSession();
        throw Error('Authentication required or invalid credentials.');
    }

    if(r.status === 403){
        throw Error('Access denied or session changed. Sign in again if necessary.');
    }

    if(r.status === 409){
        throw Error('Duplicate entry or record conflict.');
    }

    if(!r.ok){
        throw Error(d.message || d.error ||
            ('Request failed (' + r.status + ')'));
    }

    return d;
}

function error(e){$('message').textContent=e.message}function button(text,fn){const b=node('button',text);b.onclick=()=>Promise.resolve().then(fn).catch(error);return b}
async function start(){modules=await api('modules');$('login').hidden=true;$('workspace').hidden=false;$('logout').hidden=false;$('identity').textContent=(await api('organization')).name+' · '+me.email+' · '+me.role;await refresh()}
async function refresh(){records=await api('records');if(current==='Users')special=await api('users');if(current==='Audit log')special=await api('audit');render()}
function render(){ $('title').textContent=current;$('nav').replaceChildren();for(const key of [...Object.keys(modules),...(me.role==='admin'?['Users','Audit log']:[])]){const b=button(key,async()=>{current=key;$('search').value='';await refresh()});b.className=key===current?'active':'';$('nav').append(b)}$('stats').replaceChildren();for(const key of ['Animals','Appointments','Treatments','Health alerts']){const c=node('div',key);c.className='stat';c.append(node('strong',String(records.filter(r=>r.module===key).length)));$('stats').append(c)}$('add').hidden=current==='Audit log'||me.role==='viewer';renderRows()}
function display(k,v){return k==='Animal'?(records.find(r=>r.id===Number(v))?.values.Name||v):String(v??'')}
function renderRows(){const fields=modules[current]||(current==='Users'?['id','email','role','active']:['created_at','user_id','action','target']);const list=modules[current]?records.filter(r=>r.module===current):special;const h=node('tr');for(const f of [...fields,'Actions'])h.append(node('th',f));$('head').replaceChildren(h);$('rows').replaceChildren();for(const r of list){const v=r.values||r;if(!fields.map(k=>display(k,v[k])).join(' ').toLowerCase().includes($('search').value.toLowerCase()))continue;const tr=node('tr');for(const f of fields)tr.append(node('td',display(f,v[f])));const td=node('td');if(modules[current]&&me.role!=='viewer'){td.append(button('Edit',()=>openForm(r)));if(me.role==='admin')td.append(button('Archive',async()=>{if(confirm('Archive this record?')){await api('records/'+r.id,'DELETE',{version:r.version});await refresh()}}))}if(current==='Users'&&r.email!==me.email)td.append(button('Manage',()=>openForm(r)));tr.append(td);$('rows').append(tr)}}
function openForm(r){editing=r;$('formTitle').textContent=r?'Edit record':'New record';$('fields').replaceChildren();const fields=modules[current]||(r?['role','active']:['email','password','role']);for(const f of fields){const l=node('label',f);let input=node('input');const value=r?.values?.[f]??r?.[f]??'';if(f==='Animal'||f==='role'||f==='active'){input=node('select');const opts=f==='Animal'?records.filter(a=>a.module==='Animals').map(a=>[a.id,a.values.Name+' #'+a.id]):f==='role'?['admin','clinician','viewer'].map(x=>[x,x]):[['1','Active'],['0','Disabled']];for(const [v,t] of opts){const o=node('option',t);o.value=v;input.append(o)}}else{input.type=f==='password'?'password':f==='email'?'email':f.toLowerCase().includes('date')?'date':'text';input.maxLength=4000}input.name=f;if(value!=='')input.value=String(f==='active'?(value?'1':'0'):value);input.required=f===fields[0]||current==='Users';l.append(input);$('fields').append(l)}$('dialog').showModal()}
$('form').onsubmit=async e=>{e.preventDefault();try{const values=Object.fromEntries(new FormData(e.target));if(current==='Users'){if(editing)await api('users/'+editing.id,'PATCH',{role:values.role,active:values.active==='1'});else await api('users','POST',values)}else await api('records'+(editing?'/'+editing.id:''),editing?'PUT':'POST',{module:current,values,version:editing?.version});$('dialog').close();await refresh()}catch(e){error(e);alert(e.message)}};
$('loginForm').onsubmit=async e=>{e.preventDefault();try{me=await api('csrf');me=await api('login','POST',Object.fromEntries(new FormData(e.target)));e.target.reset();$('message').textContent='';await start()}catch(e){error(e)}};$('logout').onclick=async()=>{try{await api('logout','POST',{});location.reload()}catch(e){error(e)}};$('cancel').onclick=()=>$('dialog').close();$('add').onclick=()=>openForm(null);$('search').oninput=renderRows;api('me').then(u=>{me=u;return start()}).catch(()=>{});

$('registerForm').onsubmit=async e=>{e.preventDefault();try{me=await api('csrf');await api('register','POST',Object.fromEntries(new FormData(e.target)));e.target.reset();$('message').textContent='Workspace created. Sign in with your new account.'}catch(e){error(e)}};
