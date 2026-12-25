package io.grpc.protobuf.lite;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import io.grpc.MethodDescriptor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ProtoLiteUtils {
    public static volatile ExtensionRegistryLite globalRegistry = ExtensionRegistryLite.getEmptyRegistry();

    public static MessageMarshaller marshaller(GeneratedMessageLite generatedMessageLite) {
        MessageMarshaller messageMarshaller = new MessageMarshaller();
        generatedMessageLite.getClass();
        messageMarshaller.defaultInstance = generatedMessageLite;
        messageMarshaller.parser = generatedMessageLite.getParserForType();
        VarHandle.storeStoreFence();
        return messageMarshaller;
    }

    public static void setExtensionRegistry(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.getClass();
        globalRegistry = extensionRegistryLite;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MessageMarshaller implements MethodDescriptor.PrototypeMarshaller {
        public static final ThreadLocal bufs = new ThreadLocal();
        public MessageLite defaultInstance;
        public Parser parser;

        @Override // io.grpc.MethodDescriptor.PrototypeMarshaller, io.grpc.MethodDescriptor.ReflectableMarshaller
        public Class<MessageLite> getMessageClass() {
            return this.defaultInstance.getClass();
        }

        @Override // io.grpc.MethodDescriptor.PrototypeMarshaller
        public MessageLite getMessagePrototype() {
            return this.defaultInstance;
        }
    }
}
