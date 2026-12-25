package com.oplus.pantaconnect.agents;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtensionArgs extends GeneratedMessageLite<ExtensionArgs, Builder> implements ExtensionArgsOrBuilder {
    public static final int ARGS_FIELD_NUMBER = 2;
    private static final ExtensionArgs DEFAULT_INSTANCE;
    private static volatile Parser<ExtensionArgs> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private String type_ = "";
    private ByteString args_ = ByteString.EMPTY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.ExtensionArgs$1, reason: invalid class name */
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
        ExtensionArgs extensionArgs = new ExtensionArgs();
        DEFAULT_INSTANCE = extensionArgs;
        GeneratedMessageLite.registerDefaultInstance(ExtensionArgs.class, extensionArgs);
    }

    private ExtensionArgs() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearArgs() {
        this.args_ = getDefaultInstance().getArgs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    public static ExtensionArgs getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static ExtensionArgs parseDelimitedFrom(InputStream inputStream) {
        return (ExtensionArgs) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExtensionArgs parseFrom(ByteBuffer byteBuffer) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ExtensionArgs> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setArgs(ByteString byteString) {
        byteString.getClass();
        this.args_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.type_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ExtensionArgs();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"type_", "args_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ExtensionArgs> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ExtensionArgs.class) {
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

    @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
    public ByteString getArgs() {
        return this.args_;
    }

    @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
    public String getType() {
        return this.type_;
    }

    @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
    public ByteString getTypeBytes() {
        return ByteString.copyFromUtf8(this.type_);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<ExtensionArgs, Builder> implements ExtensionArgsOrBuilder {
        private Builder() {
            super(ExtensionArgs.DEFAULT_INSTANCE);
        }

        public Builder clearArgs() {
            copyOnWrite();
            ((ExtensionArgs) this.instance).clearArgs();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((ExtensionArgs) this.instance).clearType();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
        public ByteString getArgs() {
            return ((ExtensionArgs) this.instance).getArgs();
        }

        @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
        public String getType() {
            return ((ExtensionArgs) this.instance).getType();
        }

        @Override // com.oplus.pantaconnect.agents.ExtensionArgsOrBuilder
        public ByteString getTypeBytes() {
            return ((ExtensionArgs) this.instance).getTypeBytes();
        }

        public Builder setArgs(ByteString byteString) {
            copyOnWrite();
            ((ExtensionArgs) this.instance).setArgs(byteString);
            return this;
        }

        public Builder setType(String str) {
            copyOnWrite();
            ((ExtensionArgs) this.instance).setType(str);
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((ExtensionArgs) this.instance).setTypeBytes(byteString);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static Builder newBuilder(ExtensionArgs extensionArgs) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(extensionArgs);
    }

    public static ExtensionArgs parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExtensionArgs parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ExtensionArgs parseFrom(ByteString byteString) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ExtensionArgs parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ExtensionArgs parseFrom(byte[] bArr) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ExtensionArgs parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ExtensionArgs parseFrom(InputStream inputStream) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ExtensionArgs parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ExtensionArgs parseFrom(CodedInputStream codedInputStream) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ExtensionArgs parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ExtensionArgs) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
