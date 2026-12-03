// HTML 문서에서 id가 'delete-btn'인 삭제 버튼 요소를 탐색하여 변수에 저장함
const deleteBtn = document.querySelector('#delete-btn');

// 현재 페이지에 삭제 버튼이 존재하는 경우에만 클릭 이벤트 리스너를 등록함 (다른 페이지에서의 에러 방지)
if (deleteBtn) {
    // 삭제 버튼 클릭 시 실행될 비동기 처리 콜백 함수를 등록함
    deleteBtn.addEventListener('click', (e) => {
        // 숨김 입력 필드(#article-id)에 보관된 현재 게시글의 고유 번호(id) 값을 추출함
        const id = document.querySelector('#article-id').value;

        // Fetch API를 사용하여 백엔드 서버의 삭제 엔드포인트(/api/articles/{id})로 DELETE 메서드의 HTTP 요청을 전송함
        fetch(`/api/articles/${id}`, {
            method: 'DELETE'
        }).then(res => {
            // 서버로부터 응답이 도착하면 사용자에게 삭제 완료 알림창을 표시함
            alert("삭제가 완료되었습니다.");
            // 브라우저 히스토리에 현재 삭제된 글 주소를 남기지 않고 전체 게시글 목록 페이지(/articles)로 이동함
            location.replace('/articles');
        });
    });
}