/*
	id 중복 체크
 */

$(document).ready(function(){
	$('#idCheck').click(function(){
		event.preventDefault();
		
		let memId = $('#memId').val();
		
		// 1. id 입력했는지 여부 확인
		// 입력하지 않았으면 메세지 출력 후 가입 화면
		// 입력했다면 ajax 호출해서 id 중복 여부 확인
		// 사용가능하면 사용 가능한 id입니다 메세지 출력
		// 아니면 불가능 메세지 출력
		// 요청 url : /member/idCheck
		
		if(memId == "") {
		    alert("아이디를 입력해주세요.");
			return;
		}
		
		$.ajax({
			type:"get",
			url:"/member/idCheck",
			data:{
				"id": memId
			},
			dataType:"text",
			success:function(result){
				if(result==0){
					alert("사용 가능한 id입니다.");
				}else{
					alert("사용 불가능한 id입니다.");
				}
			},
			error:function(){
				alert("전송 실패")
			}
			
		}); // ajax 끝
	}); // click 끝
		
});// ready 끝