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
public final class WakeupParams extends GeneratedMessageLite<WakeupParams, Builder> implements WakeupParamsOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 3;
    public static final int COMPONENTTYPE_FIELD_NUMBER = 1;
    private static final WakeupParams DEFAULT_INSTANCE;
    private static volatile Parser<WakeupParams> PARSER = null;
    public static final int PKG_FIELD_NUMBER = 2;
    private int componentType_;
    private String pkg_ = "";
    private String action_ = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.WakeupParams$1, reason: invalid class name */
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
        WakeupParams wakeupParams = new WakeupParams();
        DEFAULT_INSTANCE = wakeupParams;
        GeneratedMessageLite.registerDefaultInstance(WakeupParams.class, wakeupParams);
    }

    private WakeupParams() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        this.action_ = getDefaultInstance().getAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearComponentType() {
        this.componentType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPkg() {
        this.pkg_ = getDefaultInstance().getPkg();
    }

    public static WakeupParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static WakeupParams parseDelimitedFrom(InputStream inputStream) {
        return (WakeupParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WakeupParams parseFrom(ByteBuffer byteBuffer) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WakeupParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(String str) {
        str.getClass();
        this.action_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.action_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setComponentType(int i) {
        this.componentType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkg(String str) {
        str.getClass();
        this.pkg_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPkgBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.pkg_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new WakeupParams();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ", new Object[]{"componentType_", "pkg_", "action_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WakeupParams> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WakeupParams.class) {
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

    @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
    public String getAction() {
        return this.action_;
    }

    @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
    public ByteString getActionBytes() {
        return ByteString.copyFromUtf8(this.action_);
    }

    @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
    public int getComponentType() {
        return this.componentType_;
    }

    @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
    public String getPkg() {
        return this.pkg_;
    }

    @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
    public ByteString getPkgBytes() {
        return ByteString.copyFromUtf8(this.pkg_);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<WakeupParams, Builder> implements WakeupParamsOrBuilder {
        private Builder() {
            super(WakeupParams.DEFAULT_INSTANCE);
        }

        public Builder clearAction() {
            copyOnWrite();
            ((WakeupParams) this.instance).clearAction();
            return this;
        }

        public Builder clearComponentType() {
            copyOnWrite();
            ((WakeupParams) this.instance).clearComponentType();
            return this;
        }

        public Builder clearPkg() {
            copyOnWrite();
            ((WakeupParams) this.instance).clearPkg();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
        public String getAction() {
            return ((WakeupParams) this.instance).getAction();
        }

        @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
        public ByteString getActionBytes() {
            return ((WakeupParams) this.instance).getActionBytes();
        }

        @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
        public int getComponentType() {
            return ((WakeupParams) this.instance).getComponentType();
        }

        @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
        public String getPkg() {
            return ((WakeupParams) this.instance).getPkg();
        }

        @Override // com.oplus.pantaconnect.agents.WakeupParamsOrBuilder
        public ByteString getPkgBytes() {
            return ((WakeupParams) this.instance).getPkgBytes();
        }

        public Builder setAction(String str) {
            copyOnWrite();
            ((WakeupParams) this.instance).setAction(str);
            return this;
        }

        public Builder setActionBytes(ByteString byteString) {
            copyOnWrite();
            ((WakeupParams) this.instance).setActionBytes(byteString);
            return this;
        }

        public Builder setComponentType(int i) {
            copyOnWrite();
            ((WakeupParams) this.instance).setComponentType(i);
            return this;
        }

        public Builder setPkg(String str) {
            copyOnWrite();
            ((WakeupParams) this.instance).setPkg(str);
            return this;
        }

        public Builder setPkgBytes(ByteString byteString) {
            copyOnWrite();
            ((WakeupParams) this.instance).setPkgBytes(byteString);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static Builder newBuilder(WakeupParams wakeupParams) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(wakeupParams);
    }

    public static WakeupParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WakeupParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WakeupParams parseFrom(ByteString byteString) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WakeupParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WakeupParams parseFrom(byte[] bArr) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WakeupParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WakeupParams parseFrom(InputStream inputStream) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WakeupParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WakeupParams parseFrom(CodedInputStream codedInputStream) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WakeupParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WakeupParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
