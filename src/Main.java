import java.util.Scanner;
//ледяного голема брать ЗАПРЕЩЕНО! НИ В КОЕМ СЛУЧАЕ НЕ ПРОВЕРЯТЬ ЭТО ДОМА!
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Собрано 7 карт из хога 2,6. Осталось выбрать голема: ");
        String chooseGolem = scanner.next();

        try {
            IsGolemDefaultException.checkTrueGolem(chooseGolem);
            System.out.println("Пора отправляться в бой!");
        } catch (GolemException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}