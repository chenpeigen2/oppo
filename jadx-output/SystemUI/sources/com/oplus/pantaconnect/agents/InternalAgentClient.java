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
public final class InternalAgentClient extends GeneratedMessageLite<InternalAgentClient, Builder> implements InternalAgentClientOrBuilder {
    public static final int AGENTID_FIELD_NUMBER = 1;
    public static final int APPNAME_FIELD_NUMBER = 4;
    public static final int CHANNELNAME_FIELD_NUMBER = 5;
    public static final int CONNECTIONID_FIELD_NUMBER = 7;
    private static final InternalAgentClient DEFAULT_INSTANCE;
    private static volatile Parser<InternalAgentClient> PARSER = null;
    public static final int PID_FIELD_NUMBER = 3;
    public static final int PKG_FIELD_NUMBER = 2;
    public static final int ROLE_FIELD_NUMBER = 6;
    private long connectionId_;
    private int pid_;
    private int role_;
    private String agentId_ = "";
    private String pkg_ = "";
    private String appName_ = "";
    private String channelName_ = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.InternalAgentClient$1, reason: invalid class name */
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
        InternalAgentClient internalAgentClient = new InternalAgentClient();
        DEFAULT_INSTANCE = internalAgentClient;
        GeneratedMessageLite.registerDefaultInstance(InternalAgentClient.class, internalAgentClient);
    }

    private InternalAgentClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAgentId() {
        this.agentId_ = getDefaultInstance().getAgentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppName() {
        this.appName_ = getDefaultInstance().getAppName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChannelName() {
        this.channelName_ = getDefaultInstance().getChannelName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConnectionId() {
        this.connectionId_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPid() {
        this.pid_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPkg() {
        this.pkg_ = getDefaultInstance().getPkg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRole() {
        this.role_ = 0;
    }

    public static InternalAgentClient getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalAgentClient parseDelimitedFrom(InputStream inputStream) {
        return (InternalAgentClient) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalAgentClient parseFrom(ByteBuffer byteBuffer) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalAgentClient> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAgentId(String str) {
        str.getClass();
        this.agentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAgentIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.agentId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppName(String str) {
        str.getClass();
        this.appName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannelName(String str) {
        str.getClass();
        this.channelName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChannelNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.channelName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectionId(long j) {
        this.connectionId_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPid(int i) {
        this.pid_ = i;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setRole(Role role) {
        this.role_ = role.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoleValue(int i) {
        this.role_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new InternalAgentClient();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005Ȉ\u0006\f\u0007\u0002", new Object[]{"agentId_", "pkg_", "pid_", "appName_", "channelName_", "role_", "connectionId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalAgentClient> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (InternalAgentClient.class) {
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

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public String getAgentId() {
        return this.agentId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public ByteString getAgentIdBytes() {
        return ByteString.copyFromUtf8(this.agentId_);
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public String getAppName() {
        return this.appName_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public ByteString getAppNameBytes() {
        return ByteString.copyFromUtf8(this.appName_);
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public String getChannelName() {
        return this.channelName_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public ByteString getChannelNameBytes() {
        return ByteString.copyFromUtf8(this.channelName_);
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public String getPkg() {
        return this.pkg_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public ByteString getPkgBytes() {
        return ByteString.copyFromUtf8(this.pkg_);
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public Role getRole() {
        Role roleForNumber = Role.forNumber(this.role_);
        return roleForNumber == null ? Role.UNRECOGNIZED : roleForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
    public int getRoleValue() {
        return this.role_;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<InternalAgentClient, Builder> implements InternalAgentClientOrBuilder {
        private Builder() {
            super(InternalAgentClient.DEFAULT_INSTANCE);
        }

        public Builder clearAgentId() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearAgentId();
            return this;
        }

        public Builder clearAppName() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearAppName();
            return this;
        }

        public Builder clearChannelName() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearChannelName();
            return this;
        }

        public Builder clearConnectionId() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearConnectionId();
            return this;
        }

        public Builder clearPid() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearPid();
            return this;
        }

        public Builder clearPkg() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearPkg();
            return this;
        }

        public Builder clearRole() {
            copyOnWrite();
            ((InternalAgentClient) this.instance).clearRole();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public String getAgentId() {
            return ((InternalAgentClient) this.instance).getAgentId();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public ByteString getAgentIdBytes() {
            return ((InternalAgentClient) this.instance).getAgentIdBytes();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public String getAppName() {
            return ((InternalAgentClient) this.instance).getAppName();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public ByteString getAppNameBytes() {
            return ((InternalAgentClient) this.instance).getAppNameBytes();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public String getChannelName() {
            return ((InternalAgentClient) this.instance).getChannelName();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public ByteString getChannelNameBytes() {
            return ((InternalAgentClient) this.instance).getChannelNameBytes();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public long getConnectionId() {
            return ((InternalAgentClient) this.instance).getConnectionId();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public int getPid() {
            return ((InternalAgentClient) this.instance).getPid();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public String getPkg() {
            return ((InternalAgentClient) this.instance).getPkg();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public ByteString getPkgBytes() {
            return ((InternalAgentClient) this.instance).getPkgBytes();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public Role getRole() {
            return ((InternalAgentClient) this.instance).getRole();
        }

        @Override // com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder
        public int getRoleValue() {
            return ((InternalAgentClient) this.instance).getRoleValue();
        }

        public Builder setAgentId(String str) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setAgentId(str);
            return this;
        }

        public Builder setAgentIdBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setAgentIdBytes(byteString);
            return this;
        }

        public Builder setAppName(String str) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setAppName(str);
            return this;
        }

        public Builder setAppNameBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setAppNameBytes(byteString);
            return this;
        }

        public Builder setChannelName(String str) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setChannelName(str);
            return this;
        }

        public Builder setChannelNameBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setChannelNameBytes(byteString);
            return this;
        }

        public Builder setConnectionId(long j) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setConnectionId(j);
            return this;
        }

        public Builder setPid(int i) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setPid(i);
            return this;
        }

        public Builder setPkg(String str) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setPkg(str);
            return this;
        }

        public Builder setPkgBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setPkgBytes(byteString);
            return this;
        }

        public Builder setRole(Role role) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setRole(role);
            return this;
        }

        public Builder setRoleValue(int i) {
            copyOnWrite();
            ((InternalAgentClient) this.instance).setRoleValue(i);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static Builder newBuilder(InternalAgentClient internalAgentClient) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(internalAgentClient);
    }

    public static InternalAgentClient parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalAgentClient parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalAgentClient parseFrom(ByteString byteString) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalAgentClient parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalAgentClient parseFrom(byte[] bArr) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalAgentClient parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalAgentClient parseFrom(InputStream inputStream) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalAgentClient parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalAgentClient parseFrom(CodedInputStream codedInputStream) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalAgentClient parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
