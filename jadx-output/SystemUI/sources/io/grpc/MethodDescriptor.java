package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import io.grpc.protobuf.lite.ProtoInputStream;
import io.grpc.protobuf.lite.ProtoLiteUtils;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MethodDescriptor {
    public String fullMethodName;
    public boolean idempotent;
    public Marshaller requestMarshaller;
    public Marshaller responseMarshaller;
    public boolean safe;
    public boolean sampledToLocalTracing;
    public Object schemaDescriptor;
    public String serviceName;
    public MethodType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public String fullMethodName;
        public boolean idempotent;
        public Marshaller requestMarshaller;
        public Marshaller responseMarshaller;
        public boolean safe;
        public boolean sampledToLocalTracing;
        public Object schemaDescriptor;
        public MethodType type;

        public final MethodDescriptor build() {
            MethodType methodType = this.type;
            String str = this.fullMethodName;
            Marshaller marshaller = this.requestMarshaller;
            Marshaller marshaller2 = this.responseMarshaller;
            Object obj = this.schemaDescriptor;
            boolean z = this.idempotent;
            boolean z2 = this.safe;
            boolean z3 = this.sampledToLocalTracing;
            MethodDescriptor methodDescriptor = new MethodDescriptor();
            new AtomicReferenceArray(2);
            methodType.getClass();
            methodDescriptor.type = methodType;
            str.getClass();
            methodDescriptor.fullMethodName = str;
            int iLastIndexOf = str.lastIndexOf(47);
            methodDescriptor.serviceName = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
            marshaller.getClass();
            methodDescriptor.requestMarshaller = marshaller;
            marshaller2.getClass();
            methodDescriptor.responseMarshaller = marshaller2;
            methodDescriptor.schemaDescriptor = obj;
            methodDescriptor.idempotent = z;
            methodDescriptor.safe = z2;
            methodDescriptor.sampledToLocalTracing = z3;
            VarHandle.storeStoreFence();
            return methodDescriptor;
        }

        public Builder setFullMethodName(String str) {
            this.fullMethodName = str;
            return this;
        }

        public Builder setIdempotent(boolean z) {
            this.idempotent = z;
            if (!z) {
                this.safe = false;
            }
            return this;
        }

        public Builder setRequestMarshaller(Marshaller marshaller) {
            this.requestMarshaller = marshaller;
            return this;
        }

        public Builder setResponseMarshaller(Marshaller marshaller) {
            this.responseMarshaller = marshaller;
            return this;
        }

        public Builder setSafe(boolean z) {
            this.safe = z;
            if (z) {
                this.idempotent = true;
            }
            return this;
        }

        public Builder setSampledToLocalTracing(boolean z) {
            this.sampledToLocalTracing = z;
            return this;
        }

        public Builder setSchemaDescriptor(Object obj) {
            this.schemaDescriptor = obj;
            return this;
        }

        public Builder setType(MethodType methodType) {
            this.type = methodType;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Marshaller {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MethodType {
        public static final /* synthetic */ MethodType[] $VALUES;
        public static final MethodType CLIENT_STREAMING;
        public static final MethodType SERVER_STREAMING;
        public static final MethodType UNARY;

        static {
            MethodType methodType = new MethodType("UNARY", 0);
            UNARY = methodType;
            MethodType methodType2 = new MethodType("CLIENT_STREAMING", 1);
            CLIENT_STREAMING = methodType2;
            MethodType methodType3 = new MethodType("SERVER_STREAMING", 2);
            SERVER_STREAMING = methodType3;
            $VALUES = new MethodType[]{methodType, methodType2, methodType3, new MethodType("BIDI_STREAMING", 3), new MethodType("UNKNOWN", 4)};
        }

        public static MethodType valueOf(String str) {
            return (MethodType) Enum.valueOf(MethodType.class, str);
        }

        public static MethodType[] values() {
            return (MethodType[]) $VALUES.clone();
        }

        public final boolean serverSendsOneMessage() {
            return this == UNARY || this == CLIENT_STREAMING;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PrototypeMarshaller extends ReflectableMarshaller {
        @Override // io.grpc.MethodDescriptor.ReflectableMarshaller
        /* synthetic */ Class getMessageClass();

        Object getMessagePrototype();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ReflectableMarshaller extends Marshaller {
        Class<Object> getMessageClass();
    }

    public static String generateFullMethodName(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        str.getClass();
        sb.append(str);
        sb.append("/");
        str2.getClass();
        sb.append(str2);
        return sb.toString();
    }

    public static Builder newBuilder() {
        return new Builder().setRequestMarshaller(null).setResponseMarshaller(null);
    }

    public String getBareMethodName() {
        String str = this.fullMethodName;
        str.getClass();
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    public String getFullMethodName() {
        return this.fullMethodName;
    }

    public Marshaller getRequestMarshaller() {
        return this.requestMarshaller;
    }

    public Marshaller getResponseMarshaller() {
        return this.responseMarshaller;
    }

    public Object getSchemaDescriptor() {
        return this.schemaDescriptor;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public MethodType getType() {
        return this.type;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.protobuf.MessageLite parseRequest(java.io.InputStream r8) throws java.io.IOException {
        /*
            r7 = this;
            io.grpc.MethodDescriptor$Marshaller r7 = r7.requestMarshaller
            io.grpc.protobuf.lite.ProtoLiteUtils$MessageMarshaller r7 = (io.grpc.protobuf.lite.ProtoLiteUtils.MessageMarshaller) r7
            r7.getClass()
            boolean r0 = r8 instanceof io.grpc.protobuf.lite.ProtoInputStream
            if (r0 == 0) goto L26
            r0 = r8
            io.grpc.protobuf.lite.ProtoInputStream r0 = (io.grpc.protobuf.lite.ProtoInputStream) r0
            com.google.protobuf.Parser r0 = r0.parser
            com.google.protobuf.Parser r1 = r7.parser
            if (r0 != r1) goto L26
            r0 = r8
            io.grpc.protobuf.lite.ProtoInputStream r0 = (io.grpc.protobuf.lite.ProtoInputStream) r0     // Catch: java.lang.IllegalStateException -> L26
            com.google.protobuf.MessageLite r0 = r0.message     // Catch: java.lang.IllegalStateException -> L26
            if (r0 == 0) goto L1e
            com.google.protobuf.MessageLite r0 = (com.google.protobuf.MessageLite) r0
            return r0
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.IllegalStateException -> L26
            java.lang.String r1 = "message not available"
            r0.<init>(r1)     // Catch: java.lang.IllegalStateException -> L26
            throw r0     // Catch: java.lang.IllegalStateException -> L26
        L26:
            r0 = 0
            boolean r1 = r8 instanceof io.grpc.protobuf.lite.ProtoInputStream     // Catch: java.io.IOException -> L4c
            r2 = 0
            if (r1 == 0) goto L96
            int r1 = r8.available()     // Catch: java.io.IOException -> L4c
            if (r1 <= 0) goto L91
            r3 = 4194304(0x400000, float:5.877472E-39)
            if (r1 > r3) goto L91
            java.lang.ThreadLocal r3 = io.grpc.protobuf.lite.ProtoLiteUtils.MessageMarshaller.bufs     // Catch: java.io.IOException -> L4c
            java.lang.Object r4 = r3.get()     // Catch: java.io.IOException -> L4c
            java.lang.ref.Reference r4 = (java.lang.ref.Reference) r4     // Catch: java.io.IOException -> L4c
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r4.get()     // Catch: java.io.IOException -> L4c
            byte[] r4 = (byte[]) r4     // Catch: java.io.IOException -> L4c
            if (r4 == 0) goto L4f
            int r5 = r4.length     // Catch: java.io.IOException -> L4c
            if (r5 >= r1) goto L59
            goto L4f
        L4c:
            r7 = move-exception
            goto Lcb
        L4f:
            byte[] r4 = new byte[r1]     // Catch: java.io.IOException -> L4c
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference     // Catch: java.io.IOException -> L4c
            r5.<init>(r4)     // Catch: java.io.IOException -> L4c
            r3.set(r5)     // Catch: java.io.IOException -> L4c
        L59:
            r3 = r1
        L5a:
            if (r3 <= 0) goto L68
            int r5 = r1 - r3
            int r5 = r8.read(r4, r5, r3)     // Catch: java.io.IOException -> L4c
            r6 = -1
            if (r5 != r6) goto L66
            goto L68
        L66:
            int r3 = r3 - r5
            goto L5a
        L68:
            if (r3 != 0) goto L6f
            com.google.protobuf.CodedInputStream r0 = com.google.protobuf.CodedInputStream.newInstance(r4, r2, r1)     // Catch: java.io.IOException -> L4c
            goto L96
        L6f:
            int r7 = r1 - r3
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.io.IOException -> L4c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L4c
            r2.<init>()     // Catch: java.io.IOException -> L4c
            java.lang.String r3 = "size inaccurate: "
            r2.append(r3)     // Catch: java.io.IOException -> L4c
            r2.append(r1)     // Catch: java.io.IOException -> L4c
            java.lang.String r1 = " != "
            r2.append(r1)     // Catch: java.io.IOException -> L4c
            r2.append(r7)     // Catch: java.io.IOException -> L4c
            java.lang.String r7 = r2.toString()     // Catch: java.io.IOException -> L4c
            r8.<init>(r7)     // Catch: java.io.IOException -> L4c
            throw r8     // Catch: java.io.IOException -> L4c
        L91:
            if (r1 != 0) goto L96
            com.google.protobuf.MessageLite r7 = r7.defaultInstance     // Catch: java.io.IOException -> L4c
            goto Laf
        L96:
            if (r0 != 0) goto L9c
            com.google.protobuf.CodedInputStream r0 = com.google.protobuf.CodedInputStream.newInstance(r8)
        L9c:
            r8 = 2147483647(0x7fffffff, float:NaN)
            r0.setSizeLimit(r8)
            com.google.protobuf.Parser r7 = r7.parser     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
            com.google.protobuf.ExtensionRegistryLite r8 = io.grpc.protobuf.lite.ProtoLiteUtils.globalRegistry     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
            java.lang.Object r7 = r7.parseFrom(r0, r8)     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
            com.google.protobuf.MessageLite r7 = (com.google.protobuf.MessageLite) r7     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
            r0.checkLastTagWas(r2)     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb2
        Laf:
            com.google.protobuf.MessageLite r7 = (com.google.protobuf.MessageLite) r7
            return r7
        Lb2:
            r8 = move-exception
            r8.setUnfinishedMessage(r7)     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
            throw r8     // Catch: com.google.protobuf.InvalidProtocolBufferException -> Lb7
        Lb7:
            r7 = move-exception
            io.grpc.Status r8 = io.grpc.Status.INTERNAL
            java.lang.String r0 = "Invalid protobuf byte sequence"
            io.grpc.Status r8 = r8.withDescription(r0)
            io.grpc.Status r7 = r8.withCause(r7)
            io.grpc.StatusRuntimeException r8 = new io.grpc.StatusRuntimeException
            r0 = 1
            r8.<init>(r7, r0)
            throw r8
        Lcb:
            io.grpc.Status$$ExternalSyntheticBUOutline0.m(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.MethodDescriptor.parseRequest(java.io.InputStream):com.google.protobuf.MessageLite");
    }

    public final ProtoInputStream streamResponse(Object obj) {
        ProtoLiteUtils.MessageMarshaller messageMarshaller = (ProtoLiteUtils.MessageMarshaller) this.responseMarshaller;
        messageMarshaller.getClass();
        Parser parser = messageMarshaller.parser;
        ProtoInputStream protoInputStream = new ProtoInputStream();
        protoInputStream.message = (MessageLite) obj;
        protoInputStream.parser = parser;
        VarHandle.storeStoreFence();
        return protoInputStream;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.fullMethodName, "fullMethodName");
        stringHelper.add(this.type, "type");
        stringHelper.add("idempotent", this.idempotent);
        stringHelper.add("safe", this.safe);
        stringHelper.add("sampledToLocalTracing", this.sampledToLocalTracing);
        stringHelper.add(this.requestMarshaller, "requestMarshaller");
        stringHelper.add(this.responseMarshaller, "responseMarshaller");
        stringHelper.add(this.schemaDescriptor, "schemaDescriptor");
        stringHelper.omitNullValues = true;
        return stringHelper.toString();
    }
}
