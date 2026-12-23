<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<meta name="theme-color" content="#07101d">
<title>YASO Photo Enhancer</title>
<style>
:root{--bg:#07101d;--panel:#101d30;--line:#263b56;--text:#f4f7fb;--muted:#a9b8ca;--cyan:#22d3ee;--gold:#f7c948}
*{box-sizing:border-box}
body{margin:0;background:radial-gradient(circle at top,#142b49,#07101d 55%);color:var(--text);font-family:Arial,Tahoma,sans-serif;min-height:100vh}
.wrap{max-width:980px;margin:auto;padding:20px 15px 45px}
.top{text-align:center;padding:15px 0 22px}
.logo{width:66px;height:66px;margin:auto auto 10px;border-radius:20px;background:linear-gradient(145deg,#0ea5e9,#1e3a8a);display:grid;place-items:center;font-size:27px;font-weight:900;box-shadow:0 10px 35px #0284c755}
.top h1{margin:5px;font-size:32px;letter-spacing:2px}
.top p{color:var(--muted)}
.panel{background:linear-gradient(145deg,#112139,#0c192a);border:1px solid var(--line);border-radius:19px;padding:17px;margin:14px 0;box-shadow:0 12px 30px #0003}
.section-title{font-size:19px;margin:0 0 14px}
.modes{display:grid;grid-template-columns:repeat(auto-fit,minmax(135px,1fr));gap:10px}
.mode{border:1px solid #29435f;background:#13243a;color:white;border-radius:14px;padding:13px 10px;text-align:center;cursor:pointer;min-height:100px;transition:.15s}
.mode:hover,.mode.active{border-color:var(--cyan);background:#12334a;box-shadow:0 0 0 1px #22d3ee44}
.mode .ico{font-size:25px;display:block;margin-bottom:8px}
.mode b{display:block;font-size:14px}
.mode small{display:block;color:var(--muted);margin-top:5px;line-height:1.4}
.upload-area{border:2px dashed #3b6385;border-radius:16px;background:#0c1b2d;padding:22px;text-align:center}
.choose-btn{position:relative;display:inline-block;background:linear-gradient(90deg,#0891b2,#2563eb);color:white;border:0;border-radius:12px;padding:15px 25px;font-size:16px;font-weight:bold;cursor:pointer;overflow:hidden}
.file-input{position:absolute;inset:0;width:100%;height:100%;opacity:0;cursor:pointer}
.preview{display:grid;grid-template-columns:1fr 1fr;gap:12px;margin-top:15px}
.preview figure{margin:0;background:#091523;border:1px solid var(--line);border-radius:14px;overflow:hidden}
.preview figcaption{padding:9px;text-align:center;color:var(--muted);font-size:13px}
.preview img{width:100%;max-height:390px;object-fit:contain;display:block;background:#050b13;min-height:100px;cursor:zoom-in}
.preview img:not([src]){visibility:hidden}
.actions{display:flex;flex-wrap:wrap;gap:10px;margin-top:16px}
.btn{border:0;border-radius:12px;padding:13px 18px;font-weight:bold;cursor:pointer;background:linear-gradient(90deg,#0891b2,#2563eb);color:white}
.btn.secondary{background:#263b56}
.btn.gold{background:linear-gradient(90deg,#b7791f,#f7c948);color:#241700}
.btn:disabled{opacity:.45;cursor:not-allowed}
.note{font-size:13px;color:var(--muted);line-height:1.7}
.vip-head{display:flex;justify-content:space-between;align-items:center;gap:10px;flex-wrap:wrap}
.price{font-size:26px;color:var(--gold);font-weight:900}
.field{width:100%;padding:12px;border-radius:10px;border:1px solid var(--line);background:#081523;color:white;margin:7px 0 12px}
.status{padding:11px;border-radius:10px;background:#102c38;color:#9de8f5;font-size:13px;margin-top:10px;line-height:1.7}
.progress{height:7px;background:#172b42;border-radius:20px;overflow:hidden;margin-top:12px;display:none}
.progress span{display:block;height:100%;width:0;background:linear-gradient(90deg,#0891b2,#22d3ee);transition:width .2s}
footer{text-align:center;color:#73869d;font-size:12px;padding:18px}
.lightbox{position:fixed;inset:0;z-index:9999;background:#000e;display:none;align-items:center;justify-content:center;padding:18px}
.lightbox.open{display:flex}
.lightbox img{max-width:100%;max-height:88vh;object-fit:contain;border-radius:10px}
.lightbox-close{position:absolute;top:14px;left:14px;width:44px;height:44px;border:0;border-radius:50%;background:#263b56;color:white;font-size:28px;cursor:pointer}
.lightbox-hint{position:absolute;bottom:12px;color:#fff;background:#0008;padding:7px 12px;border-radius:20px;font-size:12px}
@media(max-width:560px){.preview{grid-template-columns:1fr}.top h1{font-size:27px}}
</style>
</head>
<body>
<div class="wrap">
<header class="top">
<div class="logo">Y</div>
<h1>YASO</h1>
<p>Photo Enhancer · حسّن صورتك بطريقتك</p>
</header>

<section class="panel">
<h2 class="section-title">اختار نمط التحسين</h2>
<div class="modes" id="modes">
<button class="mode active" data-mode="iphone"><span class="ico">📱</span><b>iPhone 18</b><small>ألوان طبيعية وتوازن للصورة</small></button>
<button class="mode" data-mode="hd"><span class="ico">💎</span><b>YASO HD</b><small>وضوح وتفاصيل أفضل</small></button>
<button class="mode" data-mode="night"><span class="ico">🌙</span><b>YASO Night</b><small>تحسين الصور الليلية</small></button>
<button class="mode" data-mode="portrait"><span class="ico">🧑</span><b>YASO Portrait</b><small>تحسين الصور الشخصية</small></button>
<button class="mode" data-mode="detail"><span class="ico">🔍</span><b>YASO Detail</b><small>إبراز التفاصيل والحدة</small></button>
<button class="mode" data-mode="natural"><span class="ico">🍃</span><b>YASO Natural</b><small>ألوان هادئة وطبيعية</small></button>
</div>
<p class="note">اختار النمط المناسب، وسيتم تطبيقه تلقائيًا على الصورة.</p>
</section>

<section class="panel">
<h2 class="section-title">ارفع صورتك</h2>
<div class="upload-area">
<label class="choose-btn">📷 اختيار صورة من الهاتف
<input class="file-input" id="file" type="file" accept="image/*" aria-label="اختيار صورة">
</label>
<p class="note">اضغط على الزر لاختيار صورة من المعرض أو ملفات الهاتف. الحد الأقصى 15MB.</p>
</div>

<div class="preview">
<figure>
<img id="before" alt="الصورة الأصلية" title="اضغط لتكبير الصورة">
<figcaption>قبل التحسين · اضغط على الصورة لتكبيرها</figcaption>
</figure>
<figure>
<img id="after" alt="الصورة المحسّنة" title="اضغط لتكبير الصورة">
<figcaption>بعد التحسين · YASO · اضغط على الصورة لتكبيرها</figcaption>
</figure>
</div>

<div class="progress" id="progress"><span id="progressBar"></span></div>
<div class="status" id="status">اختار صورة من جهازك لبدء التحسين التلقائي.</div>
<div class="actions">
<button class="btn secondary" id="download" disabled>تنزيل الصورة المحسّنة</button>
<button class="btn secondary" id="reset" disabled>اختيار صورة أخرى</button>
</div>
<div class="status" id="freeStatus"></div>
</section>

<section class="panel">
<div class="vip-head">
<h2 class="section-title">YASO VIP</h2>
<div class="price">50 جنيه</div>
</div>
<p class="note">استخدام أدوات التحسين بدون حد التجربة المجانية بعد تأكيد الدفع وتفعيل الاشتراك من الإدارة.</p>
<label class="note" for="payNumber">رقم التحويل</label>
<input class="field" id="payNumber" value="01021752907" readonly>
<div class="actions"><button class="btn gold" id="copy">نسخ رقم التحويل</button></div>
<label class="note" for="payer">اسم صاحب التحويل</label>
<input class="field" id="payer" placeholder="اكتب اسم صاحب التحويل">
<label class="note" for="proof">صورة إثبات الدفع</label>
<input class="field" id="proof" type="file" accept="image/*">
<button class="btn gold" id="sendProof">تجهيز طلب VIP</button>
<div class="status" id="vipStatus">حالة VIP: غير مفعّل</div>
<p class="note">تفعيل VIP ومراجعة الدفع يحتاجان إلى خادم آمن ولوحة إدارة. هذه النسخة لا ترسل إثبات الدفع تلقائيًا.</p>
</section>
<footer>© YASO Photo Enhancer</footer>
</div>

<div class="lightbox" id="lightbox" role="dialog" aria-modal="true" aria-label="عرض الصورة بحجم كبير">
<button class="lightbox-close" id="closeLightbox" aria-label="إغلاق">×</button>
<img id="lightboxImage" alt="الصورة بحجم كبير">
<div class="lightbox-hint">اضغط خارج الصورة أو على × للإغلاق</div>
</div>
<canvas id="work" hidden></canvas>

<script>
'use strict';
const $=id=>document.getElementById(id);
let original=null,currentMode='iphone',outputURL=null,imageName='yaso',processing=false;
let freeCount=Number(localStorage.getItem('yaso_free_count_v2')||'0');
let currentImageCharged=false;
let sourceDataUrl=null;

if(!Number.isInteger(freeCount)||freeCount<0||freeCount>5)freeCount=0;

function updateFree(){
 const left=Math.max(0,5-freeCount);
 $('freeStatus').textContent=left
  ? `متبقي لك ${left} من 5 صور مجانية. تغيير نمط الصورة نفسها لا يستهلك تجربة إضافية.`
  : 'انتهت الصور المجانية الخمس. اشترك في YASO VIP للمتابعة.';
}
updateFree();

const presets={
 iphone:{contrast:1.045,sat:1.045,bright:1,warm:.5,shadow:.10,sharp:.55,noise:.10},
 hd:{contrast:1.065,sat:1.035,bright:1,warm:0,shadow:.10,sharp:.85,noise:.14},
 night:{contrast:1.035,sat:1.04,bright:5,warm:1,shadow:.24,sharp:.45,noise:.08},
 portrait:{contrast:1.035,sat:1.035,bright:1,warm:.5,shadow:.12,sharp:.35,noise:.08},
 detail:{contrast:1.07,sat:1.025,bright:0,warm:0,shadow:.06,sharp:.9,noise:.10},
 natural:{contrast:1.025,sat:1.025,bright:0,warm:.2,shadow:.10,sharp:.35,noise:.06}
};

function clamp(v){return Math.max(0,Math.min(255,v));}

function processImage(){
 const canvas=$('work'),ctx=canvas.getContext('2d',{willReadFrequently:true});
 const max=2400,scale=Math.min(1,max/Math.max(original.naturalWidth,original.naturalHeight));
 canvas.width=Math.max(1,Math.round(original.naturalWidth*scale));
 canvas.height=Math.max(1,Math.round(original.naturalHeight*scale));
 ctx.imageSmoothingEnabled=true;
 ctx.imageSmoothingQuality='high';
 ctx.drawImage(original,0,0,canvas.width,canvas.height);

 const image=ctx.getImageData(0,0,canvas.width,canvas.height);
 const d=image.data,p=presets[currentMode];

 for(let i=0;i<d.length;i+=4){
  let r=d[i],g=d[i+1],b=d[i+2];
  const lum=.2126*r+.7152*g+.0722*b;
  const shadow=(255-lum)*p.shadow*(1-lum/510);
  const highlight=(lum/255)*(lum/255)*7;

  r=(r-128)*p.contrast+128+p.bright+shadow+p.warm-highlight;
  g=(g-128)*p.contrast+128+p.bright+shadow-highlight;
  b=(b-128)*p.contrast+128+p.bright+shadow-p.warm-highlight;

  const gray=.2126*r+.7152*g+.0722*b;
  const chroma=Math.max(r,g,b)-Math.min(r,g,b);
  const vibrance=1+p.noise*(1-Math.min(1,chroma/180));

  r=gray+(r-gray)*p.sat*vibrance;
  g=gray+(g-gray)*p.sat*vibrance;
  b=gray+(b-gray)*p.sat*vibrance;

  d[i]=clamp(r);
  d[i+1]=clamp(g);
  d[i+2]=clamp(b);
 }

 ctx.putImageData(image,0,0);

 if(p.sharp>0){
  const base=ctx.getImageData(0,0,canvas.width,canvas.height);
  const blur=document.createElement('canvas');
  blur.width=canvas.width;
  blur.height=canvas.height;
  const bc=blur.getContext('2d',{willReadFrequently:true});
  bc.filter='blur(1px)';
  bc.drawImage(canvas,0,0);
  bc.filter='none';
  const soft=bc.getImageData(0,0,canvas.width,canvas.height).data;
  const out=base.data;

  for(let i=0;i<out.length;i+=4){
   for(let c=0;c<3;c++){
    out[i+c]=clamp(out[i+c]+(out[i+c]-soft[i+c])*p.sharp*.55);
   }
  }
  ctx.putImageData(base,0,0);
 }
 return canvas;
}

function setProgress(show,value=0){
 $('progress').style.display=show?'block':'none';
 $('progressBar').style.width=value+'%';
}

function enhanceAutomatically(){
 if(!original||processing)return;

 if(!currentImageCharged&&freeCount>=5){
  $('status').textContent='انتهت الصور المجانية الخمس. يمكنك الاشتراك في VIP للمتابعة.';
  $('download').disabled=true;
  updateFree();
  return;
 }

 processing=true;
 $('download').disabled=true;
 $('status').textContent='جاري تحسين الصورة تلقائيًا...';
 setProgress(true,35);

 setTimeout(()=>{
  try{
   const canvas=processImage();
   setProgress(true,75);

   canvas.toBlob(blob=>{
    processing=false;
    setProgress(false);

    if(!blob){
     $('status').textContent='تعذر تجهيز الصورة. جرّب صورة أصغر.';
     return;
    }

    if(outputURL)URL.revokeObjectURL(outputURL);
    outputURL=URL.createObjectURL(blob);
    $('after').src=outputURL;
    $('download').disabled=false;

    if(!currentImageCharged){
     freeCount=Math.min(5,freeCount+1);
     currentImageCharged=true;
     try{localStorage.setItem('yaso_free_count_v2',String(freeCount));}catch(e){}
    }

    updateFree();

    const names={
     iphone:'iPhone 18',hd:'YASO HD',night:'YASO Night',
     portrait:'YASO Portrait',detail:'YASO Detail',natural:'YASO Natural'
    };

    $('status').textContent='تم تحسين الصورة بنمط '+names[currentMode]+' بنجاح. اضغط على صورة بعد التحسين لعرضها بحجم كبير.';
   },'image/jpeg',.94);

  }catch(error){
   processing=false;
   setProgress(false);
   $('status').textContent='حدث خطأ أثناء التحسين. جرّب صورة أصغر.';
  }
 },80);
}

function loadSelectedFile(file){
 if(!file)return;

 if(file.size>15*1024*1024){
  alert('حجم الصورة أكبر من 15MB.');
  $('file').value='';
  return;
 }

 if(file.type&&!file.type.startsWith('image/')){
  alert('اختار ملف صورة من الهاتف.');
  $('file').value='';
  return;
 }

 if(freeCount>=5){
  $('status').textContent='انتهت الصور المجانية الخمس. لا يمكن معالجة صورة جديدة قبل تفعيل VIP.';
  updateFree();
  $('file').value='';
  return;
 }

 const reader=new FileReader();

 reader.onload=()=>{
  sourceDataUrl=reader.result;
  const img=new Image();

  img.onload=()=>{
   original=img;
   currentImageCharged=false;
   imageName=(file.name||'yaso').replace(/\.[^.]+$/,'').replace(/[^a-zA-Z0-9_-]/g,'_')||'yaso';
   $('before').src=sourceDataUrl;
   $('after').removeAttribute('src');
   $('download').disabled=true;
   $('reset').disabled=false;
   enhanceAutomatically();
  };

  img.onerror=()=>{
   $('status').textContent='تعذر قراءة الصورة. جرّب صورة أخرى.';
  };

  img.src=reader.result;
 };

 reader.onerror=()=>{
  $('status').textContent='تعذر فتح الصورة.';
 };

 reader.readAsDataURL(file);
}

$('file').addEventListener('change',e=>{
 const f=e.target.files&&e.target.files[0];
 loadSelectedFile(f);
});

document.querySelectorAll('.mode').forEach(button=>{
 button.addEventListener('click',()=>{
  if(processing)return;

  document.querySelectorAll('.mode').forEach(b=>b.classList.remove('active'));
  button.classList.add('active');
  currentMode=button.dataset.mode;

  if(original){
   $('status').textContent='تم اختيار النمط. جاري إعادة تحسين الصورة...';
   enhanceAutomatically();
  }else{
   $('status').textContent='تم اختيار النمط. ارفع صورة وسيتم تحسينها تلقائيًا.';
  }
 });
});

$('download').addEventListener('click',async()=>{
 if(!outputURL||processing)return;

 $('download').disabled=true;
 $('status').textContent='جاري تجهيز الصورة للحفظ...';

 try{
  const response=await fetch(outputURL);
  const blob=await response.blob();
  const reader=new FileReader();

  reader.onloadend=()=>{
   const filename=imageName+'_YASO_'+currentMode+'.jpg';

   if(window.YASODownload&&typeof window.YASODownload.saveImage==='function'){
    window.YASODownload.saveImage(reader.result,filename);
    $('status').textContent='تم إرسال الصورة للحفظ. افحص رسالة التأكيد ومجلد الصور.';
   }else{
    const a=document.createElement('a');
    a.href=reader.result;
    a.download=filename;
    document.body.appendChild(a);
    a.click();
    a.remove();
    $('status').textContent='بدأ تنزيل الصورة.';
   }

   $('download').disabled=false;
  };

  reader.onerror=()=>{
   $('status').textContent='تعذر تجهيز الصورة للحفظ.';
   $('download').disabled=false;
  };

  reader.readAsDataURL(blob);

 }catch(err){
  $('status').textContent='فشل تجهيز الصورة للحفظ.';
  $('download').disabled=false;
 }
});

$('reset').addEventListener('click',()=>{
 original=null;
 sourceDataUrl=null;
 currentImageCharged=false;
 $('file').value='';
 $('before').removeAttribute('src');
 $('after').removeAttribute('src');
 $('download').disabled=true;
 $('reset').disabled=true;

 if(outputURL){
  URL.revokeObjectURL(outputURL);
  outputURL=null;
 }

 $('status').textContent='اختار صورة جديدة لبدء التحسين التلقائي.';
});

function openLightbox(src){
 if(!src)return;
 $('lightboxImage').src=src;
 $('lightbox').classList.add('open');
}

function closeLightbox(){
 $('lightbox').classList.remove('open');
 $('lightboxImage').removeAttribute('src');
}

$('before').addEventListener('click',()=>openLightbox($('before').src));
$('after').addEventListener('click',()=>openLightbox($('after').src));
$('closeLightbox').addEventListener('click',closeLightbox);

$('lightbox').addEventListener('click',e=>{
 if(e.target===$('lightbox'))closeLightbox();
});

document.addEventListener('keydown',e=>{
 if(e.key==='Escape')closeLightbox();
});

$('copy').addEventListener('click',async()=>{
 try{
  await navigator.clipboard.writeText('01021752907');
  $('vipStatus').textContent='تم نسخ رقم التحويل.';
 }catch(e){
  $('payNumber').select();
  document.execCommand('copy');
  $('vipStatus').textContent='تم نسخ رقم التحويل.';
 }
});

$('sendProof').addEventListener('click',()=>{
 const name=$('payer').value.trim();
 const proof=$('proof').files[0];

 if(!name||!proof){
  $('vipStatus').textContent='اكتب اسم صاحب التحويل واختر صورة إثبات الدفع.';
  return;
 }

 if(proof.size>8*1024*1024){
  $('vipStatus').textContent='حجم صورة الإثبات أكبر من 8MB.';
  return;
 }

 $('vipStatus').textContent='تم اختيار بيانات الطلب، لكن لم يتم إرسالها أو تفعيل VIP. يلزم ربط خادم لمراجعتها.';
});
</script>
</body>
</html>
