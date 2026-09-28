/*

*/

$(document).ready(function(){arguments
	$('#imageFileForm').on('submit', function(){
		event.preventDefault();
		
		// 폼 데이터 읽어오기
		let formData = new FormData($('#imageFileForm')[0]);
		let fileName = $('#uploadFile').val().split('\\').pop(); // 파일명만 추출
		
		$.ajax({
			type:"post",
			url:"imageFileUpload",
			enctype:"multipart/form-data",
			processData:false, // mutipart/form-data 이므로 임의변경(문자열로) 하지않도록 false
			contentType:false, // contentType은 자체 처리에 의존
			data:formData,
			success:function(result){
				alert(result);
				if(result == 'success'){
					$('#imageBox').html('<img src="/images/' + fileName + '" width="400" height="300">')
					// /images : url 매핑이름
					// 개발자가 직접 url 매핑을 진행해줘야함 -> WebConfig.java에서 진행
				}
			},
			error:function(){alert("실패")}
		}); // ajax 끝
		
	}); // on 끝
	
}); // ready 끝