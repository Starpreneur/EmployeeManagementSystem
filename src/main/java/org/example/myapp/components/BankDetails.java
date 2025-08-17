package org.example.myapp.components;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BankDetails {

    @Parameter
    @Property
    private String bankName;

    @Parameter
    @Property
    private String IFSCCode;

    @Parameter
    @Property
    private String accountNumber;

    @Parameter
    @Property
    private String IBAN;

    @Parameter
    @Property
    private String country;

    @Parameter
    @Property
    private String city;

    @Parameter
    @Property
    private String branchName;


    public SelectModel getCountryModel() {
        List<OptionModel> options = Arrays.asList(
                new OptionModelImpl("India"),
                new OptionModelImpl("USA"),
                new OptionModelImpl("South Africa"),
                new OptionModelImpl("United Kingdom"),
                new OptionModelImpl("France"),
                new OptionModelImpl("Italy")
        );
        return new SelectModelImpl(null,options);
    }
}
