package com.bomfim.spring.integration;

import io.gatling.javaapi.core.CoreDsl;
import io.gatling.javaapi.core.PopulationBuilder;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpDsl;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class AppCall extends Simulation {

    private static final HttpProtocolBuilder HTTP_PROTOCOL_BUILDER = setupProtocolForSimulation();
    private static final ScenarioBuilder SCENARIO_V1_BUILDER = callAppEndpointV1();
    private static final ScenarioBuilder SCENARIO_V2_BUILDER = callAppEndpointV2();

    public AppCall() {
        PopulationBuilder scenarioV1 = SCENARIO_V1_BUILDER.injectOpen(rampUsersPerSec(10).to(300).during(Duration.ofSeconds(10)),
                constantUsersPerSec(300).during(Duration.ofSeconds(10)));
        PopulationBuilder scenarioV2 = SCENARIO_V2_BUILDER.injectOpen(rampUsersPerSec(10).to(300).during(Duration.ofSeconds(10)),
                constantUsersPerSec(300).during(Duration.ofSeconds(10)));
        setUp(scenarioV1, scenarioV2)
                .protocols(HTTP_PROTOCOL_BUILDER)
                .assertions(
                        global().responseTime().max().lte(5000),
                        global().successfulRequests().percent().gt(90d));
    }

    private static HttpProtocolBuilder setupProtocolForSimulation() {
        return HttpDsl.http.baseUrl("http://localhost:8080")
                .acceptHeader("application/json")
                .maxConnectionsPerHost(10)
                .userAgentHeader("Gatling/Performance Test");
    }

    private static ScenarioBuilder callAppEndpointV1() {
        return CoreDsl.scenario("Load Test Creating Orders v1")
                .exec(http("call-app-v1").get("/app")
                        .header("x-version", "v1")
                        .header("Content-Type", "application/json")
                        .check(status().is(200)));
    }

    private static ScenarioBuilder callAppEndpointV2() {
        return CoreDsl.scenario("Load Test Creating Orders v2")
                .exec(http("call-app-v2").get("/app")
                        .header("x-version", "v2")
                        .header("Content-Type", "application/json")
                        .check(status().is(200)));
    }

}
