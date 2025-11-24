public record RemoveCharacter() {
    public static void main(String[] args) {
        String str1 = "computer", str2 = "cat";
        // for (char c : str2.toCharArray()) {
        // str1 = str1.replaceAll(c + "", "");
        // }
        StringBuffer sb = new StringBuffer();
        int arr[] = new int[26];
        for (char c : str2.toCharArray()) {
            arr[c - 'a']++;
        }
        for (char c : str1.toCharArray()) {
            if (arr[c - 'a'] == 0) {
                sb.append(c);
            }
        }
        System.out.println(sb);
    }
}
