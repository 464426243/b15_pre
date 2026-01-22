FROM eclipse-temurin:21-jdk

# Install required packages for GUI applications
RUN apt-get update && \
    apt-get install -y \
    libxrender1 \
    libxtst6 \
    libxi6 \
    libxext6 \
    libx11-6 \
    libxau6 \
    libxdmcp6 \
    libxcb1 \
    x11-apps \
    && rm -rf /var/lib/apt/lists/*

# Create working directory
WORKDIR /app

# Copy source files
COPY . .

# Set display for GUI apps (will be overridden at runtime)
ENV DISPLAY=:0

# Default to bash shell
CMD ["/bin/bash"]