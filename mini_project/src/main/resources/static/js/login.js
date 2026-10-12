$(document).ready(function(){

    const tip = $('.login-tip');

    $('.login-form').on('submit', function(event){
        event.preventDefault();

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
			success: function(){

			    tip.text('');

			    $('.modal-message')
			        .text('로그인에 성공하셨습니다.');

			    $('.modal')
			        .css('display', 'flex');

			    $('.modal-confirm-btn')
			        .off('click')
			        .on('click', function(){

			            if(memId == 'admin'){
			                location.href = '/admin';
			            }else{
			                location.href = '/';
			            }

			        });
			},
            error: function(){

                tip.text('아이디 또는 비밀번호가 일치하지 않습니다.')
                    .css('color', 'red');

                $('#pwd').val('');
                $('#pwd').focus();
            }
        });

    });

    $('#id, #pwd').on('input', function(){
        tip.text('');
    });

});