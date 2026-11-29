class Solution {
    public String[] assignUmbrella(int[] rain) {
        String[] arr = new String[rain.length];
        int alice = 0;
        int bob = 0;
        for(int i = 0;i < rain.length - 1;i++) {
            String s = "None";
            if(bob >= alice) {
                if(rain[i] == 1) {
                    if(rain[i+1] == 1) {
                        s = "Alice";
                        alice++;
                    }
                    else {
                        s = "Bob";
                        bob++;
                    }
                }
            }
            else {
                if(rain[i] == 1) {
                    s = "Bob";
                    bob++;
                }
            }
            arr[i] = s;
        }
        if(rain[rain.length - 1] == 0) arr[rain.length - 1] = "None";
        else arr[rain.length - 1] = "Bob";
        return arr;
    }
}