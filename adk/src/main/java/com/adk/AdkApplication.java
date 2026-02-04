package com.adk;

import com.adk.agent.HelloTimeAgent;
import com.google.adk.agents.RunConfig;
import com.google.adk.runner.InMemoryRunner;

import com.google.adk.events.Event;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;
import com.google.adk.sessions.Session;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import static java.nio.charset.StandardCharsets.UTF_8;
import java.util.Scanner;

@SpringBootApplication
public class AdkApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdkApplication.class, args);

		RunConfig runConfig = RunConfig.builder().build();
		InMemoryRunner runner = new InMemoryRunner(HelloTimeAgent.ROOT_AGENT);
		Session session = runner
				.sessionService()
				.createSession(runner.appName(), "user1234")
				.blockingGet();


		try(Scanner scanner = new Scanner(System.in, UTF_8)){
			while (true){
				System.out.print("\nYou > ");
				String userInput = scanner.nextLine();
				if ("quit".equalsIgnoreCase(userInput)) {
					break;
				}
				Content userMsg = Content.fromParts(Part.fromText(userInput));
				Flowable<Event> events = runner.runAsync(session.userId(), session.id(), userMsg, runConfig);
				System.out.print("\nAgent > ");
				events.blockingForEach(event -> {
					if (event.finalResponse()) {
						System.out.println(event.stringifyContent());
					}
				});
			}
		}

	}

}
