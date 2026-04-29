import java.util.Random;

public class Password {
    public StringBuilder generatePassword(boolean lowercaseCheck, boolean uppercaseCheck, boolean specialCharCheck, boolean numCheck, int sizePass){

        Random random = new Random();

        int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        char[] uppercase = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        char[] lowercase = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        char[] specialChar = {'!', '@', '#', '$', '%', '¨', '&', '*', '(', ')', '-', '^', '_', '=', '+', '{', '}', '[', ']', '~', '<', '>', '/', '?', '|', '°', ';', ':', '.'};

        int totalChar = 0;
        if (lowercaseCheck) totalChar += lowercase.length;
        if (uppercaseCheck) totalChar += uppercase.length;
        if (specialCharCheck) totalChar += specialChar.length;
        if (numCheck) totalChar += num.length;

        StringBuilder resultad = new StringBuilder();
        for(int i = 0; i < sizePass; i++){
            int typeChar = random.nextInt(totalChar);
            if(lowercaseCheck && typeChar < lowercase.length){
                resultad.append(lowercase[typeChar]);
            } else if (uppercaseCheck && typeChar < (lowercaseCheck ? lowercase.length : 0) + uppercase.length) {
                resultad.append(uppercase[typeChar - (lowercaseCheck ? lowercase.length : 0)]);
            } else if (specialCharCheck && typeChar < (lowercaseCheck ? lowercase.length : 0) + (uppercaseCheck ? uppercase.length : 0) + specialChar.length) {
                resultad.append(specialChar[typeChar - ((lowercaseCheck ? lowercase.length : 0) +(uppercaseCheck ? uppercase.length : 0))]);
            } else if (numCheck && typeChar < (lowercaseCheck ? lowercase.length : 0) + (uppercaseCheck ? uppercase.length : 0) + (specialCharCheck ? specialChar.length : 0) + num.length) {
                resultad.append(num[typeChar - ((lowercaseCheck ? lowercase.length : 0) + (uppercaseCheck ? uppercase.length : 0) + (specialCharCheck ? specialChar.length : 0))]);
            }
        }
        return resultad;
    }
}

