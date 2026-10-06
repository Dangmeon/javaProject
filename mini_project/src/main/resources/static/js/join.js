$(document).ready(function() {

    const tipId = $('#id')
        .closest('.form-input-block')
        .find('.input-tip');

    const tipPwd = $('#pwd')
        .closest('.form-input-block')
        .find('.input-tip');

    const tipPwdCheck = $('#pwdCheck')
        .closest('.form-input-block')
        .find('.input-tip');

    const tipEmail = $('#email')
        .closest('.form-input-block')
        .find('.input-tip');

    const tipHp = $('#hp1')
        .closest('.form-input-block')
        .find('.input-tip');

    const tipAddress = $('#memZipcode')
        .closest('.form-input-block')
        .find('.input-tip');


    $('#pwd').on('input', function() {

        if ($(this).val() != '') {
            tipPwd.text('');
        }

    });


    $('#email').on('input', function() {

        if ($(this).val() != '') {
            tipEmail.text('');
        }

    });


    $('#hp1, #hp2, #hp3').on('input', function() {

        const hp1 = $('#hp1').val();
        const hp2 = $('#hp2').val();
        const hp3 = $('#hp3').val();

        if (hp1 != '' && hp2 != '' && hp3 != '') {
            tipHp.text('');
        }

    });


    $('#memAddress2').on('input', function() {

        if ($(this).val() != '') {
            tipAddress.text('');
        }

    });

    $('#pwdCheck').on('input', function() {

        const memPwd = $('#pwd').val();
        const pwdCheck = $('#pwdCheck').val();

        if (pwdCheck == '') {
            tipPwdCheck.text('');
            return;
        }

        if (memPwd == pwdCheck) {

            tipPwdCheck.text('비밀번호가 일치합니다.')
                .css('color', 'green');

        } else {

            tipPwdCheck.text('비밀번호가 일치하지 않습니다.')
                .css('color', 'red');
        }

    });

    $('#pwd').on('input', function() {

        const memPwd = $('#pwd').val();
        const pwdCheck = $('#pwdCheck').val();

        if (memPwd != '') {
            tipPwd.text('');
        }

        if (pwdCheck == '') {
            return;
        }

        if (memPwd == pwdCheck) {

            tipPwdCheck.text('비밀번호가 일치합니다.')
                .css('color', 'green');

        } else {

            tipPwdCheck.text('비밀번호가 일치하지 않습니다.')
                .css('color', 'red');
        }

    });

    $('.join-form').on('submit', function(event) {

        event.preventDefault();

        const memId = $('#id').val();
        const memPwd = $('#pwd').val();
        const pwdCheck = $('#pwdCheck').val();
        const memEmail = $('#email').val();

        const hp1 = $('#hp1').val();
        const hp2 = $('#hp2').val();
        const hp3 = $('#hp3').val();

        const memZipcode = $('#memZipcode').val();
        const memAddress1 = $('#memAddress1').val();
        const memAddress2 = $('#memAddress2').val();


        // 아이디
        if (memId == '') {

            tipId.text('아이디를 입력해주세요.')
                .css('color', 'red');

            $('#id').focus();
            return;
        }


        // 중복확인
        if (!window.idChecked) {

            tipId.text('아이디 중복 체크를 실시해주세요.')
                .css('color', 'red');

            $('#id').focus();
            return;
        }


        // 비밀번호
        if (memPwd == '') {

            tipPwd.text('비밀번호를 입력해주세요.')
                .css('color', 'red');

            $('#pwd').focus();
            return;

        } else {

            tipPwd.text('');
        }


        // 비밀번호 확인 입력 안 함
        if (pwdCheck == '') {

            tipPwdCheck.text('비밀번호 확인을 입력해주세요.')
                .css('color', 'red');

            $('#pwdCheck').focus();
            return;
        }


        // 비밀번호 불일치
        if (memPwd != pwdCheck) {

            tipPwdCheck.text('비밀번호가 일치하지 않습니다.')
                .css('color', 'red');

            $('#pwdCheck').focus();
            return;

        } else {

            tipPwdCheck.text('비밀번호가 일치합니다.')
                .css('color', 'green');
        }


        // 이메일
        if (memEmail == '') {

            tipEmail.text('이메일을 입력해주세요.')
                .css('color', 'red');

            $('#email').focus();
            return;

        } else {

            tipEmail.text('');
        }


        // 전화번호
        if (hp1 == '' || hp2 == '' || hp3 == '') {

            tipHp.text('전화번호를 입력해주세요.')
                .css('color', 'red');

            $('#hp1').focus();
            return;

        } else {

            tipHp.text('');
        }


        // 주소
        if (memZipcode == '' || memAddress1 == '') {

            tipAddress.text('주소검색을 진행해주세요.')
                .css('color', 'red');

            return;
        }


        // 상세주소
        if (memAddress2 == '') {

            tipAddress.text('상세주소를 입력해주세요.')
                .css('color', 'red');

            $('#memAddress2').focus();
            return;

        } else {

            tipAddress.text('');
        }

        $.ajax({

            url: '/member/join',
            type: 'POST',

            data: {
                memId: memId,
                memPwd: memPwd,
                memEmail: memEmail,

                hp1: hp1,
                hp2: hp2,
                hp3: hp3,

                memZipcode: memZipcode,
                memAddress1: memAddress1,
                memAddress2: memAddress2
            },

            success: function(result) {

                if (result) {

                    alert('회원가입이 완료되었습니다.');

                    location.href = '/member/loginForm';

                } else {

                    window.idChecked = false;

                    tipId.text('이미 사용 중인 아이디입니다.')
                        .css('color', 'red');

                    $('#id').focus();
                }

            },

            error: function() {
                console.log('회원가입 요청 오류');
            }

        });

    });

});