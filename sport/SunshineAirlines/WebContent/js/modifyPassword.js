function submitMember() {
  const form = document.getElementById('memberForm');
  const data = Object.fromEntries(new FormData(form).entries());
  postForm('member', data).then(res => {
    document.getElementById('msg').className = res.success ? 'msg' : 'err';
    document.getElementById('msg').innerText = res.message;
    if (res.success) form.reset();
  });
  return false;
}
