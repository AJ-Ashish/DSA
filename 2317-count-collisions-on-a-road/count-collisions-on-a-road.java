class Solution {
    public int countCollisions(String directions) {
        int n = directions.length();
        int i = 0;
        int j = n-1;
        while(i < n && directions.charAt(i) == 'L') {
            i++;
        }
        while(j >= 0 && directions.charAt(j) == 'R') {
            j--;
        }
        int colision = 0;
        while(i <= j) {
            if(directions.charAt(i) != 'S') {
                colision++;
            }
            i++;
        }
        return colision;
    }
}


// class Solution {
//     public int countCollisions(String directions) {
//         char lastCh = directions.charAt(0);
//         int colision = 0;
//         int right = lastCh == 'R' ? 1 : 0;

//         for(int i=1; i<directions.length(); i++) {
//             char c = directions.charAt(i);
//             if(c == 'R') {
//                 if(lastCh == 'S' || lastCh == 'L') {
//                    lastCh = 'R';
//                 }
//                 right++;
//             }else if(c == 'L') {
//                 if(lastCh == 'S'){
//                     colision++;
//                 }else if(lastCh == 'R') {
//                     colision += right+1;
//                     right = 0;
//                     lastCh = 'S';
//                 }
//             }else {
//                 if(lastCh == 'R') {
//                     colision += right;
//                     right = 0;
//                     lastCh = 'S';
//                 }else if(lastCh == 'L') {
//                     lastCh = 'S';
//                 }
//             }
//         }
//         return colision;
//     }
// }