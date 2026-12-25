package com.oplus.pantaconnect.sdk;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.sdk.InternalTopic;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DataBusOption extends GeneratedMessageLite<DataBusOption, Builder> implements DataBusOptionOrBuilder {
    public static final int CLIENTID_FIELD_NUMBER = 2;
    private static final DataBusOption DEFAULT_INSTANCE;
    private static volatile Parser<DataBusOption> PARSER = null;
    public static final int PID_FIELD_NUMBER = 1;
    public static final int TOPIC_FIELD_NUMBER = 3;
    private int bitField0_;
    private int clientId_;
    private int pid_;
    private InternalTopic topic_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.DataBusOption$1, reason: invalid class name */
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
        DataBusOption dataBusOption = new DataBusOption();
        DEFAULT_INSTANCE = dataBusOption;
        GeneratedMessageLite.registerDefaultInstance(DataBusOption.class, dataBusOption);
    }

    private DataBusOption() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClientId() {
        this.clientId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPid() {
        this.pid_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTopic() {
        this.topic_ = null;
        this.bitField0_ &= -2;
    }

    public static DataBusOption getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTopic(InternalTopic internalTopic) {
        internalTopic.getClass();
        InternalTopic internalTopic2 = this.topic_;
        if (internalTopic2 == null || internalTopic2 == InternalTopic.getDefaultInstance()) {
            this.topic_ = internalTopic;
        } else {
            this.topic_ = InternalTopic.newBuilder(this.topic_).mergeFrom((InternalTopic.Builder) internalTopic).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static DataBusOption parseDelimitedFrom(InputStream inputStream) {
        return (DataBusOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DataBusOption parseFrom(ByteBuffer byteBuffer) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DataBusOption> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClientId(int i) {
        this.clientId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPid(int i) {
        this.pid_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopic(InternalTopic internalTopic) {
        internalTopic.getClass();
        this.topic_ = internalTopic;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new DataBusOption();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "pid_", "clientId_", "topic_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DataBusOption> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DataBusOption.class) {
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

    @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
    public int getClientId() {
        return this.clientId_;
    }

    @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
    public InternalTopic getTopic() {
        InternalTopic internalTopic = this.topic_;
        return internalTopic == null ? InternalTopic.getDefaultInstance() : internalTopic;
    }

    @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
    public boolean hasTopic() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<DataBusOption, Builder> implements DataBusOptionOrBuilder {
        private Builder() {
            super(DataBusOption.DEFAULT_INSTANCE);
        }

        public Builder clearClientId() {
            copyOnWrite();
            ((DataBusOption) this.instance).clearClientId();
            return this;
        }

        public Builder clearPid() {
            copyOnWrite();
            ((DataBusOption) this.instance).clearPid();
            return this;
        }

        public Builder clearTopic() {
            copyOnWrite();
            ((DataBusOption) this.instance).clearTopic();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
        public int getClientId() {
            return ((DataBusOption) this.instance).getClientId();
        }

        @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
        public int getPid() {
            return ((DataBusOption) this.instance).getPid();
        }

        @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
        public InternalTopic getTopic() {
            return ((DataBusOption) this.instance).getTopic();
        }

        @Override // com.oplus.pantaconnect.sdk.DataBusOptionOrBuilder
        public boolean hasTopic() {
            return ((DataBusOption) this.instance).hasTopic();
        }

        public Builder mergeTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((DataBusOption) this.instance).mergeTopic(internalTopic);
            return this;
        }

        public Builder setClientId(int i) {
            copyOnWrite();
            ((DataBusOption) this.instance).setClientId(i);
            return this;
        }

        public Builder setPid(int i) {
            copyOnWrite();
            ((DataBusOption) this.instance).setPid(i);
            return this;
        }

        public Builder setTopic(InternalTopic.Builder builder) {
            copyOnWrite();
            ((DataBusOption) this.instance).setTopic(builder.build());
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((DataBusOption) this.instance).setTopic(internalTopic);
            return this;
        }
    }

    public static Builder newBuilder(DataBusOption dataBusOption) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dataBusOption);
    }

    public static DataBusOption parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DataBusOption parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DataBusOption parseFrom(ByteString byteString) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DataBusOption parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DataBusOption parseFrom(byte[] bArr) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DataBusOption parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DataBusOption parseFrom(InputStream inputStream) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DataBusOption parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DataBusOption parseFrom(CodedInputStream codedInputStream) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DataBusOption parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DataBusOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
