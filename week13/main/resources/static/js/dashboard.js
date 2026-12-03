// ① 서버에서 받은 업무를 담아 둘 곳 (처음에는 비어 있음)
let tasks = [];
let currentFilter = "전체";

// ② HTML 에서 id 로 부품 찾기
const $ = (id) => document.getElementById(id);

// ③ 오늘부터 n일 뒤 날짜를 "2026-12-03" 모양으로 만들기
function addDays(n) {
  const d = new Date();
  d.setDate(d.getDate() + n);
  const month = String(d.getMonth() + 1).padStart(2, "0");
  const day = String(d.getDate()).padStart(2, "0");
  return d.getFullYear() + "-" + month + "-" + day;
}

// ④ 사용자가 입력한 < > 글자가 태그로 실행되지 않게 바꾸기
function escapeHtml(text) {
  return String(text).replace(/&/g, "&amp;").replace(/</g, "&lt;")
    .replace(/>/g, "&gt;").replace(/"/g, "&quot;");
}

// ⑤ 서버에 부탁하고 답장 받기  (method : GET 또는 POST)
async function callServer(method, url, values) {
  const query = new URLSearchParams(values);
  const options = { method: method };
  let address = url;
  if (method === "POST") {
    options.body = query;                      // 상자에 담아 보내기
  } else if (query.toString() !== "") {
    address = url + "?" + query;               // 주소 뒤에 붙여 보내기
  }
  try {
    const response = await fetch(address, options);
    if (!response.ok) throw new Error("상태 코드 " + response.status);
    const result = await response.json();      // 답장(JSON) 열기
    showLog(method, url, values, result);
    return result;
  } catch (error) {
    toast("서버와 통신하지 못했습니다. " + error.message);
    return null;
  }
}

// ⑥ 무엇을 보내고 무엇을 받았는지 화면에 적기
function showLog(method, url, values, result) {
  $("log").textContent =
    "→ 보낸 요청 : " + method + " " + url + "\n" +
    "→ 보낸 값   : " + JSON.stringify(values) + "\n\n" +
    "← success   : " + result.success + "\n" +
    "← message   : " + result.message + "\n" +
    "← summary   : " + JSON.stringify(result.summary) + "\n" +
    "← tasks     : " + result.tasks.length + "건";
}

// ⑦ 받은 답장으로 화면 전체를 바꾸기
function apply(result) {
  tasks = result.tasks;
  const s = result.summary;                    // 계산은 서버가 했음
  $("countAll").textContent = s.total;
  $("countDoing").textContent = s.doing;
  $("countDone").textContent = s.done;
  $("countLate").textContent = s.late;
  $("rateText").textContent = s.rate + "%";
  $("rateBar").style.width = s.rate + "%";
  render();
}

// ⑧ 표 다시 그리기 (왼쪽 메뉴 · 검색어에 맞는 것만)
function render() {
  const keyword = $("search").value.trim();
  const shown = tasks.filter((t) =>
    (currentFilter === "전체" || t.status === currentFilter) &&
    (t.title.includes(keyword) || t.owner.includes(keyword)));

  $("taskList").innerHTML = shown.map((t) => `
    <tr class="${t.status === "완료" ? "done" : ""}">
      <td>${t.id}</td>
      <td>${escapeHtml(t.title)}</td>
      <td>${escapeHtml(t.owner)}</td>
      <td>${escapeHtml(t.due)}</td>
      <td><span class="badge ${escapeHtml(t.priority)}">${escapeHtml(t.priority)}</span></td>
      <td><span class="badge ${t.status}">${t.status}</span></td>
      <td>
        <button class="btn" data-action="toggle" data-id="${t.id}">
          ${t.status === "완료" ? "되돌리기" : "완료"}</button>
        <button class="btn" data-action="delete" data-id="${t.id}">삭제</button>
      </td>
    </tr>`).join("");
  $("empty").style.display = shown.length === 0 ? "block" : "none";
}

// ⑨ 잠깐 보였다 사라지는 알림
function toast(message) {
  $("toast").textContent = message;
  $("toast").classList.add("show");
  setTimeout(() => $("toast").classList.remove("show"), 2500);
}

// ⑩ 표 안의 [완료] [삭제] 버튼 → 서버에 번호 보내기
$("taskList").addEventListener("click", async (event) => {
  const button = event.target.closest("button");
  if (!button) return;
  const action = button.dataset.action;        // toggle 또는 delete
  if (action === "delete" && !confirm("정말 삭제할까요?")) return;
  const result = await callServer("POST", "/api/tasks/" + action,
    { id: button.dataset.id });
  if (!result) return;
  apply(result);
  toast(result.message);
});

// ⑪ 왼쪽 메뉴를 누르면 목록 거르기
document.querySelectorAll(".menu").forEach((menu) => {
  menu.addEventListener("click", () => {
    document.querySelector(".menu.active").classList.remove("active");
    menu.classList.add("active");
    currentFilter = menu.dataset.filter;
    render();
  });
});

// ⑫ 검색창에 글자를 칠 때마다 바로 거르기
$("search").addEventListener("input", render);

// ⑬ 담당자 [조회] 버튼 → 이름을 보내고 계산 결과 받기
$("reportForm").addEventListener("submit", async (event) => {
  event.preventDefault();                      // 화면이 새로고침되는 것을 막기
  const owner = $("ownerName").value.trim();
  if (!owner) {
    $("reportResult").textContent = "담당자 이름을 입력해 주세요.";
    $("reportResult").classList.add("fail");
    return;
  }
  const result = await callServer("GET", "/api/tasks/report", { owner: owner });
  if (!result) return;
  $("reportResult").textContent = result.message;
  $("reportResult").classList.toggle("fail", !result.success);
});

// ⑭ 등록 창 열기 · 닫기
$("openBtn").addEventListener("click", () => {
  $("taskForm").reset();
  $("due").value = addDays(7);
  $("error").textContent = "";
  $("modal").classList.add("show");
  $("title").focus();
});
$("closeBtn").addEventListener("click", () => $("modal").classList.remove("show"));

// ⑮ [저장] 버튼 → 입력값 4개 보내기 (빈칸 검사는 서버가 함)
$("taskForm").addEventListener("submit", async (event) => {
  event.preventDefault();
  const result = await callServer("POST", "/api/tasks/add", {
    title: $("title").value,
    owner: $("owner").value,
    due: $("due").value,
    priority: $("priority").value
  });
  if (!result) return;
  if (!result.success) {
    $("error").textContent = result.message;   // 서버가 보낸 안내 말
    return;
  }
  $("modal").classList.remove("show");
  apply(result);
  toast(result.message);
});

// ⑯ 처음 한 번 실행 : 서버에서 목록 가져오기
async function start() {
  $("today").textContent = "오늘 : " + addDays(0);
  const result = await callServer("GET", "/api/tasks/list", {});
  if (result) apply(result);
}
start();
