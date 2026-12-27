class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0) return "Green";
        else if(timer == 30) return "Orange";
        else if(30 < timer && timer <= 90) return "Red";
        else return "Invalid";
    }
}


//3894. Traffic Signal Color
//link:- https://leetcode.com/problems/traffic-signal-color/description/?envType=daily-question&envId=2026-12-27