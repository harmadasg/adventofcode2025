long sum = 0;

void main() throws IOException {
    var ranges = getRanges();
    ranges.forEach(this::processRange);
    System.out.println("\nAdding up all the invalid IDs in this example produces " + sum);
}

private void processRange(String input) {
    System.out.println("Processing range of " + input);

    String[] range = input.split("-");
    String start = range[0];
    String end = range[1];

    // generate numbers with repeating sequences in current range
    int repeatingStartIndex = Math.max(1, start.length() / 2);
    long repeatingStart = Long.parseLong(start.substring(0, repeatingStartIndex));
    int repeatingEndIndex = end.length() % 2 == 0 ? end.length() / 2 : end.length() / 2 + 1;
    long repeatingEnd = Long.parseLong(end.substring(0, repeatingEndIndex));

    var repeatingSequences = LongStream.range(repeatingStart, repeatingEnd + 1)
            .boxed()
            .map(String::valueOf)
            .map(x -> x + x)
            .map(Long::valueOf)
            .toList();

    var invalidIds = repeatingSequences.stream()
            .filter(x -> x >= Long.parseLong(start) && x <= Long.parseLong(end))
            .toList();

    if (invalidIds.isEmpty()) {
        System.out.println("    Range " + input + " has no invalid ids");
    } else {
        System.out.println("    Range " + input + " has the following invalid ids: " + invalidIds);
    }

    sum += invalidIds.stream().mapToLong(Long::valueOf).sum();
    System.out.println("    Current sum is " + sum);
}

private List<String> getRanges() throws IOException {
    return Files.lines(Paths.get("02/input"))
            .map(x -> x.split(","))
            .flatMap(Arrays::stream)
            .toList();
}
