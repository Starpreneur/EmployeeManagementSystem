package org.example.myapp.components;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;

@Import(stylesheet = "context:css/NewCompanyHeader.css")
public class CompanyHeader {

    @Property
    private final String companyName = "Aethermind Inc";

    @Property
    private final String companyAddress = "123 Business St, New York, NY 10001";

}
