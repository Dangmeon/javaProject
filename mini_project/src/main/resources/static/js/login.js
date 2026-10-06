
$(document).ready(function(){
	$('.login-form').on('submit', function(event){
		event.preventDefault();
		
		const tip = $('.login-tip');
		
		const memId = $('#id').val();
		const memPwd = $('#pwd').val();
		
		if(memId == ''){
			tip.text('아이디를 입력해주세요.')
				.css('color', 'red');
				
			$('#id').focus();
			return;
		}
		
		if(memPwd == ''){
			tip.text('비밀번호를 입력해주세요.')
				.css('color', 'red');
				
			$('#pwd').focus();
			return;
		}
		
		$.ajax({
			url: '/member/login',
			type: 'post',
			data: {
				memId: memId,
				memPwd: memPwd
			},
			success:function(result){
				if(result){
					location.href='/';
				}else{
					tip.text('아이디 또는 비밀번호가 일치하지 않습니다.')
						.css('color', 'red');
						
					$('#id').val('');
					$('#pwd').val('');
				}
			},
			error: function(){
			    console.log('로그인 처리 중 오류가 발생하였습니다.');
			}
		});
	});
	
	$('#id', '#pwd').on('input', function(){
		tip.text('');
	})
});