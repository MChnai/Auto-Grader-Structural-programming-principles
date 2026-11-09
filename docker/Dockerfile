ARG BASE_IMAGE
FROM ${BASE_IMAGE}
USER root
RUN apt-get update && apt-get install -y --no-install-recommends clang-16 libclang-16-dev llvm-16-dev cmake ninja-build && rm -rf /var/lib/apt/lists/*
COPY tools/clang-analyzer /opt/autograder-clang
RUN cmake -S /opt/autograder-clang -B /opt/autograder-build -G Ninja -DLLVM_DIR=/usr/lib/llvm-16/lib/cmake/llvm -DClang_DIR=/usr/lib/llvm-16/lib/cmake/clang -DCMAKE_BUILD_TYPE=Release && cmake --build /opt/autograder-build -j2 && cmake --install /opt/autograder-build && rm -rf /opt/autograder-build /opt/autograder-clang
RUN mkdir -p /build /src && chown 10001:10001 /build && dpkg-query -W > /usr/local/share/autograder-packages.txt
USER 10001:10001
WORKDIR /tmp
