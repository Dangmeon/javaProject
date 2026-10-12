$(document).ready(function(){
	
	window.idChecked = false;
	
	$('.id-check').on('click', function(){
		const memId = $('#id').val();
		const tipId = $('#id').closest('.form-input-block').find('.input-tip'); // 아이디 영역 안의 .input-tip만 골라서 가져오기
		
		if(memId == ""){
			tipId.text('아이디를 입력해주세요.')
			.css('color', 'red')
			
			return;
		}
		
		$.ajax({
			url: '/member/idCheck',
			type: 'GET',
			data:{memId : memId},
			success:function(result){
				if(result){
					window.idChecked = true;
					tipId.text('사용가능한 아이디입니다.')
						.css('color', 'green')
				}else{
					window.idChecked = false;
					tipId.text('이미 사용 중인 아이디입니다.')
						.css('color', 'red')
				}
			},
			error:function(){
				console.log("id 중복 검사 오류 발생")
			}
		});
	});
	
	$('#id').on('input', function(){
	     window.idChecked = false;
	});
});