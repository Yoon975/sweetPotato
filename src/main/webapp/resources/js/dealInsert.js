function execDaumPostcode() {
    new daum.Postcode({
        oncomplete: function(data) {
            document.getElementById('zipcode').value = data.zonecode;
            document.getElementById('address').value = data.address;
        }
    }).open();
}

function toggleTradeMethod() {
    const checkedRadio = document.querySelector('input[name="method"]:checked');
    const shippingDiv = document.getElementById('shipping-address');
    const meetDiv = document.getElementById('direct-trade');

    if (!checkedRadio) {
        shippingDiv.style.display = 'none';
        meetDiv.style.display = 'none';
        return;
    }

    const method = checkedRadio.value;

    if (method === '택배') {
        shippingDiv.style.display = 'block';
        meetDiv.style.display = 'none';
    } else {
        shippingDiv.style.display = 'none';
        meetDiv.style.display = 'block';
    }
}

function validateForm() {
    const checkedRadio = document.querySelector('input[name="method"]:checked');
    if (!checkedRadio) {
        alert("거래 방식을 선택해주세요.");
        return false;
    }
    const method = checkedRadio.value;

    if (method === '택배') {
        const zipcode = document.getElementById('zipcode').value.trim();
        const address = document.getElementById('address').value.trim();

        if (!zipcode || !address) {
            alert("택배 거래는 우편번호와 주소를 입력해야 합니다.");
            return false;
        }
    } else if (method === '직거래') {
        const meetLocation = document.querySelector('input[name="meet_location"]').value.trim();
        const meetTime = document.querySelector('input[name="meet_time"]').value;

        if (!meetLocation || !meetTime) {
            alert("직거래는 만나는 위치와 시간을 입력해야 합니다.");
            return false;
        }
    }

    return confirm("거래하시겠습니까?");
}

window.onload = toggleTradeMethod;
