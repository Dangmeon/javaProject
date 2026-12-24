
$(document).ready(function(){
	
	$('.delete-member-btn').on('click', function(){
		$('.delete-modal').css('display', 'flex');
	});
	
	$('.delete-cancel-btn').on('click', function(){
		$('.delete-modal').hide();
		$('#deletePwd').val('');
	});
	
	$('.delete-confirm-btn').on('click', function(){
		
		const tip = $('#deletePwd').closest('.form-input-block').find('.input-tip');
		let memPwd = $('#deletePwd').val();
		
		if(memPwd == ''){
			tip.text('비밀번호를 입력해주세요');
			return;
		}
		
		$.ajax({
			url: '/member/delete',
			type:'delete',
			data: {
				memPwd : memPwd
			},
			headers: {
			    'Authorization': 'Bearer ' + localStorage.getItem('token')
			},
			success:function(result){
				if(result){
					
					localStorage.removeItem('token');
										
					$('.delete-modal-message').text('회원탈퇴가 완료되었습니다.');
					$('#deletePwd').hide();
					$('.delete-cancel-btn').hide();
					$('.delete-modal-buttons')
						.css('justify-content', 'center');
					tip.hide();
					$('.delete-confirm-btn')
					    .text('확인')
					    .off('click')
					    .on('click', function(){
					        location.href = '/';
					    });
				}else{
					tip.text('비밀번호가 일치하지 않습니다.');
					$('#deletePwd').val('');
				}
			},
			error:function(){
				console.log('회원탈퇴 중 오류 발생');
			}
		});
	});
});