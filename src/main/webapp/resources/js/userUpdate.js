// userUpdate.js
$(function() {
  // 이메일 결합 (필요시, 여기서 처리 가능)
  $('#updateForm').on('submit', function() {
    const emailId = $('#email_id').val().trim();
    const emailDomain = $('#email_domain').val();
    $('#email').val(emailId + '@' + emailDomain);
  });
});

function confirmUpdate() {
  let pw = $('#user_pw').val();
  if (!pw) {
    alert("비밀번호를 입력하세요");
    $('#user_pw').focus();
    return false;
  }
  if (pw.length < 5) {
    alert("비밀번호는 5글자 이상이어야 합니다.");
    $('#user_pw').focus();
    return false;
  }
  if (pw.length > 20) {
    alert("비밀번호는 20글자 이하이어야 합니다.");
    $('#user_pw').focus();
    return false;
  }
  if (confirm("수정하시겠습니까?")) {
    alert("수정이 완료되었습니다!\n다시 로그인해주세요.");
    document.getElementById("updateForm").submit();
  } else {
    return false;
  }
}
