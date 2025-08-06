$(function(){
    $('#form').submit(function(){          
        if (!$('#keyword').val()){
            alert("검색어를 입력하세요");
            $('#keyword').focus();
            return false;
        }       
    });

    let $keyword = $('#keyword');
    $keyword.focus();

    let val = $keyword.val();
    $keyword[0].setSelectionRange(val.length, val.length);
});

$(document).ready(function () {
  const $loadBtn = $("#loadMoreBtn");
  const $hiddenItems = $(".hidden-product");

  function showNext20() {
    const $next = $(".hidden-product").slice(0, 20);
    $next.removeClass("hidden-product");
    if ($(".hidden-product").length === 0) {
      $loadBtn.hide();
    }
  }

  $loadBtn.on("click", showNext20);

  // 처음에 20개 이하면 버튼 숨김
  if ($hiddenItems.length === 0) {
    $loadBtn.hide();
  }
});