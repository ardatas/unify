FROM ubuntu:latest
LABEL authors="ardatas"

ENTRYPOINT ["top", "-b"]