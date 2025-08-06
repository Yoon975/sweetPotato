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

function finishStatus() {
    const status = document.querySelector('select[name="status"]');
    const value = status.value;
    const finishRows = document.querySelectorAll('tr.finish');

    if (value === '판매완료') {
        const confirmed = confirm("판매완료로 설정하겠습니까?\n판매완료로 수정완료 시 수정이 불가합니다.");
        if (confirmed) {
            finishRows.forEach(tr => tr.style.display = 'none');
        } else {
            status.value = "";
            PriceField();
        }
    } else {
        finishRows.forEach(tr => tr.style.display = '');
        PriceField();
    }
}

document.addEventListener('DOMContentLoaded', function () {
    PriceField();
    finishStatus();
    const statusSelect = document.querySelector('select[name="status"]');
    statusSelect.addEventListener('change', function () {
        PriceField();
        finishStatus();
    });
});
