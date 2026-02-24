
function retornaNumeroBonito(num1, num2) {
    for(let i = 0; num1 <= num2; i++) {
        if (num1 % 2 === 0 || num1 % 3 === 0 || num1 % 6 === 0) { 
            console.log(`Numeros bonitos: ${num1}`)
        }
        
        num1++
    }
}

retornaNumeroBonito(1, 25)