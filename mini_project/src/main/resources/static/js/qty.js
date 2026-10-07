$(document).ready(function(){
	
	let qty = 1;
	
	const price = Number($('.selected-price').data('price'));
	
	$('.plus').on('click', function(){
		qty++;
		
		$("#qty").val(qty);
		
		const total = price * qty;
		
		$('.selected-price').text(total.toLocaleString() + '원');
		$('.total-price').text(total.toLocaleString() + '원');
	});
	
	$('.minus').on('click', function(){
		
		if(qty <= 1){
			return;
		}
		
		qty--;
		
		$("#qty").val(qty);
		
		const total = price * qty;
		
		$('.selected-price').text(total.toLocaleString() + '원');
		$('.total-price').text(total.toLocaleString() + '원');
	});
});