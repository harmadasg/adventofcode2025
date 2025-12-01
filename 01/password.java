// https://adventofcode.com/2025/day/1
void main() throws IOException {
    var safe = new Safe();

    var inputFile = Paths.get("01/input");
    var safeActions = Files.readAllLines(inputFile).stream()
            .map(this::createSafeActions);

    safeActions.forEach(action -> action.accept(safe));

    System.out.println("The final password is " + safe.getPassword());
}

private Consumer<Safe> createSafeActions(String input) {
    int times = Integer.parseInt(input.substring(1));
    return input.startsWith("L") ? (safe -> safe.rotateLeft(times)) : (safe -> safe.rotateRight(times));
}

static class Safe {

    private int position = 50;
    private int password = 0;

    Safe() {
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
