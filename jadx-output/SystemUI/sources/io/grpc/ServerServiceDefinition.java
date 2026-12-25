package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.stub.ServerCalls;
import java.util.Collection;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServerServiceDefinition {
    public Map methods;
    public ServiceDescriptor serviceDescriptor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Map methods;
        public String serviceName;

        public final void addMethod(MethodDescriptor methodDescriptor, ServerCalls.UnaryServerCallHandler unaryServerCallHandler) {
            methodDescriptor.getClass();
            ServerMethodDefinition serverMethodDefinition = new ServerMethodDefinition(methodDescriptor, unaryServerCallHandler);
            MethodDescriptor methodDescriptor2 = serverMethodDefinition.getMethodDescriptor();
            String str = this.serviceName;
            Preconditions.checkArgument(str.equals(methodDescriptor2.getServiceName()), "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, methodDescriptor2.getFullMethodName());
            String fullMethodName = methodDescriptor2.getFullMethodName();
            Preconditions.checkState(fullMethodName, !this.methods.containsKey(fullMethodName), "Method by same name already registered: %s");
            this.methods.put(fullMethodName, serverMethodDefinition);
        }
    }

    public Collection<ServerMethodDefinition> getMethods() {
        return this.methods.values();
    }

    public ServiceDescriptor getServiceDescriptor() {
        return this.serviceDescriptor;
    }
}
