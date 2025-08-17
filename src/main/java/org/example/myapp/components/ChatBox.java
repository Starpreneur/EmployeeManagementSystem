package org.example.myapp.components;

import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.ajax.AjaxResponseRenderer;
import org.example.myapp.services.ChatBotService.ChatBotService;

import java.util.ArrayList;
import java.util.List;

@Import(stylesheet = "context:css/ChatBox.css")
public class ChatBox {

    @Inject
    private ChatBotService chatBotService;

    @Property
    private String userQuery;

    @InjectComponent
    private Form chatBoxForm;

    @Property
    @Persist //to persist the list on re-render
    private List<Message> messages ;

    @Property
    private Message message;

    @Parameter
    private String employee;

    @InjectComponent("chatZone")
    private Zone chatBoxZone;

    @Inject
    private AjaxResponseRenderer ajaxResponseRenderer;

    void setupRender() {
        if (messages == null) {
            messages = new ArrayList<>();
        }
    }

    public void onValidateFromChatBoxForm() {
        if (this.userQuery.isEmpty()) {
            chatBoxForm.recordError("Empty Query");
        }
    }

    //The error Could not find a coercion from type java.lang.String to type org.example.myapp.components.
    // ChatBox$Message arises because Tapestry cannot automatically convert the submitted form value (a string) back into a ChatBox.Message object.
    // This typically happens when you place a <t:loop> inside a <t:form> without providing a way to map looped objects through form submission.
    // In Tapestry, a loop inside a form must either run in “iteration” mode or use a ValueEncoder so that the framework can track which object each row represents
    //tapestry.apache.org
    //stackoverflow.com
    //Without this, Tapestry’s type coercion fails (it doesn’t know how to turn the string back into a Message), producing the error above.
    //
    //In practice, this means the loop in ChatBox.tml needs additional parameters. For example:
    //
    //Use formState="iteration": If the messages list does not change between rendering and submit, add formState="iteration" to the <t:loop>.
    // This tells Tapestry to use the same list instance on submission, matching items by index

    public Object onSuccess() {
        //1.Add User and message
        messages.add(new Message(employee,userQuery));

        //2.Add ChatBot microservice response
        String botResponse = chatBotService.callChatBot(userQuery);
        messages.add(new Message("Bot",botResponse));

        // 3.Re-render only the chat zone (no full page reload)
        ajaxResponseRenderer.addRender(chatBoxZone);

        //4.Empty user query
        userQuery = "";

        return null;
    }

    public class Message {
        private final String from;
        private final String text;

        public Message(String from,String text) {
            this.from = from;
            this.text = text;
        }


        public String getFrom() {
            return from;
        }

        public String getText() {
            return text;
        }
    }
}
