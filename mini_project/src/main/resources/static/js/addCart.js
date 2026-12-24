$(document).ready(function(){
	
	console.log('addCart.js 로드됨');
	
	$('.cart-btn').on('click', function(){

	    const button = $(this);

	    $.ajax({
	        url: '/member/authCheck',
	        type: 'GET',
	        success: function(isLogin){

	            if(!isLogin){
	                $('.cart-modal-message')
	                    .text('로그인이 필요한 서비스입니다.');

	                $('.modal-cart')
	                    .text('로그인하기')
	                    .addClass('login-move');

	                $('#cartModal').css('display', 'flex');
	                return;
	            }

	            const prdNo = button.data('prd-no');
	            const cartQty = $('#qty').val();

	            $.ajax({
	                url: '/product/cart',
	                type: 'post',
	                data: {
	                    prdNo: prdNo,
	                    cartQty: cartQty
	                },
	                success: function(result){

	                    if(result){
	                        $('.cart-modal-message')
	                            .text('장바구니에 상품이 담겼습니다.');

	                        $('.modal-cart')
	                            .text('장바구니 보기')
	                            .removeClass('login-move');

	                        $('#cartModal').css('display', 'flex');
	                    }
	                },
	                error: function(){
	                    console.log('장바구니 담는 중 오류 발생');
	                }
	            });
	        }
	    });
	});
	
	$('.buy-btn').on('click', function(){

	    const button = $(this);

	    $.ajax({
	        url: '/member/authCheck',
	        type: 'GET',
	        success: function(isLogin){

	            if(!isLogin){
	                $('.cart-modal-message')
	                    .text('로그인이 필요한 서비스입니다.');

	                $('.modal-cart')
	                    .text('로그인하기')
	                    .addClass('login-move');

	                $('#cartModal').css('display', 'flex');
	                return;
	            }

	            const prdNo = button.data('prd-no');
	            const qty = $('#qty').val();

	            location.href =
	                '/order/direct?prdNo=' + prdNo + '&qty=' + qty;
	        }
	    });
	});
	
	
	$('.modal-close').on('click', function(){
		$('#cartModal').hide();
	});
	
	$('.modal-cart').on('click', function(){
		if($(this).hasClass('login-move')){
			location.href="/member/loginForm";
		}else{
			location.href="/product/cart/list";
		}
	});
});