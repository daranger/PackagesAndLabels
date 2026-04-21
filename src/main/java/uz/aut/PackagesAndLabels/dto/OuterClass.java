package uz.aut.PackagesAndLabels.dto;

public class OuterClass {
    public static class InnerConfig {
        public String calculateSum(String a, String b) {
            try {
                int result = Integer.parseInt(a.trim()) + Integer.parseInt(b.trim());
                return String.valueOf(result);
            } catch (NumberFormatException e) {
                return "Error";
            }
        }

        public String getButtonText() {
            return "Add Numbers";
        }
    }
}