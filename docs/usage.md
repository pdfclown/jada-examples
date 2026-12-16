Jada Examples > [Documentation](README.md) >

# Usage

This document describes how to use Jada Examples.

All the examples are based on the Maven build system.

To generate the Javadoc output:

- for all the examples, enter the following CLI command:

  ```shell
  ./mvnw
  ```

- for a specific example, enter the following CLI command (replace `MODULE_NAME` with the module to generate (for example, `jada-examples-biblio`)):

  ```shell
  ./mvnw -pl MODULE_NAME
  ```

The Javadoc output is generated under `target/reports/apidocs` of the respective module.

> [!IMPORTANT]
> Because of [CORS](https://developer.mozilla.org/en-US/docs/Web/HTTP/Guides/CORS) policies, modern web browsers don't allow running Javascript in local HTML files; as a consequence, *the generated Javadoc cannot be accessed directly from the filesystem: you need to locally host it via **web server***. A popular choice is Python HTTP server (replace `PORT` with the port to use (for example, `8000`), and `JAVADOC_OUTPUT_PATH` with the path to `target/reports/apidocs`):
> ```shell
> python3 -m http.server PORT -d JAVADOC_OUTPUT_PATH
> ```
> Once the web server is running, use your browser to navigate to `http://localhost:PORT/`.