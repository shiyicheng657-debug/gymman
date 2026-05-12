function postForm(url, bodyObj) {
  return fetch(url, {
    method: 'POST',
    headers: {'Content-Type': 'application/x-www-form-urlencoded'},
    body: new URLSearchParams(bodyObj)
  }).then(r => r.json());
}

function getJson(url) {
  return fetch(url).then(r => r.json());
}
