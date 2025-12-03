namespace consoleExtencions
{
    public class ConsoleExtencions
    {
        public static int GetInt(string message)
        {
            Console.Write(message);
            var input = Console.ReadLine();
            if (int.TryParse(input, out int result))
             {
                return result;
             }
             else
             {
                return 0;
             }

        }
    }
}
