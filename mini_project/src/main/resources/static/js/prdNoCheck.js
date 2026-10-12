$(document).ready(function() {

    window.prdNoChecked = false;

    $('.prd-no-check').on('click', function() {

        const prdNo = $('#prdNo').val();
        const tip = $('.prd-no-tip');

        if (prdNo == "") {
            tip.text('상품번호를 입력해주세요.')
                .css('color', 'red');

            return;
        }

        $.ajax({
            url: '/admin/product/prdNoCheck',
            type: 'GET',
            data: {
                prdNo: prdNo
            },
            success: function(result) {
                if (result) {
                    window.prdNoChecked = true;
                    tip.text('사용 가능한 상품번호입니다.')
                        .css('color', 'green');
                } else {
                    window.prdNoChecked = false;
                    tip.text('이미 사용 중인 상품번호입니다.')
                        .css('color', 'red');
                }
            },
            error: function() {
                console.log('상품번호 중복 검사 오류');
            }
        });
    });

    $('#prdNo').on('input', function() {
        window.prdNoChecked = false;
        $('.prd-no-tip').text('');
    });
	
	$('.product-form').on('submit', function(e){
	    if(!window.prdNoChecked){
	        e.preventDefault();

	        $('.prd-no-tip')
	            .text('상품번호 중복확인을 해주세요.')
	            .css('color', 'red');
	        return;
	    }
	});

});