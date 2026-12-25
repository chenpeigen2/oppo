package com.oplus.pantaconnect.sdk.timesync;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.sdk.timesync.SocketOptions;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Options extends GeneratedMessageLite<Options, Builder> implements OptionsOrBuilder {
    private static final Options DEFAULT_INSTANCE;
    public static final int DEVICEID_FIELD_NUMBER = 1;
    private static volatile Parser<Options> PARSER = null;
    public static final int SOCKETOPTIONS_FIELD_NUMBER = 2;
    private Object details_;
    private int detailsCase_ = 0;
    private String deviceId_ = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.sdk.timesync.Options$1, reason: invalid class name */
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
        Options options = new Options();
        DEFAULT_INSTANCE = options;
        GeneratedMessageLite.registerDefaultInstance(Options.class, options);
    }

    private Options() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetails() {
        this.detailsCase_ = 0;
        this.details_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceId() {
        this.deviceId_ = getDefaultInstance().getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSocketOptions() {
        if (this.detailsCase_ == 2) {
            this.detailsCase_ = 0;
            this.details_ = null;
        }
    }

    public static Options getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSocketOptions(SocketOptions socketOptions) {
        socketOptions.getClass();
        if (this.detailsCase_ != 2 || this.details_ == SocketOptions.getDefaultInstance()) {
            this.details_ = socketOptions;
        } else {
            this.details_ = SocketOptions.newBuilder((SocketOptions) this.details_).mergeFrom((SocketOptions.Builder) socketOptions).buildPartial();
        }
        this.detailsCase_ = 2;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Options parseDelimitedFrom(InputStream inputStream) {
        return (Options) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Options parseFrom(ByteBuffer byteBuffer) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Options> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceId(String str) {
        str.getClass();
        this.deviceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSocketOptions(SocketOptions socketOptions) {
        socketOptions.getClass();
        this.details_ = socketOptions;
        this.detailsCase_ = 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new Options();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"details_", "detailsCase_", "deviceId_", SocketOptions.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Options> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Options.class) {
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

    @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
    public DetailsCase getDetailsCase() {
        return DetailsCase.forNumber(this.detailsCase_);
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
    public String getDeviceId() {
        return this.deviceId_;
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
    public ByteString getDeviceIdBytes() {
        return ByteString.copyFromUtf8(this.deviceId_);
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
    public SocketOptions getSocketOptions() {
        return this.detailsCase_ == 2 ? (SocketOptions) this.details_ : SocketOptions.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
    public boolean hasSocketOptions() {
        return this.detailsCase_ == 2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<Options, Builder> implements OptionsOrBuilder {
        private Builder() {
            super(Options.DEFAULT_INSTANCE);
        }

        public Builder clearDetails() {
            copyOnWrite();
            ((Options) this.instance).clearDetails();
            return this;
        }

        public Builder clearDeviceId() {
            copyOnWrite();
            ((Options) this.instance).clearDeviceId();
            return this;
        }

        public Builder clearSocketOptions() {
            copyOnWrite();
            ((Options) this.instance).clearSocketOptions();
            return this;
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
        public DetailsCase getDetailsCase() {
            return ((Options) this.instance).getDetailsCase();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
        public String getDeviceId() {
            return ((Options) this.instance).getDeviceId();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
        public ByteString getDeviceIdBytes() {
            return ((Options) this.instance).getDeviceIdBytes();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
        public SocketOptions getSocketOptions() {
            return ((Options) this.instance).getSocketOptions();
        }

        @Override // com.oplus.pantaconnect.sdk.timesync.OptionsOrBuilder
        public boolean hasSocketOptions() {
            return ((Options) this.instance).hasSocketOptions();
        }

        public Builder mergeSocketOptions(SocketOptions socketOptions) {
            copyOnWrite();
            ((Options) this.instance).mergeSocketOptions(socketOptions);
            return this;
        }

        public Builder setDeviceId(String str) {
            copyOnWrite();
            ((Options) this.instance).setDeviceId(str);
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) {
            copyOnWrite();
            ((Options) this.instance).setDeviceIdBytes(byteString);
            return this;
        }

        public Builder setSocketOptions(SocketOptions.Builder builder) {
            copyOnWrite();
            ((Options) this.instance).setSocketOptions(builder.build());
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setSocketOptions(SocketOptions socketOptions) {
            copyOnWrite();
            ((Options) this.instance).setSocketOptions(socketOptions);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum DetailsCase {
        SOCKETOPTIONS(2),
        DETAILS_NOT_SET(0);

        private final int value;

        DetailsCase(int i) {
            this.value = i;
        }

        public static DetailsCase forNumber(int i) {
            if (i == 0) {
                return DETAILS_NOT_SET;
            }
            if (i != 2) {
                return null;
            }
            return SOCKETOPTIONS;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static DetailsCase valueOf(int i) {
            return forNumber(i);
        }
    }

    public static Builder newBuilder(Options options) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(options);
    }

    public static Options parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Options parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Options parseFrom(ByteString byteString) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Options parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Options parseFrom(byte[] bArr) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Options parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Options parseFrom(InputStream inputStream) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Options parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Options parseFrom(CodedInputStream codedInputStream) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Options parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Options) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
