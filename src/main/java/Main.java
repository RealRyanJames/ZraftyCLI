import DBConnections.DBConnection;
import MathFunctions.Mth;

interface IEmpty {}

static class Messages implements IEmpty {
    public boolean _isBlank(String messageHeader) {
        return messageHeader.contentEquals("");
    }
}

enum Selections {
    ADD,
    SUB,
    MUL,
    DIV
}

interface Selection {
    String GetSelection(Selections selections);
}

static class MaxPickedSelections implements Selection {

    @Override
    public String GetSelection(Selections selections) {
        return GetSelections(selections);
    }
}

static String GetSelections(Selections selections) {

    switch (selections) {
        case Selections.ADD -> {
            return "+";
        }

        case Selections.SUB -> {
            return "-";
        }

        case Selections.MUL -> {
            return "*";
        }

        case Selections.DIV -> {
            return "/";
        }

        default -> {
            return "Cannot Find Math Operator";
        }
    }
}

public static String upper(String message) {
    return message.toUpperCase();
}

public void SendMessage() {
    System.out.println(this.upper("Empty"));
}

enum Routes {
    Home,
    Math
}

String GetRoute(Routes route) {

    if (route.equals(Routes.Home)) {
        return "/";
    }
    return route.equals(Routes.Math) ? "/Math" : null;
}

static class IntroSystem {
    public IntroSystem() {}

    public void getUpper() {
        System.out.println(Get());
    }
}


static class Scan {
    protected Scanner GetScanner() {
        return new Scanner(System.in);
    }
}

void PrintCorrectMessage(String elementMessage, int n1, String op, int n2, int answer) {

    if (op.equalsFoldCase("+") && answer == n1 + n2) {
        System.out.println("You Are Correct That" + n1 + n2 + "=" + answer);
    }

    if (elementMessage.equalsFoldCase("Correct")) {

        System.out.println("Correct".toUpperCase(Locale.ROOT));
    }

    else if (elementMessage.equalsFoldCase("Incorrect")) {

        System.out.println("Incorrect".toUpperCase(Locale.ROOT));
    }
}


void main() throws Exception {

    IntroSystem log = new IntroSystem();
    log.getUpper();

    Scan sc = new Scan();
    Messages messageHeader = new Messages();
    Scanner s = sc.GetScanner();
    String str = s.nextLine();

    int i = str.length();

    if (i > 1) {

        if (messageHeader._isBlank(str)) {
            SendMessage();
        }

        if (str.contains("/")) {
            Routes home = Routes.Home;
            System.out.println(GetRoute(home));
        }

        if (str.equalsFoldCase("Math")) {

            List<String> operatorElements = new ArrayList<>();
            operatorElements.add("+");
            operatorElements.add("-");
            operatorElements.add("*");
            operatorElements.add("/");

            Random rand = new Random();
            int size = rand.nextInt(0, 4);

            boolean hasAdd = operatorElements.get(size).equals(
                    new MaxPickedSelections()
                            .GetSelection(Selections.ADD)
            );

            if (hasAdd) {

                System.out.println(Mth.Number_1() + " + " + Mth.Number_2());

                int numberAnswer = sc.GetScanner().nextInt();
                if (numberAnswer == Mth.Add(Mth.Number_1(), Mth.Number_2())) {
                    PrintCorrectMessage("Correct", (int) Mth.Number_1(), "+", (int)Mth.Number_2(),numberAnswer);
                }
                else {
                    PrintCorrectMessage("Incorrect", (int) Mth.Number_1(), "+", (int)Mth.Number_2(), numberAnswer);
                }
            } else {
                throw new Exception("Cannot Find Add Operator");
            }
        }

        DBConnection db = new DBConnection();
        db.onConnectionStatus(str);

        System.out.println("Command from User: " + str);
    }

    s.close();
}

static String upperString() {
    return "Welcome to Zrafty CLI Tool".toUpperCase(Locale.ROOT);
}

public static StringBuilder Get() {
    return new StringBuilder()
            .append(upperString());
}