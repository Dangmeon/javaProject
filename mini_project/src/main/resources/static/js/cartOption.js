
$(document).ready(function(){
	
	updateTotalPrice();
	
	$('.plus').on('click', function(){

	    const cartItem = $(this).closest('.cart-item');

	    const cartNo = cartItem.data('cart-no');
	    const qtyInput = cartItem.find('.qty');

	    let cartQty = Number(qtyInput.val());

	    cartQty++;

	    qtyInput.val(cartQty);

	    console.log(cartNo, cartQty);
		
		const price = Number(cartItem.data('price'));
		const totalPrice = price * cartQty;

		cartItem.find('.item-price')
		    .text(totalPrice.toLocaleString() + '원');
		
		updateTotalPrice();
		
		$.ajax({
		    url: '/product/cart/update',
		    type: 'post',
		    data: {
		        cartNo: cartNo,
		        cartQty: cartQty
		    }
		});
	});
	
	$('.minus').on('click', function(){

	    const cartItem = $(this).closest('.cart-item');

	    const cartNo = cartItem.data('cart-no');
	    const qtyInput = cartItem.find('.qty');

	    let cartQty = Number(qtyInput.val());

	    if(cartQty <= 1){
	        return;
	    }

	    cartQty--;

	    qtyInput.val(cartQty);

	    console.log(cartNo, cartQty);
		
		const price = Number(cartItem.data('price'));
		const totalPrice = price * cartQty;

		cartItem.find('.item-price')
		    .text(totalPrice.toLocaleString() + '원');
			
		updateTotalPrice();
		
		$.ajax({
		    url: '/product/cart/update',
		    type: 'post',
		    data: {
		        cartNo: cartNo,
		        cartQty: cartQty
		    }
		});
	});
	
	function updateTotalPrice(){

	    let total = 0;

	    $('.item-check:checked').each(function(){

	        const cartItem = $(this).closest('.cart-item');

	        const price = Number(cartItem.data('price'));
	        const cartQty = Number(cartItem.find('.qty').val());

	        total += price * cartQty;
	    });

	    $('.product-total')
	        .text(total.toLocaleString() + '원');

	    $('.total-price')
	        .text(total.toLocaleString() + '원');
	}
	
	$('#checkAll').on('click', function(){
		let check = $('#checkAll').prop("checked");
		
		if(check){
			$('.item-check').prop('checked', true);
		}else{
			$('.item-check').prop('checked', false);
		}
		
		updateTotalPrice();
	});
	
	$('.item-check').on('change', function(){

	    const total = $('.item-check').length;
	    const checked = $('.item-check:checked').length;

		if (total != checked) {
		    $('#checkAll').prop('checked', false);
		} else {
		    $('#checkAll').prop('checked', true);
		}
		
		updateTotalPrice();
	});
	
	$('.selected-delete-btn').on('click', function(){
		let check = $('.item-check').is(':checked');
		
		if(check){
			let checkArr = new Array();
			$('.item-check:checked').each(function(){
				console.log($(this).val());
				checkArr.push($(this).val());
			});
			
			$.ajax({
				url: '/product/cart/delete',
				type:'delete',
				data:{
					cartNo: checkArr
				},
				success:function(result){
					if(result){
						location.href="/product/cart/list";
					}
				},
				error:function(){
					console.log('장바구니 삭제 중 오류 발생');
				}
			})
		}else{
			alert("선택된 상품이 없습니다.");
		}
	});
	
    $('.delete-btn').on('click', function() {
		
		const cartNo = $(this).data('cart-no');
				
        $.ajax({
            url: '/product/cart/delete',
            type: 'delete',
            data: {
                cartNo : [cartNo]
            },
            success: function(result) {
                if (result) {
                    location.href = "/product/cart/list";
                }
            },
            error: function() {
                console.log('장바구니 삭제 중 오류 발생');
            }
        });
    });
	
	$('.selected-order-btn').on('click', function(){

	    let check = $('.item-check').is(':checked');

	    if(check){
	        $('#orderForm').submit();
	    }else{
	        alert('선택된 상품이 없습니다.');
	    }
	});
	
	$('.all-order-btn').on('click', function(){

	    $('.item-check').prop('checked', true);

	    $('#orderForm').submit();
	});
})