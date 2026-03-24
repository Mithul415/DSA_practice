class Solution { 
    public String categorizeBox(
        int length, int width, int height, int mass) {
             boolean bulky = false; boolean heavy = false;

        if ((long) length * width * height >= 1000000000 ||
            length >= 10000 || width >= 10000 || height >= 10000) {
            bulky = true;
        }

        if (mass >= 100) {
            heavy = true;
        }

        switch ((bulky ? 1 : 0) * 2 + (heavy ? 1 : 0)) {
            case 3: return "Both";
            case 2: return "Bulky";
            case 1: return "Heavy";
            default: return "Neither";
        }
    }
}