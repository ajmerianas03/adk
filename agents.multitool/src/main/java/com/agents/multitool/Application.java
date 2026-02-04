package com.agents.multitool;

import com.agents.multitool.agent.MultiToolAgent;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


import com.google.adk.agents.RunConfig;
import com.google.adk.events.Event;
import com.google.adk.runner.InMemoryRunner;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);



		// Build run configuration
		RunConfig runConfig = RunConfig.builder().build();

		// Initialize ADK runner and session
		InMemoryRunner runner = new InMemoryRunner(MultiToolAgent.ROOT_AGENT);
		Session session = runner.sessionService()
				.createSession(runner.appName(), "user1234")
				.blockingGet();

		// Console loop
		try (Scanner scanner = new Scanner(System.in, UTF_8)) {
			while (true) {
				System.out.print("\nYou > ");
				String userInput = scanner.nextLine();
				if ("quit".equalsIgnoreCase(userInput)) {
					System.out.println("Agent > Goodbye!");
					break;
				}

				Content userMsg = Content.fromParts(Part.fromText(userInput));
				Flowable<Event> events =
						runner.runAsync(session.userId(), session.id(), userMsg, runConfig);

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
