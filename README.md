# resilience4j retry demo

This repository contains a very simple demonstration of how the retry mechanism works in a Spring Boot application using
the [resilience4j](https://resilience4j.readme.io/) library

> Reference documentation used:
> * [resilience4j documentation](https://resilience4j.readme.io/docs/getting-started)
> * Spring Boot reactive REST service [guide](https://spring.io/guides/gs/reactive-rest-service)

## Running
Run `api-server` to act as the service that will be "unreliable" and will need to be called multiple times
* This server just throws HTTP 500 on every request, simulating a service that is having issues and cant complete requests

Run `resilience-retry` to act as the client that is calling this unreliable API. When a request is made to
`/reliable/web`, the client will set up a retry configuration in order to make a calls to the API service that will
automatically be retried using an exponential backoff time delay between attempts.
* The initial request to `/reliable/web` is a GET request and can be made just by visiting the URL in a web browser

## `api-server` info
* `api-server` is a subproject that acts as a really unreliable API. The API will just return 500 errors to the caller
* This application will also log the amount of time between requests (in milliseconds), and this elapsed time will be reset after 10 seconds
  * This is useful to see how the backoff delay increases exponentially with each subsequent retry