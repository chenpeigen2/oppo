package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoveryParams extends GeneratedMessageLite<DiscoveryParams, Builder> implements DiscoveryParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    private static final DiscoveryParams DEFAULT_INSTANCE;
    public static final int EXTENSION_FIELD_NUMBER = 3;
    private static volatile Parser<DiscoveryParams> PARSER = null;
    public static final int STRATEGY_FIELD_NUMBER = 2;
    private int bitField0_;
    private InternalAgentClient client_;
    private ExtensionArgs extension_;
    private int strategy_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.DiscoveryParams$1, reason: invalid class name */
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
        DiscoveryParams discoveryParams = new DiscoveryParams();
        DEFAULT_INSTANCE = discoveryParams;
        GeneratedMessageLite.registerDefaultInstance(DiscoveryParams.class, discoveryParams);
    }

    private DiscoveryParams() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrategy() {
        this.strategy_ = 0;
    }

    public static DiscoveryParams getDefaultInstance() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExtension(ExtensionArgs extensionArgs) {
        extensionArgs.getClass();
        ExtensionArgs extensionArgs2 = this.extension_;
        if (extensionArgs2 == null || extensionArgs2 == ExtensionArgs.getDefaultInstance()) {
            this.extension_ = extensionArgs;
        } else {
            this.extension_ = ExtensionArgs.newBuilder(this.extension_).mergeFrom((ExtensionArgs.Builder) extensionArgs).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static DiscoveryParams parseDelimitedFrom(InputStream inputStream) {
        return (DiscoveryParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DiscoveryParams parseFrom(ByteBuffer byteBuffer) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DiscoveryParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClient(InternalAgentClient internalAgentClient) {
        internalAgentClient.getClass();
        this.client_ = internalAgentClient;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(ExtensionArgs extensionArgs) {
        extensionArgs.getClass();
        this.extension_ = extensionArgs;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrategy(StrategyType strategyType) {
        this.strategy_ = strategyType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrategyValue(int i) {
        this.strategy_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new DiscoveryParams();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "client_", "strategy_", "extension_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DiscoveryParams> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DiscoveryParams.class) {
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

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public ExtensionArgs getExtension() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public StrategyType getStrategy() {
        StrategyType strategyTypeForNumber = StrategyType.forNumber(this.strategy_);
        return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public int getStrategyValue() {
        return this.strategy_;
    }

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
    public boolean hasExtension() {
        return (this.bitField0_ & 2) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<DiscoveryParams, Builder> implements DiscoveryParamsOrBuilder {
        private Builder() {
            super(DiscoveryParams.DEFAULT_INSTANCE);
        }

        public Builder clearClient() {
            copyOnWrite();
            ((DiscoveryParams) this.instance).clearClient();
            return this;
        }

        public Builder clearExtension() {
            copyOnWrite();
            ((DiscoveryParams) this.instance).clearExtension();
            return this;
        }

        public Builder clearStrategy() {
            copyOnWrite();
            ((DiscoveryParams) this.instance).clearStrategy();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public InternalAgentClient getClient() {
            return ((DiscoveryParams) this.instance).getClient();
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public ExtensionArgs getExtension() {
            return ((DiscoveryParams) this.instance).getExtension();
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public StrategyType getStrategy() {
            return ((DiscoveryParams) this.instance).getStrategy();
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public int getStrategyValue() {
            return ((DiscoveryParams) this.instance).getStrategyValue();
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public boolean hasClient() {
            return ((DiscoveryParams) this.instance).hasClient();
        }

        @Override // com.oplus.pantaconnect.agents.DiscoveryParamsOrBuilder
        public boolean hasExtension() {
            return ((DiscoveryParams) this.instance).hasExtension();
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).mergeClient(internalAgentClient);
            return this;
        }

        public Builder mergeExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).mergeExtension(extensionArgs);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setExtension(ExtensionArgs.Builder builder) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setExtension(builder.build());
            return this;
        }

        public Builder setStrategy(StrategyType strategyType) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setStrategy(strategyType);
            return this;
        }

        public Builder setStrategyValue(int i) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setStrategyValue(i);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setClient(internalAgentClient);
            return this;
        }

        public Builder setExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((DiscoveryParams) this.instance).setExtension(extensionArgs);
            return this;
        }
    }

    public static Builder newBuilder(DiscoveryParams discoveryParams) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(discoveryParams);
    }

    public static DiscoveryParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DiscoveryParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DiscoveryParams parseFrom(ByteString byteString) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DiscoveryParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DiscoveryParams parseFrom(byte[] bArr) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DiscoveryParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DiscoveryParams parseFrom(InputStream inputStream) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DiscoveryParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DiscoveryParams parseFrom(CodedInputStream codedInputStream) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DiscoveryParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DiscoveryParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
