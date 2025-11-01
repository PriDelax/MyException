public class IsGolemDefaultException {
    private static final String wronggolem = "ледяной голем";

    public static void checkTrueGolem(String wronggolem) throws GolemException {
        if (wronggolem.equals(wronggolem)) {
            throw new GolemException("Это был не сники голем...");
        }
    }
}
