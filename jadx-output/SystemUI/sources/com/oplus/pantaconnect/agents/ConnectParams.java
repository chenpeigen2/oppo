package com.oplus.pantaconnect.agents;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.WakeupParams;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectParams extends GeneratedMessageLite<ConnectParams, Builder> implements ConnectParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 3;
    public static final int CONNECTTYPE_FIELD_NUMBER = 4;
    private static final ConnectParams DEFAULT_INSTANCE;
    public static final int EXTENSION_FIELD_NUMBER = 8;
    public static final int EXTRAS_FIELD_NUMBER = 7;
    public static final int OPENCONNECTIONMODE_FIELD_NUMBER = 1;
    public static final int PAIRACTION_FIELD_NUMBER = 2;
    private static volatile Parser<ConnectParams> PARSER = null;
    public static final int SCHEDULETYPE_FIELD_NUMBER = 5;
    public static final int WAKEUP_FIELD_NUMBER = 6;
    private int bitField0_;
    private InternalAgentClient client_;
    private int connectType_;
    private ExtensionArgs extension_;
    private ByteString extras_ = ByteString.EMPTY;
    private int openConnectionMode_;
    private int pairAction_;
    private int scheduleType_;
    private WakeupParams wakeup_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.ConnectParams$1, reason: invalid class name */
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
        ConnectParams connectParams = new ConnectParams();
        DEFAULT_INSTANCE = connectParams;
        GeneratedMessageLite.registerDefaultInstance(ConnectParams.class, connectParams);
    }

    private ConnectParams() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConnectType() {
        this.connectType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtras() {
        this.extras_ = getDefaultInstance().getExtras();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOpenConnectionMode() {
        this.openConnectionMode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPairAction() {
        this.pairAction_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScheduleType() {
        this.scheduleType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWakeup() {
        this.wakeup_ = null;
        this.bitField0_ &= -3;
    }

    public static ConnectParams getDefaultInstance() {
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
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeWakeup(WakeupParams wakeupParams) {
        wakeupParams.getClass();
        WakeupParams wakeupParams2 = this.wakeup_;
        if (wakeupParams2 == null || wakeupParams2 == WakeupParams.getDefaultInstance()) {
            this.wakeup_ = wakeupParams;
        } else {
            this.wakeup_ = WakeupParams.newBuilder(this.wakeup_).mergeFrom((WakeupParams.Builder) wakeupParams).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static ConnectParams parseDelimitedFrom(InputStream inputStream) {
        return (ConnectParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ConnectParams parseFrom(ByteBuffer byteBuffer) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ConnectParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClient(InternalAgentClient internalAgentClient) {
        internalAgentClient.getClass();
        this.client_ = internalAgentClient;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectType(ConnectType connectType) {
        this.connectType_ = connectType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectTypeValue(int i) {
        this.connectType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(ExtensionArgs extensionArgs) {
        extensionArgs.getClass();
        this.extension_ = extensionArgs;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtras(ByteString byteString) {
        byteString.getClass();
        this.extras_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenConnectionMode(OpenConnectionMode openConnectionMode) {
        this.openConnectionMode_ = openConnectionMode.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenConnectionModeValue(int i) {
        this.openConnectionMode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPairAction(InternalPairAction internalPairAction) {
        this.pairAction_ = internalPairAction.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPairActionValue(int i) {
        this.pairAction_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScheduleType(ConnectScheduleStrategyType connectScheduleStrategyType) {
        this.scheduleType_ = connectScheduleStrategyType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScheduleTypeValue(int i) {
        this.scheduleType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWakeup(WakeupParams wakeupParams) {
        wakeupParams.getClass();
        this.wakeup_ = wakeupParams;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ConnectParams();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\f\u0002\f\u0003ဉ\u0000\u0004\f\u0005\f\u0006ဉ\u0001\u0007\n\bဉ\u0002", new Object[]{"bitField0_", "openConnectionMode_", "pairAction_", "client_", "connectType_", "scheduleType_", "wakeup_", "extras_", "extension_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ConnectParams> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ConnectParams.class) {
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

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ExtensionArgs getExtension() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ByteString getExtras() {
        return this.extras_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public OpenConnectionMode getOpenConnectionMode() {
        OpenConnectionMode openConnectionModeForNumber = OpenConnectionMode.forNumber(this.openConnectionMode_);
        return openConnectionModeForNumber == null ? OpenConnectionMode.UNRECOGNIZED : openConnectionModeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getOpenConnectionModeValue() {
        return this.openConnectionMode_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public InternalPairAction getPairAction() {
        InternalPairAction internalPairActionForNumber = InternalPairAction.forNumber(this.pairAction_);
        return internalPairActionForNumber == null ? InternalPairAction.UNRECOGNIZED : internalPairActionForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getPairActionValue() {
        return this.pairAction_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ConnectScheduleStrategyType getScheduleType() {
        ConnectScheduleStrategyType connectScheduleStrategyTypeForNumber = ConnectScheduleStrategyType.forNumber(this.scheduleType_);
        return connectScheduleStrategyTypeForNumber == null ? ConnectScheduleStrategyType.UNRECOGNIZED : connectScheduleStrategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getScheduleTypeValue() {
        return this.scheduleType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public WakeupParams getWakeup() {
        WakeupParams wakeupParams = this.wakeup_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasExtension() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasWakeup() {
        return (this.bitField0_ & 2) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<ConnectParams, Builder> implements ConnectParamsOrBuilder {
        private Builder() {
            super(ConnectParams.DEFAULT_INSTANCE);
        }

        public Builder clearClient() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearClient();
            return this;
        }

        public Builder clearConnectType() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearConnectType();
            return this;
        }

        public Builder clearExtension() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearExtension();
            return this;
        }

        public Builder clearExtras() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearExtras();
            return this;
        }

        public Builder clearOpenConnectionMode() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearOpenConnectionMode();
            return this;
        }

        public Builder clearPairAction() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearPairAction();
            return this;
        }

        public Builder clearScheduleType() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearScheduleType();
            return this;
        }

        public Builder clearWakeup() {
            copyOnWrite();
            ((ConnectParams) this.instance).clearWakeup();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public InternalAgentClient getClient() {
            return ((ConnectParams) this.instance).getClient();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ConnectType getConnectType() {
            return ((ConnectParams) this.instance).getConnectType();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getConnectTypeValue() {
            return ((ConnectParams) this.instance).getConnectTypeValue();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ExtensionArgs getExtension() {
            return ((ConnectParams) this.instance).getExtension();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ByteString getExtras() {
            return ((ConnectParams) this.instance).getExtras();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public OpenConnectionMode getOpenConnectionMode() {
            return ((ConnectParams) this.instance).getOpenConnectionMode();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getOpenConnectionModeValue() {
            return ((ConnectParams) this.instance).getOpenConnectionModeValue();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public InternalPairAction getPairAction() {
            return ((ConnectParams) this.instance).getPairAction();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getPairActionValue() {
            return ((ConnectParams) this.instance).getPairActionValue();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ConnectScheduleStrategyType getScheduleType() {
            return ((ConnectParams) this.instance).getScheduleType();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getScheduleTypeValue() {
            return ((ConnectParams) this.instance).getScheduleTypeValue();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public WakeupParams getWakeup() {
            return ((ConnectParams) this.instance).getWakeup();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasClient() {
            return ((ConnectParams) this.instance).hasClient();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasExtension() {
            return ((ConnectParams) this.instance).hasExtension();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasWakeup() {
            return ((ConnectParams) this.instance).hasWakeup();
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((ConnectParams) this.instance).mergeClient(internalAgentClient);
            return this;
        }

        public Builder mergeExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((ConnectParams) this.instance).mergeExtension(extensionArgs);
            return this;
        }

        public Builder mergeWakeup(WakeupParams wakeupParams) {
            copyOnWrite();
            ((ConnectParams) this.instance).mergeWakeup(wakeupParams);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            copyOnWrite();
            ((ConnectParams) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setConnectType(ConnectType connectType) {
            copyOnWrite();
            ((ConnectParams) this.instance).setConnectType(connectType);
            return this;
        }

        public Builder setConnectTypeValue(int i) {
            copyOnWrite();
            ((ConnectParams) this.instance).setConnectTypeValue(i);
            return this;
        }

        public Builder setExtension(ExtensionArgs.Builder builder) {
            copyOnWrite();
            ((ConnectParams) this.instance).setExtension(builder.build());
            return this;
        }

        public Builder setExtras(ByteString byteString) {
            copyOnWrite();
            ((ConnectParams) this.instance).setExtras(byteString);
            return this;
        }

        public Builder setOpenConnectionMode(OpenConnectionMode openConnectionMode) {
            copyOnWrite();
            ((ConnectParams) this.instance).setOpenConnectionMode(openConnectionMode);
            return this;
        }

        public Builder setOpenConnectionModeValue(int i) {
            copyOnWrite();
            ((ConnectParams) this.instance).setOpenConnectionModeValue(i);
            return this;
        }

        public Builder setPairAction(InternalPairAction internalPairAction) {
            copyOnWrite();
            ((ConnectParams) this.instance).setPairAction(internalPairAction);
            return this;
        }

        public Builder setPairActionValue(int i) {
            copyOnWrite();
            ((ConnectParams) this.instance).setPairActionValue(i);
            return this;
        }

        public Builder setScheduleType(ConnectScheduleStrategyType connectScheduleStrategyType) {
            copyOnWrite();
            ((ConnectParams) this.instance).setScheduleType(connectScheduleStrategyType);
            return this;
        }

        public Builder setScheduleTypeValue(int i) {
            copyOnWrite();
            ((ConnectParams) this.instance).setScheduleTypeValue(i);
            return this;
        }

        public Builder setWakeup(WakeupParams.Builder builder) {
            copyOnWrite();
            ((ConnectParams) this.instance).setWakeup(builder.build());
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((ConnectParams) this.instance).setClient(internalAgentClient);
            return this;
        }

        public Builder setExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((ConnectParams) this.instance).setExtension(extensionArgs);
            return this;
        }

        public Builder setWakeup(WakeupParams wakeupParams) {
            copyOnWrite();
            ((ConnectParams) this.instance).setWakeup(wakeupParams);
            return this;
        }
    }

    public static Builder newBuilder(ConnectParams connectParams) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(connectParams);
    }

    public static ConnectParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(ByteString byteString) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ConnectParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(byte[] bArr) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ConnectParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(InputStream inputStream) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ConnectParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(CodedInputStream codedInputStream) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ConnectParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConnectParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
