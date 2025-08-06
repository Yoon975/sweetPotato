function openDealWindow(form) {
    var url = form.action;
    var win = window.open('', '_blank', 'width=600,height=700,scrollbars=yes,resizable=yes');
    var doc = win.document;
    var html = '<html><head><title>구매하기</title></head><body>';
    html += '<form id="newForm" method="post" action="' + url + '">';
    for (var i = 0; i < form.elements.length; i++) {
        var el = form.elements[i];
        if (!el.name) continue;
        var value = el.value;
        html += '<input type="hidden" name="' + el.name + '" value="' + value + '">';
    }
    html += '</form>';
    html += '<script>document.getElementById("newForm").submit();<\/script>';
    html += '</body></html>';
    doc.open();
    doc.write(html);
    doc.close();
    return false;
}

function finishStatus() {
    var statusNow = document.getElementById('statusValue');
    if (!statusNow) return;
    var status = statusNow.textContent.trim();
    if (status === '판매완료') {
        alert("판매완료된 상품입니다.");
        var finishButton = document.querySelectorAll('.finishButton');
        finishButton.forEach(function(btn) {
            btn.style.display = 'none';
        });
    }
}

function MyLike(isLiked, user_code, seller_code){
   if(user_code==seller_code){
      alert("본인 상품은 찜할 수 없습니다");
      return false;
   }
   if (isLiked) {
       document.getElementById('likeFormDown').submit();
   } else {
       document.getElementById('likeFormUp').submit();
   }
}

function chkDel(product_code, product_img) {
    let sel = confirm("정말 삭제하시겠습니까?");
    if (sel) {
        location.href = "/mainproject/product/deleteOk.do?product_code=" + product_code + "&product_img=" + product_img;
    }
}

function toggleReviews() {
    const reviewArea = document.getElementById('reviewArea');
    const btn = document.getElementById('reviewToggleBtn');
    if (reviewArea.style.display === 'none' || reviewArea.style.display === '') {
        reviewArea.style.display = 'block';
        btn.textContent = '리뷰 닫기 ▲';
    } else {
        reviewArea.style.display = 'none';
        btn.textContent = '리뷰 보기 ▼';
    }
}

document.addEventListener('DOMContentLoaded', function() {
    finishStatus();
    const reviewToggleBtn = document.getElementById('reviewToggleBtn');
    reviewToggleBtn.addEventListener('click', toggleReviews);
});
