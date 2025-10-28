FROM openjdk:17-slim
COPY validation.java /app/validation.java
WORKDIR /app
RUN javac validation.java
CMD ["java" , "validation"]