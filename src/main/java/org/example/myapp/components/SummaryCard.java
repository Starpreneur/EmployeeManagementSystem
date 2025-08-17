package org.example.myapp.components;

import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.annotations.Property;
import org.example.myapp.model.SummaryCardRQ;

public class SummaryCard {

    @Property
    private String label;

    @Property
    private int value;

    @Property
    private String icon;

    @Property
    private String pageLink;

    @Parameter
    private SummaryCardRQ summaryCardRQ;

    public void setupRender() {
        this.icon = summaryCardRQ.getIcon();
        this.label = summaryCardRQ.getLabel();
        this.value = summaryCardRQ.getValue();
        if (pageLink != null) {
            this.pageLink = summaryCardRQ.getPageLink();
        }
    }

    public boolean isPageLink() {
        if (this.pageLink == null || this.pageLink.isEmpty()) {
            return false;
        }
        return true;
    }
}
