using consoleExtencions;

var response = string.Empty;
do
{
    var number1 = ConsoleExtencions.GetInt("Ingrese primer numero: ");
    var number2 = ConsoleExtencions.GetInt("Ingrese segundo numero: ");
    var number3 = ConsoleExtencions.GetInt("Ingrese tercer numero: ");

    Console.Write("Desea continuar [S/N]? ");
    response = Console.ReadLine()!.ToUpper();

} while (response == "S");
