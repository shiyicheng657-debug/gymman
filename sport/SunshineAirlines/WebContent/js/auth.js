function formToObject(form) {
  var formData = new FormData(form);
  var result = {};
  formData.forEach(function (value, key) {
    result[key] = value;
  });
  return result;
}

function submitAdminLogin(event) {
  if (event && event.preventDefault) {
    event.preventDefault();
  }
  var form = document.getElementById('adminLoginForm');
  var data = formToObject(form);
  data.action = 'adminLogin';
  postForm('auth', data).then(function (res) {
    var msg = document.getElementById('msg');
    msg.className = res.success ? 'msg' : 'err';
    msg.innerText = res.message || '';
    if (res.success) {
      window.location.href = 'AdminHome.html';
    }
  });
  return false;
}

function submitMemberLogin(event) {
  if (event && event.preventDefault) {
    event.preventDefault();
  }
  var form = document.getElementById('memberLoginForm');
  var data = formToObject(form);
  data.action = 'memberLogin';
  postForm('auth', data).then(function (res) {
    var msg = document.getElementById('msg');
    msg.className = res.success ? 'msg' : 'err';
    msg.innerText = res.message || '';
    if (res.success) {
      window.location.href = 'MemberHome.html';
    }
  });
  return false;
}

function getSessionInfo() {
  return getJson('auth?action=session');
}

function requireRole(roles) {
  return getSessionInfo().then(function (session) {
    if (!session.loggedIn) {
      window.location.href = 'Login.html';
      return null;
    }
    if (roles && roles.length && roles.indexOf(session.role) === -1) {
      window.location.href = session.role === 'admin' ? 'AdminHome.html' : 'MemberHome.html';
      return null;
    }
    return session;
  });
}

function initProtectedPage(roles, options) {
  var safeOptions = options || {};
  return requireRole(roles).then(function (session) {
    var roleText;
    var userLabel;
    var homeLink;
    var memberInput;
    var queryInput;

    if (!session) {
      return null;
    }

    userLabel = document.getElementById('userLabel');
    if (userLabel) {
      roleText = session.role === 'admin' ? '管理员' : '会员';
      userLabel.innerText = roleText + '：' + (session.displayName || '');
    }

    homeLink = document.getElementById('homeLink');
    if (homeLink) {
      homeLink.href = session.role === 'admin' ? 'AdminHome.html' : 'MemberHome.html';
      homeLink.innerText = '返回功能菜单';
    }

    if (session.role === 'member' && safeOptions.bindMemberId) {
      memberInput = document.getElementById(safeOptions.bindMemberId);
      if (memberInput) {
        memberInput.value = session.memberId || '';
        memberInput.readOnly = true;
      }
    }

    if (session.role === 'member' && safeOptions.bindQueryMemberId) {
      queryInput = document.getElementById(safeOptions.bindQueryMemberId);
      if (queryInput) {
        queryInput.value = session.memberId || '';
        queryInput.readOnly = true;
      }
    }

    return session;
  });
}

function logout() {
  return postForm('auth', { action: 'logout' }).then(function () {
    window.location.href = 'Login.html';
  });
}
