# List Extensions

## About

Java command-line tool that lists the file extensions found under a directory.

## Context

This repository has one Eclipse plugin project. The tool is a Java program with a `main` method in [`App.java`](src/list_extensions/App.java). The plugin manifest gets the libraries from an Eclipse target platform: Guava, log4j 1 and gnu.getopt.

## The tool

The tool starts in the current folder and goes through all of its subfolders. It finds the extension of each file, and then writes the list of extensions. The list is in alphabetical order and has each extension one time. The tool does not include these files:

- Files with a name that starts with a dot, for example `.gitignore`.
- Files with a name that has no dot.

For a name with more than one dot, for example `backup.tar.gz`, the tool uses only the last part (`gz`).

The option `-?` shows the usage.

### Build and run the tool

These steps use the latest releases of the libraries on [Maven Central](https://repo1.maven.org/maven2/). Step 3 finds the latest releases.

Before you start:

- Install JDK 8 or later, for example [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/).
- Clone this repository.

Do all the steps in the same terminal window.

1. Go to the root folder of your clone.

2. Keep the path of the clone in a variable:

   ```sh
   APP="$PWD"
   ```

3. Find the latest releases of the libraries:

   ```sh
   MAVEN=https://repo1.maven.org/maven2
   GUAVA_VERSION=$(curl -s "$MAVEN/com/google/guava/guava/maven-metadata.xml" | grep -oE '<release>[^<]+' | cut -d'>' -f2)
   LOG4J_VERSION=$(curl -s "$MAVEN/log4j/log4j/maven-metadata.xml" | grep -oE '<release>[^<]+' | cut -d'>' -f2)
   GETOPT_VERSION=$(curl -s "$MAVEN/gnu/getopt/java-getopt/maven-metadata.xml" | grep -oE '<release>[^<]+' | cut -d'>' -f2)
   echo "Guava $GUAVA_VERSION, log4j $LOG4J_VERSION, java-getopt $GETOPT_VERSION"
   ```

   The tool needs Guava 23.5 or later.

4. Download the libraries to the `lib` folder:

   ```sh
   mkdir -p lib
   curl -L -o lib/guava.jar "$MAVEN/com/google/guava/guava/$GUAVA_VERSION/guava-$GUAVA_VERSION.jar"
   curl -L -o lib/log4j.jar "$MAVEN/log4j/log4j/$LOG4J_VERSION/log4j-$LOG4J_VERSION.jar"
   curl -L -o lib/java-getopt.jar "$MAVEN/gnu/getopt/java-getopt/$GETOPT_VERSION/java-getopt-$GETOPT_VERSION.jar"
   ```

5. Compile the tool, and copy the log4j settings to the `build` folder:

   ```sh
   mkdir -p build
   javac -cp "lib/*" -d build src/list_extensions/App.java
   cp src/log4j.properties build/
   ```

6. Go to the folder that you want to examine, and start the tool. Change `~/Documents` to the path of your folder:

   ```sh
   cd ~/Documents
   java -cp "$APP/build:$APP/lib/*" list_extensions.App
   ```

These steps were tested with JDK 17, Guava 33.8.0, log4j 1.2.17 and java-getopt 1.0.13.

Known limitations:

- The tool always starts in the current folder. You cannot give a different folder.
- The tool accepts the options `-h`, `-m`, `-n`, `-r`, `-s`, `-S` and `-u`, but they have no effect.
- The log4j settings write a log file, `list_extensions.log`, in your home folder.
- log4j 1 is at its end of life and gets no more updates.
- `plugin.xml` names the class `list_extensions.Application`, but this class does not exist. Thus, you cannot start the tool as an Eclipse application.
