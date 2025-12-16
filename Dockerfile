FROM ubuntu:22.04

# Prevent interactive prompts
ENV DEBIAN_FRONTEND=noninteractive

# Install all required languages and tools
RUN apt-get update && apt-get install -y \
    # Java
    openjdk-17-jdk \
    maven \
    # Python
    python3 \
    python3-pip \
    # Node.js
    nodejs \
    npm \
    # Kotlin (comes with Java)
    # C++
    build-essential \
    cmake \
    # Swift
    wget \
    binutils \
    git \
    gnupg2 \
    libc6-dev \
    libcurl4-openssl-dev \
    libedit2 \
    libgcc-9-dev \
    libpython3.8 \
    libsqlite3-0 \
    libstdc++-9-dev \
    libxml2-dev \
    libz3-dev \
    pkg-config \
    tzdata \
    zlib1g-dev \
    # Go
    golang-go \
    # RapidJSON for C++
    rapidjson-dev \
    # Utilities
    curl \
    unzip \
    && rm -rf /var/lib/apt/lists/*

# Install Swift
RUN wget https://download.swift.org/swift-5.9-release/ubuntu2204/swift-5.9-RELEASE/swift-5.9-RELEASE-ubuntu22.04.tar.gz && \
    tar xzf swift-5.9-RELEASE-ubuntu22.04.tar.gz && \
    mv swift-5.9-RELEASE-ubuntu22.04 /usr/share/swift && \
    rm swift-5.9-RELEASE-ubuntu22.04.tar.gz

ENV PATH="/usr/share/swift/usr/bin:${PATH}"

# Set working directory
WORKDIR /app

# Copy the entire project
COPY . /app

# Install Python dependencies
RUN pip3 install --no-cache-dir -r services/python-ml/requirements.txt

# Install Node.js dependencies
WORKDIR /app/services/nodejs-stream
RUN npm install

# Build Java service
WORKDIR /app/services/java-aggregator
RUN mvn clean package -DskipTests

# Build Kotlin service
WORKDIR /app/services/kotlin-rules
RUN ./gradlew build -x test || echo "Kotlin build attempted"

# Build C++ service
WORKDIR /app/services/cpp-parser
RUN mkdir -p build && cd build && cmake .. && make

# Build Swift service
WORKDIR /app/services/swift-notifications
RUN swift build || echo "Swift build attempted"

# Build Go service
WORKDIR /app/services/go-gateway
RUN go build -o gateway || echo "Go build attempted"

# Return to root
WORKDIR /app

# Run tests for all services
CMD ./run_all_tests.sh