package com.oplus.pantaconnect.sdk;

import com.google.protobuf.AbstractMessageLite;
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
public final class InternalDataBusPayload extends GeneratedMessageLite<InternalDataBusPayload, Builder> implements InternalDataBusPayloadOrBuilder {
    private static final InternalDataBusPayload DEFAULT_INSTANCE;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile Parser<InternalDataBusPayload> PARSER = null;
    public static final int PUBDEVICEID_FIELD_NUMBER = 3;
    public static final int TOPIC_FIELD_NUMBER = 1;
    private int bitField0_;
    private String message_ = "";
    private String pubDeviceId_ = "";
    private InternalTopic topic_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.InternalDataBusPayload$1, reason: invalid class name */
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
        InternalDataBusPayload internalDataBusPayload = new InternalDataBusPayload();
        DEFAULT_INSTANCE = internalDataBusPayload;
        GeneratedMessageLite.registerDefaultInstance(InternalDataBusPayload.class, internalDataBusPayload);
    }

    private InternalDataBusPayload() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPubDeviceId() {
        this.pubDeviceId_ = getDefaultInstance().getPubDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTopic() {
        this.topic_ = null;
        this.bitField0_ &= -2;
    }

    public static InternalDataBusPayload getDefaultInstance() {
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

    public static InternalDataBusPayload parseDelimitedFrom(InputStream inputStream) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalDataBusPayload parseFrom(ByteBuffer byteBuffer) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalDataBusPayload> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessage(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.message_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPubDeviceId(String str) {
        str.getClass();
        this.pubDeviceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPubDeviceIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.pubDeviceId_ = byteString.toStringUtf8();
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
                return new InternalDataBusPayload();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003Ȉ", new Object[]{"bitField0_", "topic_", "message_", "pubDeviceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalDataBusPayload> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (InternalDataBusPayload.class) {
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

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public String getMessage() {
        return this.message_;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public ByteString getMessageBytes() {
        return ByteString.copyFromUtf8(this.message_);
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public String getPubDeviceId() {
        return this.pubDeviceId_;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public ByteString getPubDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.pubDeviceId_);
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public InternalTopic getTopic() {
        InternalTopic internalTopic = this.topic_;
        return internalTopic == null ? InternalTopic.getDefaultInstance() : internalTopic;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
    public boolean hasTopic() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<InternalDataBusPayload, Builder> implements InternalDataBusPayloadOrBuilder {
        private Builder() {
            super(InternalDataBusPayload.DEFAULT_INSTANCE);
        }

        public Builder clearMessage() {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).clearMessage();
            return this;
        }

        public Builder clearPubDeviceId() {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).clearPubDeviceId();
            return this;
        }

        public Builder clearTopic() {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).clearTopic();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public String getMessage() {
            return ((InternalDataBusPayload) this.instance).getMessage();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public ByteString getMessageBytes() {
            return ((InternalDataBusPayload) this.instance).getMessageBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public String getPubDeviceId() {
            return ((InternalDataBusPayload) this.instance).getPubDeviceId();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public ByteString getPubDeviceIdBytes() {
            return ((InternalDataBusPayload) this.instance).getPubDeviceIdBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public InternalTopic getTopic() {
            return ((InternalDataBusPayload) this.instance).getTopic();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusPayloadOrBuilder
        public boolean hasTopic() {
            return ((InternalDataBusPayload) this.instance).hasTopic();
        }

        public Builder mergeTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).mergeTopic(internalTopic);
            return this;
        }

        public Builder setMessage(String str) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setMessage(str);
            return this;
        }

        public Builder setMessageBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setMessageBytes(byteString);
            return this;
        }

        public Builder setPubDeviceId(String str) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setPubDeviceId(str);
            return this;
        }

        public Builder setPubDeviceIdBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setPubDeviceIdBytes(byteString);
            return this;
        }

        public Builder setTopic(InternalTopic.Builder builder) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setTopic(builder.build());
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((InternalDataBusPayload) this.instance).setTopic(internalTopic);
            return this;
        }
    }

    public static Builder newBuilder(InternalDataBusPayload internalDataBusPayload) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(internalDataBusPayload);
    }

    public static InternalDataBusPayload parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalDataBusPayload parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalDataBusPayload parseFrom(ByteString byteString) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalDataBusPayload parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalDataBusPayload parseFrom(byte[] bArr) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalDataBusPayload parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalDataBusPayload parseFrom(InputStream inputStream) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalDataBusPayload parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalDataBusPayload parseFrom(CodedInputStream codedInputStream) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalDataBusPayload parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusPayload) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
