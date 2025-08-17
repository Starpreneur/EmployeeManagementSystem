package org.example.myapp.services.ChatBotService;

import org.apache.tapestry5.json.JSONObject;
import org.dom4j.io.STAXEventReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ChatBotServiceImpl implements ChatBotService{

    public static final String CHAT_BOT_URL = "http://localhost:8090/api/v1/ask/getAIResponse";

    @Autowired
    RestTemplate restTemplate;

    @Override
    public String callChatBot(String userQuery) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("userQuery",userQuery);

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(jsonObject.toString(),httpHeaders);
        ResponseEntity<String> responseEntity = restTemplate.exchange(CHAT_BOT_URL, HttpMethod.POST,entity,String.class);
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            return responseEntity.getBody();
        }else {
            return "Sorry,I didn't get your query";
        }
    }
}
