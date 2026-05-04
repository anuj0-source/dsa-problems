void main() {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    char deli = sc.next().charAt(0);

    String num = n + "";

    if (num.length() < 4) {
        IO.println("Invalid input");
    } else {
        int i = num.length() - 4;

        List<Character> li = new ArrayList<>();

        int count = 0;
        li.add(deli);

        while (i >= 0) {
            if (count == 2) {
                li.add(0, deli);
                count = 0;
            }

            li.add(0,num.charAt(i));
            count++;



            i--;
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : li) {
            ans.append(ch);
        }

        ans.append(num.substring(num.length() - 3,num.length()));

        IO.println(ans);

    }
}
