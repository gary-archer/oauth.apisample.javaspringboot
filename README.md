# Final Java Spring Boot API

[![Codacy Badge](https://app.codacy.com/project/badge/Grade/d53806f11b754e5bafee8a4f298bb60c)](https://app.codacy.com/gh/gary-archer/oauth.apisample.javaspringboot/dashboard?utm_source=gh&utm_medium=referral&utm_content=&utm_campaign=Badge_grade)

[![Known Vulnerabilities](https://snyk.io/test/github/gary-archer/oauth.apisample.javaspringboot/badge.svg?targetFile=build.gradle)](https://snyk.io/test/github/gary-archer/oauth.apisample.javaspringboot?targetFile=build.gradle)

The final OAuth secured Java API code sample, which returns mock `investments` data:

- The API takes finer control over claims-based authorization to enable security with good manageability.
- The API uses structured logging and log aggregation, for the best supportability.

### API Behaviors

The API can run as part of an OAuth end-to-end setup, to serve my blog's frontend clients.\
Running the API in this manner forces it to be consumer-focused to its clients:

![SPA and API](./images/spa-and-api.png)

The API uses productive test-driven development and mocks the authorization server.  
Tests send user-level access tokens to the API to verify all security conditions.  

![Test Driven Development](./images/tests.png)

The API also writes structured JSON technical support and audit logs.  
The logs include identity attributes from OAuth JWT access tokens.  

## Local Development Quick Start

Run the code sample from a terminal on Linux, macOS or Windows (with Git bash).  
The API uses [Real World OAuth Development URLs](https://github.com/gary-archer/oauth.blog/blob/master/public/posts/oauth-infrastructure-setup.mdx) on a local computer.    

### Prerequisites

Your local computer must have the following tools:

- A Java 25+ SDK
- OpenSSL 3+
- Docker and Docker Compose

### Administrator Setup

You must use admin permissions to configure infrastructure before you run the code.  
First, add DNS entries to your `/etc/hosts` file:

```bash
127.0.0.1 localhost api.authsamples-dev.com login.authsamples-dev.com
```

Then specify a secrets folder and create development certificates:

```bash
export SECRETS_FOLDER="$HOME/secrets"
mkdir -p "$SECRETS_FOLDER"
./certs/create.sh
```

Then, configure [HTTPS Trust](https://github.com/gary-archer/oauth.blog/blob/master/public/posts/developer-ssl-setup.mdx#trusting-a-root-certificate-in-java-apis) for the development root certificate authority:

```bash
sudo "$JAVA_HOME/bin/keytool" -import -alias authsamples.ca -cacerts -file ./certs/authsamples-dev.ca.crt -storepass changeit -noprompt
```

### Run the Code

Then run the API, which does not require admin permissions.  
The script also runs an API gateway that exposes the API at *https://api.authsamples-dev.com:444/investments*.  

```bash
./start.sh
```

### Test the API

Stop the API, then re-run it with a test configuration:

```bash
./testsetup.sh
```

Then run integration tests and a load test:

```bash
./integration_tests.sh
./load_test.sh
```

## Further Details

* See the [API Journey - Server Side](https://github.com/gary-archer/oauth.blog/tree/master/public/posts/api-journey-server-side.mdx) for further information on the API's behaviour.
* See the [Overview Page](https://github.com/gary-archer/oauth.blog/tree/master/public/posts/java-spring-boot-api-overview.mdx) for further details on how to run the API.
* See the [OAuth Integration Page](https://github.com/gary-archer/oauth.blog/tree/master/public/posts/spring-boot-api-oauth-integration.mdx) for some implementation details.

## Programming Languages

* The API uses Java 25 and Spring Boot 4.

## Infrastructure

* Tomcat is the HTTP server that hosts the API endpoints.
* Apache APISIX exposes the API at an HTTPS URL during development.
* AWS Cognito is the API's default authorization server.
* The [jose4j](https://bitbucket.org/b_c/jose4j/wiki/Home) library manages in-memory JWT validation.
* The project includes API deployment resources for Docker and Kubernetes.
