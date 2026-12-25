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
public final class InternalDataBusEvent extends GeneratedMessageLite<InternalDataBusEvent, Builder> implements InternalDataBusEventOrBuilder {
    private static final InternalDataBusEvent DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    public static final int PARAM_FIELD_NUMBER = 3;
    private static volatile Parser<InternalDataBusEvent> PARSER = null;
    public static final int TOPIC_FIELD_NUMBER = 1;
    private int bitField0_;
    private String event_ = "";
    private String param_ = "";
    private InternalTopic topic_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.InternalDataBusEvent$1, reason: invalid class name */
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
        InternalDataBusEvent internalDataBusEvent = new InternalDataBusEvent();
        DEFAULT_INSTANCE = internalDataBusEvent;
        GeneratedMessageLite.registerDefaultInstance(InternalDataBusEvent.class, internalDataBusEvent);
    }

    private InternalDataBusEvent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvent() {
        this.event_ = getDefaultInstance().getEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParam() {
        this.param_ = getDefaultInstance().getParam();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTopic() {
        this.topic_ = null;
        this.bitField0_ &= -2;
    }

    public static InternalDataBusEvent getDefaultInstance() {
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

    public static InternalDataBusEvent parseDelimitedFrom(InputStream inputStream) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalDataBusEvent parseFrom(ByteBuffer byteBuffer) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalDataBusEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvent(String str) {
        str.getClass();
        this.event_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEventBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.event_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParam(String str) {
        str.getClass();
        this.param_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParamBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.param_ = byteString.toStringUtf8();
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
                return new InternalDataBusEvent();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003Ȉ", new Object[]{"bitField0_", "topic_", "event_", "param_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalDataBusEvent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (InternalDataBusEvent.class) {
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

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public String getEvent() {
        return this.event_;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public ByteString getEventBytes() {
        return ByteString.copyFromUtf8(this.event_);
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public String getParam() {
        return this.param_;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public ByteString getParamBytes() {
        return ByteString.copyFromUtf8(this.param_);
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public InternalTopic getTopic() {
        InternalTopic internalTopic = this.topic_;
        return internalTopic == null ? InternalTopic.getDefaultInstance() : internalTopic;
    }

    @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
    public boolean hasTopic() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<InternalDataBusEvent, Builder> implements InternalDataBusEventOrBuilder {
        private Builder() {
            super(InternalDataBusEvent.DEFAULT_INSTANCE);
        }

        public Builder clearEvent() {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).clearEvent();
            return this;
        }

        public Builder clearParam() {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).clearParam();
            return this;
        }

        public Builder clearTopic() {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).clearTopic();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public String getEvent() {
            return ((InternalDataBusEvent) this.instance).getEvent();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public ByteString getEventBytes() {
            return ((InternalDataBusEvent) this.instance).getEventBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public String getParam() {
            return ((InternalDataBusEvent) this.instance).getParam();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public ByteString getParamBytes() {
            return ((InternalDataBusEvent) this.instance).getParamBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public InternalTopic getTopic() {
            return ((InternalDataBusEvent) this.instance).getTopic();
        }

        @Override // com.oplus.pantaconnect.sdk.InternalDataBusEventOrBuilder
        public boolean hasTopic() {
            return ((InternalDataBusEvent) this.instance).hasTopic();
        }

        public Builder mergeTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).mergeTopic(internalTopic);
            return this;
        }

        public Builder setEvent(String str) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setEvent(str);
            return this;
        }

        public Builder setEventBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setEventBytes(byteString);
            return this;
        }

        public Builder setParam(String str) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setParam(str);
            return this;
        }

        public Builder setParamBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setParamBytes(byteString);
            return this;
        }

        public Builder setTopic(InternalTopic.Builder builder) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setTopic(builder.build());
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setTopic(InternalTopic internalTopic) {
            copyOnWrite();
            ((InternalDataBusEvent) this.instance).setTopic(internalTopic);
            return this;
        }
    }

    public static Builder newBuilder(InternalDataBusEvent internalDataBusEvent) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(internalDataBusEvent);
    }

    public static InternalDataBusEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalDataBusEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalDataBusEvent parseFrom(ByteString byteString) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalDataBusEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalDataBusEvent parseFrom(byte[] bArr) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalDataBusEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalDataBusEvent parseFrom(InputStream inputStream) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalDataBusEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalDataBusEvent parseFrom(CodedInputStream codedInputStream) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalDataBusEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalDataBusEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
