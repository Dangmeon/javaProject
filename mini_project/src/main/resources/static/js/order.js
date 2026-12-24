$(document).ready(function(){

    let total = 0;

    $('.order-product').each(function(){

        const price = Number($(this).data('price'));
        const qty = Number($(this).data('qty'));

        total += price * qty;
    });

    $('.product-total')
        .text(total.toLocaleString() + '원');

    $('.final-price')
        .text(total.toLocaleString() + '원');


    $('.order-btn').on('click', function(){

        let receiver = $('input[name="orderReceiver"]').val();
        let phone = $('input[name="orderPh"]').val();
        let zipcode = $('input[name="orderZipCode"]').val();
        let address1 = $('input[name="orderAddress1"]').val();

        if(receiver == ''){
            alert('받는 사람을 입력해주세요.');
            return;
        }

        if(phone == ''){
            alert('전화번호를 입력해주세요.');
            return;
        }

        if(zipcode == '' || address1 == ''){
            alert('배송지를 입력해주세요.');
            return;
        }

        $('#orderInsertForm').submit();
    });

});