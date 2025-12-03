using consoleExtencions;
var response = string.Empty;
do {    
    var number = ConsoleExtencions.GetInt("Ingrese numero: ");
    if(int.TryParse(Console.ReadLine()!, out number))
    if(number % 2 == 0)
    {
    Console.WriteLine($"El numero: {number} ingresado es par.");
    }
    else
    {
    Console.WriteLine($"El numero: {number} ingresado es impar. ");
    }
    else
    { 
    }
    Console.Write("Desea continuar [S/N]? ");
    response = Console.ReadLine()!.ToUpper();  
} while (response == "S");