package org.example.myapp.components;

import org.apache.tapestry5.ComponentEventCallback;
import org.apache.tapestry5.ComponentResources;
import org.apache.tapestry5.MarkupWriter;
import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.annotations.SetupRender;
import org.apache.tapestry5.ioc.annotations.Inject;

public class WishBanner {

    @Parameter(required = true)
    @Property
    private String gender;

    @Inject
    private ComponentResources componentResources;

    @SetupRender
    void renderBanner(MarkupWriter writer){
        String bgColor = "blue";
        if (gender.equals("Female")){
            bgColor = "Pink";
        }

        writer.element("div",
                "style", "background-color:" + bgColor + "; padding: 10px; text-align: center; color: white;"
        );
        writer.write("🎉 Happy Birthday! 🎂");
        writer.end();

        componentResources.triggerEvent("BirthDayBanner",null, (ComponentEventCallback<Boolean>) eventResult -> true);
    }
}
