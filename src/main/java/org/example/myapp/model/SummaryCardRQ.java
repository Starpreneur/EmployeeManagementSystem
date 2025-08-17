package org.example.myapp.model;

public class SummaryCardRQ {

    private String label;

    private String icon;

    private int value;

    private String pageLink;

    public SummaryCardRQ(String label, String icon, int value) {
        this.label = label;
        this.icon = icon;
        this.value = value;
    }

    public SummaryCardRQ(String label, String icon, int value, String pageLink) {
        this.label = label;
        this.icon = icon;
        this.value = value;
        this.pageLink = pageLink;
    }

    public String getLabel() {
        return label;
    }

    public String getIcon() {
        return icon;
    }

    public int getValue() {
        return value;
    }

    public String getPageLink() {
        return pageLink;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public void setPageLink(String pageLink) {
        this.pageLink = pageLink;
    }
}
