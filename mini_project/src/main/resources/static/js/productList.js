
$(document).ready(function(){
	
	$('.product-delete-btn').on('click', function(){
		
		const prdNo = $(this).data('prd-no');
		
		$.ajax({
			url: '/admin/product/delete/' + prdNo,
			type:'delete',
			data:{
				prdNo : prdNo
			},
			success: function(result){
				if(result){
					location.reload();
				}else{
					console.log('삭제 실패');
				}
			},
			error:function(){
				console.log('상품 삭제 중 오류 발생')
			}
		});
	});
});