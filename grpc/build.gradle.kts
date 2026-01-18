plugins {
    java
}

dependencies {
    add("implementation", libs.logback.classic)
    add("compileOnly", libs.lombok)
    add("annotationProcessor", libs.lombok)
    add("implementation", libs.grpc.netty.shaded)
    add("implementation", libs.grpc.protobuf)
    add("implementation", libs.protobuf.java)
    add("implementation", libs.grpc.stub)
}