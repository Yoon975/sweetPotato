// 거래상태가 '나눔'일 때 가격 필드 숨기기
function PriceField() {
    const status = document.querySelector('select[name="status"]').value;
    const priceRow = document.getElementById('priceRow');
    const priceInput = document.querySelector('input[name="price"]');

    if (status === '나눔') {
        priceRow.style.display = 'none';
        priceInput.required = false;
        priceInput.value = 0;
    } else {
        priceRow.style.display = '';
        priceInput.required = true;
    }
}

document.addEventListener('DOMContentLoaded', function () {
    PriceField();
    document.querySelector('select[name="status"]').addEventListener('change', PriceField);
});
