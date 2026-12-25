package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InternalPayloadBuffer extends GeneratedMessageLite<InternalPayloadBuffer, Builder> implements InternalPayloadBufferOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 3;
    private static final InternalPayloadBuffer DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 4;
    private static volatile Parser<InternalPayloadBuffer> PARSER = null;
    public static final int STATUS_FIELD_NUMBER = 7;
    public static final int TOTALLENGTH_FIELD_NUMBER = 5;
    public static final int TRANSFERREDLENGTH_FIELD_NUMBER = 6;
    public static final int TYPE_FIELD_NUMBER = 2;
    private int bitField0_;
    private InternalAgentClient client_;
    private ByteString data_ = ByteString.EMPTY;
    private int id_;
    private int status_;
    private long totalLength_;
    private long transferredLength_;
    private int type_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.InternalPayloadBuffer$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static {
        InternalPayloadBuffer internalPayloadBuffer = new InternalPayloadBuffer();
        DEFAULT_INSTANCE = internalPayloadBuffer;
        GeneratedMessageLite.registerDefaultInstance(InternalPayloadBuffer.class, internalPayloadBuffer);
    }

    private InternalPayloadBuffer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.data_ = getDefaultInstance().getData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalLength() {
        this.totalLength_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransferredLength() {
        this.transferredLength_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static InternalPayloadBuffer getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeClient(InternalAgentClient internalAgentClient) {
        internalAgentClient.getClass();
        InternalAgentClient internalAgentClient2 = this.client_;
        if (internalAgentClient2 == null || internalAgentClient2 == InternalAgentClient.getDefaultInstance()) {
            this.client_ = internalAgentClient;
        } else {
            this.client_ = InternalAgentClient.newBuilder(this.client_).mergeFrom((InternalAgentClient.Builder) internalAgentClient).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalPayloadBuffer parseDelimitedFrom(InputStream inputStream) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalPayloadBuffer parseFrom(ByteBuffer byteBuffer) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalPayloadBuffer> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClient(InternalAgentClient internalAgentClient) {
        internalAgentClient.getClass();
        this.client_ = internalAgentClient;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData(ByteString byteString) {
        byteString.getClass();
        this.data_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(int i) {
        this.id_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(TransferStatus transferStatus) {
        this.status_ = transferStatus.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatusValue(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalLength(long j) {
        this.totalLength_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransferredLength(long j) {
        this.transferredLength_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(InternalPayloadType internalPayloadType) {
        this.type_ = internalPayloadType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new InternalPayloadBuffer();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\n\u0004\u0004\u0005\u0002\u0006\u0002\u0007\f", new Object[]{"bitField0_", "client_", "type_", "data_", "id_", "totalLength_", "transferredLength_", "status_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalPayloadBuffer> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (InternalPayloadBuffer.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public ByteString getData() {
        return this.data_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public int getId() {
        return this.id_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public TransferStatus getStatus() {
        TransferStatus transferStatusForNumber = TransferStatus.forNumber(this.status_);
        return transferStatusForNumber == null ? TransferStatus.UNRECOGNIZED : transferStatusForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public int getStatusValue() {
        return this.status_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public long getTotalLength() {
        return this.totalLength_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public long getTransferredLength() {
        return this.transferredLength_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public InternalPayloadType getType() {
        InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
        return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<InternalPayloadBuffer, Builder> implements InternalPayloadBufferOrBuilder {
        private Builder() {
            super(InternalPayloadBuffer.DEFAULT_INSTANCE);
        }

        public Builder clearClient() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearClient();
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearData();
            return this;
        }

        public Builder clearId() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearId();
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearStatus();
            return this;
        }

        public Builder clearTotalLength() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearTotalLength();
            return this;
        }

        public Builder clearTransferredLength() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearTransferredLength();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).clearType();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public InternalAgentClient getClient() {
            return ((InternalPayloadBuffer) this.instance).getClient();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public ByteString getData() {
            return ((InternalPayloadBuffer) this.instance).getData();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public int getId() {
            return ((InternalPayloadBuffer) this.instance).getId();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public TransferStatus getStatus() {
            return ((InternalPayloadBuffer) this.instance).getStatus();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public int getStatusValue() {
            return ((InternalPayloadBuffer) this.instance).getStatusValue();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public long getTotalLength() {
            return ((InternalPayloadBuffer) this.instance).getTotalLength();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public long getTransferredLength() {
            return ((InternalPayloadBuffer) this.instance).getTransferredLength();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public InternalPayloadType getType() {
            return ((InternalPayloadBuffer) this.instance).getType();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public int getTypeValue() {
            return ((InternalPayloadBuffer) this.instance).getTypeValue();
        }

        @Override // com.oplus.pantaconnect.agents.InternalPayloadBufferOrBuilder
        public boolean hasClient() {
            return ((InternalPayloadBuffer) this.instance).hasClient();
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).mergeClient(internalAgentClient);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setData(ByteString byteString) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setData(byteString);
            return this;
        }

        public Builder setId(int i) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setId(i);
            return this;
        }

        public Builder setStatus(TransferStatus transferStatus) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setStatus(transferStatus);
            return this;
        }

        public Builder setStatusValue(int i) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setStatusValue(i);
            return this;
        }

        public Builder setTotalLength(long j) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setTotalLength(j);
            return this;
        }

        public Builder setTransferredLength(long j) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setTransferredLength(j);
            return this;
        }

        public Builder setType(InternalPayloadType internalPayloadType) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setType(internalPayloadType);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setTypeValue(i);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((InternalPayloadBuffer) this.instance).setClient(internalAgentClient);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum TransferStatus implements Internal.EnumLite {
        SUCCESS(0),
        FAILURE(1),
        CANCELED(2),
        IN_PROGRESS(3),
        UNRECOGNIZED(-1);

        public static final int CANCELED_VALUE = 2;
        public static final int FAILURE_VALUE = 1;
        public static final int IN_PROGRESS_VALUE = 3;
        public static final int SUCCESS_VALUE = 0;
        private static final Internal.EnumLiteMap<TransferStatus> internalValueMap = new Internal.EnumLiteMap<TransferStatus>() { // from class: com.oplus.pantaconnect.agents.InternalPayloadBuffer.TransferStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TransferStatus findValueByNumber(int i) {
                return TransferStatus.forNumber(i);
            }
        };
        private final int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class TransferStatusVerifier implements Internal.EnumVerifier {
            public static final Internal.EnumVerifier INSTANCE = new TransferStatusVerifier();

            private TransferStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return TransferStatus.forNumber(i) != null;
            }
        }

        TransferStatus(int i) {
            this.value = i;
        }

        public static TransferStatus forNumber(int i) {
            if (i == 0) {
                return SUCCESS;
            }
            if (i == 1) {
                return FAILURE;
            }
            if (i == 2) {
                return CANCELED;
            }
            if (i != 3) {
                return null;
            }
            return IN_PROGRESS;
        }

        public static Internal.EnumLiteMap<TransferStatus> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return TransferStatusVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            Path$$ExternalSyntheticBUOutline0.m("Can't get the number of an unknown enum value.");
            return 0;
        }

        @Deprecated
        public static TransferStatus valueOf(int i) {
            return forNumber(i);
        }
    }

    public static Builder newBuilder(InternalPayloadBuffer internalPayloadBuffer) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(internalPayloadBuffer);
    }

    public static InternalPayloadBuffer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalPayloadBuffer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalPayloadBuffer parseFrom(ByteString byteString) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalPayloadBuffer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalPayloadBuffer parseFrom(byte[] bArr) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalPayloadBuffer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalPayloadBuffer parseFrom(InputStream inputStream) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalPayloadBuffer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalPayloadBuffer parseFrom(CodedInputStream codedInputStream) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalPayloadBuffer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalPayloadBuffer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
