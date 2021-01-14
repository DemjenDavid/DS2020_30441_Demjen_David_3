FROM maven:3.6.3-jdk-11 AS builder

COPY ./src/ /root/src
COPY ./pom.xml /root/
COPY ./checkstyle.xml /root/
WORKDIR /root
RUN mvn package
RUN java -Djarmode=layertools -jar /root/target/DS2020_30441_Demjen_David_1_Backend-1.0-SNAPSHOT.jar list
RUN java -Djarmode=layertools -jar /root/target/DS2020_30441_Demjen_David_1_Backend-1.0-SNAPSHOT.jar extract
RUN ls -l /root

FROM openjdk:11.0.6-jre

ENV TZ=UTC
ENV DB_IP=ec2-54-170-109-0.eu-west-1.compute.amazonaws.com
ENV DB_PORT=5432
ENV DB_USER=uqiqqxxqreltis
ENV DB_PASSWORD=ab343d0bd357490dd369064214102c9e43a7fd327688595e45fbf5077129bd4f
ENV DB_DBNAME=d3tb4k4tu0gf7o


COPY --from=builder /root/dependencies/ ./
COPY --from=builder /root/snapshot-dependencies/ ./

RUN sleep 10
COPY --from=builder /root/spring-boot-loader/ ./
COPY --from=builder /root/application/ ./
ENTRYPOINT ["java", "org.springframework.boot.loader.JarLauncher","-XX:+UseContainerSupport -XX:+UnlockExperimentalVMOptions -XX:+UseCGroupMemoryLimitForHeap -XX:MaxRAMFraction=1 -Xms512m -Xmx512m -XX:+UseG1GC -XX:+UseSerialGC -Xss512k -XX:MaxRAM=72m"]
