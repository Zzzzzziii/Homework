package tasks.task1;

public class License {
    private final String licenseColor;
    private final String licenseLevel;

    public License (String licenseColor, String licenseLevel) {
        this.licenseColor = licenseColor;
        this.licenseLevel = licenseLevel;
    }
    public String getLicenseColor() {
        return licenseColor;
    }


    public String getLicenseLevel() {
        return licenseLevel;
    }


}
