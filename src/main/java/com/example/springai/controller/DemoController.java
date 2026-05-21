package com.example.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final ChatClient chatClient;

    public DemoController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/ai/{userInput}")
    private String askQuestion(@PathVariable String userInput){
        return chatClient.prompt()
                .user(userInput)  //we add user input
                .call()// execute call to ai model (synchronously)
                .content();// get response as string
    }

    @GetMapping("/ai2/{userInput}")
    private String askQuestion2(@PathVariable String userInput){
        return chatClient
                .prompt(userInput)
                .call()// execute call to ai model (synchronously)
                .chatResponse() //return chatresponse
                .getResult()
                .getOutput()
                .getText();   // get response in text
    }
}
