FROM openjdk:11-jdk

# Install required packages for GUI support
RUN apt-get update && apt-get install -y \
    libxext6 \
    libxrender1 \
    libxtst6 \
    libxi6 \
    default-mysql-client \
    wget \
    && rm -rf /var/lib/apt/lists/*

# Download MySQL Connector/J
RUN wget https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar -O /mysql-connector-java.jar

# Set working directory
WORKDIR /app

# Copy source code
COPY src /app/src

# Create db.properties with Docker MySQL connection  
RUN mkdir -p /app/bin && \
    echo "db.url=jdbc:mysql://mysql:3306/nexusshop?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC" > /app/bin/db.properties && \
    echo "db.user=nexusshop" >> /app/bin/db.properties && \
    echo "db.password=nexusshop123" >> /app/bin/db.properties && \
    echo "db.driver=com.mysql.cj.jdbc.Driver" >> /app/bin/db.properties

# Compile the application with custom exceptions
RUN javac -d /app/bin -cp .:/mysql-connector-java.jar \
    /app/src/main/java/com/nexusshop/domain/Producto.java \
    /app/src/main/java/com/nexusshop/exceptions/DatoInvalidoException.java \
    /app/src/main/java/com/nexusshop/exceptions/DuplicadoException.java \
    /app/src/main/java/com/nexusshop/exceptions/PersistenciaException.java \
    /app/src/main/java/com/nexusshop/repository/Repositorio.java \
    /app/src/main/java/com/nexusshop/repository/ProductoDAO.java \
    /app/src/main/java/com/nexusshop/repository/ProductoDAOImpl.java \
    /app/src/main/java/com/nexusshop/service/InventarioService.java \
    /app/src/main/java/com/nexusshop/service/InventarioServiceImpl.java \
    /app/src/main/java/com/nexusshop/util/ConnectionFactory.java \
    /app/src/main/java/com/nexusshop/ui/MainAppJDBC.java

# Set display for GUI
ENV DISPLAY=:0

# Wait for MySQL and run the application
CMD ["bash", "-c", "echo 'Waiting for MySQL to be ready...' && \
     until mysql -h mysql -u nexusshop -pnexusshop123 -e 'SELECT 1' >/dev/null 2>&1; do sleep 1; done && \
     echo 'MySQL is ready!' && \
     echo 'Waiting additional 3 seconds for MySQL to fully initialize...' && \
     sleep 3 && \
     echo 'Starting Nexus-Shop US4 with Layered Architecture and Custom Exceptions...' && \
     echo 'Database connection: mysql:3306/nexusshop' && \
     java -cp /app/bin:/mysql-connector-java.jar com.nexusshop.ui.MainAppJDBC || (echo 'Application exited with error'; tail -f /dev/null)"]
