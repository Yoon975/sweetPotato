$(document).ready(function () {
    const $loadBtn = $("#loadMoreBtn");  // 더보기 버튼
    const $hiddenItems = $(".hidden-product");  // 숨겨진 상품들

    // 더보기 버튼 클릭 시, 숨겨진 상품 4개씩 보이도록 처리
    function showNext4() {
        const $next = $(".hidden-product").slice(0, 4);  // 숨겨진 상품 중 4개 선택
        $next.removeClass("hidden-product");  // 숨겨진 상품을 보이도록 클래스 제거

        // 더 이상 숨겨진 상품이 없으면 "더보기" 버튼을 숨김
        if ($(".hidden-product").length === 0) {
            $loadBtn.hide();  // 숨겨진 상품이 없으면 버튼 숨김
        }
    }

    // "더보기" 버튼 클릭 이벤트
    $loadBtn.on("click", showNext4);

    // 처음에 숨겨진 상품이 없으면 "더보기" 버튼 숨김
    if ($hiddenItems.length === 0) {
        $loadBtn.hide();
    }
});

$(document).ready(function () {
    const $loadBtn = $("#loadMoreW");  // 더보기 버튼
    const $hiddenItems = $(".hidden-wishList");  // 숨겨진 상품들

    // 더보기 버튼 클릭 시, 숨겨진 상품 4개씩 보이도록 처리
    function showNext4() {
        const $next = $(".hidden-wishList").slice(0, 4);  // 숨겨진 상품 중 4개 선택
        $next.removeClass("hidden-wishList");  // 숨겨진 상품을 보이도록 클래스 제거

        // 더 이상 숨겨진 상품이 없으면 "더보기" 버튼을 숨김
        if ($(".hidden-wishList").length === 0) {
            $loadBtn.hide();  // 숨겨진 상품이 없으면 버튼 숨김
        }
    }

    // "더보기" 버튼 클릭 이벤트
    $loadBtn.on("click", showNext4);

    // 처음에 숨겨진 상품이 없으면 "더보기" 버튼 숨김
    if ($hiddenItems.length === 0) {
        $loadBtn.hide();
    }
});