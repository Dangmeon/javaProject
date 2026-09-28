
$(document).ready(function(){
	$('#deleteForm').on('submit', function(){
		event.preventDefault();
		
		let memPwd = $('#memPwd').val();
		
		if(memPwd == ""){
			alert("비밀번호를 입력해주세요");
			return;
		}
		
		$.ajax({
			type:"post",
			url:"/member/delete",
			data:{
				"memPwd":memPwd
			},
			dataType:"text",
			success:function(result){
				if(result=="success"){
					alert("회원이 탈퇴되었습니다.");
					location.href = "/";
				}else{
					alert("비밀번호가 일치하지 않습니다.")
				}
			},
			error:function(){
				alert("전송 실패")
			}
		})
		
	});// on끝
	
}); // ready 끝