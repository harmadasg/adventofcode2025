// https://adventofcode.com/2025/day/1
void main() throws IOException {
    var simpleSafe = new SimpleSafe();
    var complexSafe = new ComplexSafe();

    var inputFile = Paths.get("01/input");
    var safeActions = Files.readAllLines(inputFile).stream()
            .map(this::createSafeActions)
            .toList();

    safeActions.forEach(action -> action.accept(simpleSafe));
    safeActions.forEach(action -> action.accept(complexSafe));

    System.out.println("The final password for simple safe is " + simpleSafe.getPassword());
    System.out.println("The final password for complex safe is " + complexSafe.getPassword());
}

private Consumer<? super SimpleSafe> createSafeActions(String input) {
    int times = Integer.parseInt(input.substring(1));
    return input.startsWith("L") ? (safe -> safe.rotateLeft(times)) : (safe -> safe.rotateRight(times));
}

static class SimpleSafe {

    protected int position = 50;
    protected int password = 0;

    SimpleSafe() {
        System.out.println("The dial starts by pointing at " + position + ".");
    }

    int getPassword() {
        return password;
    }

    void rotateRight(int times) {
        position = (position + times) % 100;

        if (position == 0) {
            password++;
        }
        System.out.println("The dial is rotated R" + times + " to point at " + position + ".");
    }

    void rotateLeft(int times) {
        position = (position - times + times * 100) % 100;

        if (position == 0) {
            password++;
        }
        System.out.println("The dial is rotated L" + times + " to point at " + position + ".");
    }
}

static class ComplexSafe extends SimpleSafe {

    @Override
    void rotateRight(int times) {
        int prevPosition = position;
        position = (position + times) % 100;

        if (prevPosition > position) {
            password++;
        }

        password = password + times / 100;

        System.out.println("The dial is rotated R" + times + " to point at " + position + ".");
    }

    @Override
    void rotateLeft(int times) {
        int prevPosition = position;
        position = (position - times + times * 100) % 100;

        if (position == 0 || prevPosition != 0 && prevPosition < position) {
            password++;
        }

        password = password + times / 100;

        System.out.println("The dial is rotated L" + times + " to point at " + position + ".");
    }
}
