class Solution {
    public int countCollisions(String directions) {
        char lastCh = directions.charAt(0);
        int colision = 0;
        int right = lastCh == 'R' ? 1 : 0;

        for(int i=1; i<directions.length(); i++) {
            char c = directions.charAt(i);
            if(c == 'R') {
                if(lastCh == 'S' || lastCh == 'L') {
                   lastCh = 'R';
                }
                right++;
            }else if(c == 'L') {
                if(lastCh == 'S'){
                    colision++;
                }else if(lastCh == 'R') {
                    colision += right+1;
                    right = 0;
                    lastCh = 'S';
                }
            }else {
                if(lastCh == 'R') {
                    colision += right;
                    right = 0;
                    lastCh = 'S';
                }else if(lastCh == 'L') {
                    lastCh = 'S';
                }
            }
        }
        return colision;
    }
}