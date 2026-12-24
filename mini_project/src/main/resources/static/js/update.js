$(document).ready(function() {
	
	const tip = $('.input-tip');
	const pwdTip = $('.pwd-tip');

    $('#updateForm').on('submit', function(e) {

        e.preventDefault();

		let pwd = $('#pwd').val();
		let pwdCheck = $('#pwdCheck').val();
        let email = $('#email').val();

        let hp1 = $('#hp1').val();
        let hp2 = $('#hp2').val();
        let hp3 = $('#hp3').val();

        let zipcode = $('#memZipcode').val();
        let address1 = $('#memAddress1').val();
        let address2 = $('#memAddress2').val();


		if(pwd != '') {
		    if(pwd != pwdCheck) {
		        pwdTip.text('비밀번호가 일치하지 않습니다.')
					.css('color', 'red')
					
				$('#pwdCheck').focus();
		        return;
		    }
		}

        if (email == '') {
            tip.text('이메일을 입력해주세요.')
				.css('color', 'red')
            return;
        }

        if (hp1 == '' || hp2 == '' || hp3 == '') {
            tip.text('전화번호를 입력해주세요.')
				.css('color', 'red')
            return;
        }

        if (zipcode == '' || address1 == '') {
            tip.text('주소를 입력해주세요.')
				.css('color', 'red')
            return;
        }

        $.ajax({
            url: '/member/update',
            type: 'post',
            data: {
                memPwd: pwd,
                memEmail: email,
                hp1: hp1,
                hp2: hp2,
                hp3: hp3,
                memZipcode: zipcode,
                memAddress1: address1,
                memAddress2: address2
            },
            success: function(result) {
                if (result) {
                    $('.update-modal').css('display', 'flex');
                } else {
                    console.log('회원정보 수정에 실패했습니다.');
                }
            },
            error: function() {
                console.log('회원정보 수정 중 오류 발생');
            }
        });

    });
	
	$('.update-modal-btn').on('click', function(){

	    location.href = '/member/myPage';

	});

});