$(document).ready(function(){

    let isLogin = false;

    $.ajax({
        url: '/member/authCheck',
        type: 'GET',

        success: function(result){

            isLogin = result;

            if(result){
                $('#guestMenu').hide();
                $('#userMenu').show();
            }else{
                $('#guestMenu').show();
                $('#userMenu').hide();
            }
        }
    });


    $('.login-required').on('click', function(e){

        if(!isLogin){
            e.preventDefault();

            $('.modal').css('display', 'flex');
        }
    });


    $('.modal-confirm-btn').on('click', function(){

        location.href = '/member/loginForm';

    });

});