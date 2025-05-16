public class studentPoll {
    public static void main(String[] args) {
        int[] responses = {1,2,5,4,3,5,2,1,3,3,1,4,3,3,3,2,3,3,2,14};
//        array of frequency counter
        int [] frequency = new int[6];
//        for each answer, select response element and use that value
//        ask frequency index to determine which element to increment
        for (int answer = 0; answer < responses.length; answer++) {
            try {
                ++frequency[responses[answer]];
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(e);
                System.out.println("responses[] =  " + answer + responses[answer]);
            }
        }
        System.out.printf("%s%10s%n", "Rating", "frequency");
//        Output each array element's value
        for(int rating = 1; rating < frequency.length; rating++) {
            System.out.printf("%6d%10d%n", rating, frequency[rating]);
        }
    }
}
