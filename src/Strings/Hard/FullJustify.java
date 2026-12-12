// 68. Text Justification

package Strings.Hard;

import java.util.*;

class FullJustify {
    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        List<String> line = new ArrayList<>();

        // len does not include spaces between words. Those are accounted for separately.
        int len = 0, i = 0;
        
        while(i < words.length){
            if(len + line.size() + words[i].length() > maxWidth){

                // Line complete
                int extraSpace = maxWidth - len;
                int gaps = Math.max(1, line.size() - 1);

                int spaces = extraSpace / gaps;
                int remainder = extraSpace % gaps;

                for(int j = 0; j < Math.max(1, line.size()-1); j++){
                    line.set(j, line.get(j) + " ".repeat(spaces));

                    if(remainder > 0){
                        line.set(j, line.get(j) + " ");
                        remainder--;
                    }
                }

                res.add(String.join("", line));

                // Reset line and length
                line = new ArrayList<>();
                len = 0;
            }
            
            line.add(words[i]);
            len += words[i].length();
            i++;
        }

        // Handling last line
        String lastline = String.join(" ", line);

        int trailSpace = maxWidth - lastline.length();

        res.add(lastline  + " ".repeat(trailSpace));

        return res;
    }

    public static void main(String[] args) {
        
        String[]  words = {"This", "is", "an", "example", "of", "text", "justification."};
        int maxWidth = 16;
        // Output:
        // [
        //    "This    is    an",
        //    "example  of text",
        //    "justification.  "
        // ]

        List<String> ans = fullJustify(words, maxWidth);
        System.out.println(ans);

    }
}
