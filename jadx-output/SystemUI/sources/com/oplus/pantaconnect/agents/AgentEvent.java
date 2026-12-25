package com.oplus.pantaconnect.agents;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalPayloadBuffer;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AgentEvent extends GeneratedMessageLite<AgentEvent, Builder> implements AgentEventOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 2;
    private static final AgentEvent DEFAULT_INSTANCE;
    public static final int DISPLAYNAME_FIELD_NUMBER = 3;
    public static final int ERRORCODE_FIELD_NUMBER = 6;
    public static final int EXTENSION_FIELD_NUMBER = 4;
    private static volatile Parser<AgentEvent> PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private InternalAgentClient client_;
    private String displayName_ = "";
    private int errorCode_;
    private ExtensionArgs extension_;
    private InternalPayloadBuffer payload_;
    private int type_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.pantaconnect.agents.AgentEvent$1, reason: invalid class name */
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
        AgentEvent agentEvent = new AgentEvent();
        DEFAULT_INSTANCE = agentEvent;
        GeneratedMessageLite.registerDefaultInstance(AgentEvent.class, agentEvent);
    }

    private AgentEvent() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisplayName() {
        this.displayName_ = getDefaultInstance().getDisplayName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorCode() {
        this.errorCode_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPayload() {
        this.payload_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static AgentEvent getDefaultInstance() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePayload(InternalPayloadBuffer internalPayloadBuffer) {
        internalPayloadBuffer.getClass();
        InternalPayloadBuffer internalPayloadBuffer2 = this.payload_;
        if (internalPayloadBuffer2 == null || internalPayloadBuffer2 == InternalPayloadBuffer.getDefaultInstance()) {
            this.payload_ = internalPayloadBuffer;
        } else {
            this.payload_ = InternalPayloadBuffer.newBuilder(this.payload_).mergeFrom((InternalPayloadBuffer.Builder) internalPayloadBuffer).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static AgentEvent parseDelimitedFrom(InputStream inputStream) {
        return (AgentEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AgentEvent parseFrom(ByteBuffer byteBuffer) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<AgentEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClient(InternalAgentClient internalAgentClient) {
        internalAgentClient.getClass();
        this.client_ = internalAgentClient;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayName(String str) {
        str.getClass();
        this.displayName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.displayName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorCode(int i) {
        this.errorCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(ExtensionArgs extensionArgs) {
        extensionArgs.getClass();
        this.extension_ = extensionArgs;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPayload(InternalPayloadBuffer internalPayloadBuffer) {
        internalPayloadBuffer.getClass();
        this.payload_ = internalPayloadBuffer;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(EventType eventType) {
        this.type_ = eventType.getNumber();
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
                return new AgentEvent();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003Ȉ\u0004ဉ\u0001\u0005ဉ\u0002\u0006\u0004", new Object[]{"bitField0_", "type_", "client_", "displayName_", "extension_", "payload_", "errorCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AgentEvent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AgentEvent.class) {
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

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public String getDisplayName() {
        return this.displayName_;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public ByteString getDisplayNameBytes() {
        return ByteString.copyFromUtf8(this.displayName_);
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public ExtensionArgs getExtension() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public InternalPayloadBuffer getPayload() {
        InternalPayloadBuffer internalPayloadBuffer = this.payload_;
        return internalPayloadBuffer == null ? InternalPayloadBuffer.getDefaultInstance() : internalPayloadBuffer;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public EventType getType() {
        EventType eventTypeForNumber = EventType.forNumber(this.type_);
        return eventTypeForNumber == null ? EventType.UNRECOGNIZED : eventTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public boolean hasClient() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public boolean hasExtension() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
    public boolean hasPayload() {
        return (this.bitField0_ & 4) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<AgentEvent, Builder> implements AgentEventOrBuilder {
        private Builder() {
            super(AgentEvent.DEFAULT_INSTANCE);
        }

        public Builder clearClient() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearClient();
            return this;
        }

        public Builder clearDisplayName() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearDisplayName();
            return this;
        }

        public Builder clearErrorCode() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearErrorCode();
            return this;
        }

        public Builder clearExtension() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearExtension();
            return this;
        }

        public Builder clearPayload() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearPayload();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((AgentEvent) this.instance).clearType();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public InternalAgentClient getClient() {
            return ((AgentEvent) this.instance).getClient();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public String getDisplayName() {
            return ((AgentEvent) this.instance).getDisplayName();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public ByteString getDisplayNameBytes() {
            return ((AgentEvent) this.instance).getDisplayNameBytes();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public int getErrorCode() {
            return ((AgentEvent) this.instance).getErrorCode();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public ExtensionArgs getExtension() {
            return ((AgentEvent) this.instance).getExtension();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public InternalPayloadBuffer getPayload() {
            return ((AgentEvent) this.instance).getPayload();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public EventType getType() {
            return ((AgentEvent) this.instance).getType();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public int getTypeValue() {
            return ((AgentEvent) this.instance).getTypeValue();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public boolean hasClient() {
            return ((AgentEvent) this.instance).hasClient();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public boolean hasExtension() {
            return ((AgentEvent) this.instance).hasExtension();
        }

        @Override // com.oplus.pantaconnect.agents.AgentEventOrBuilder
        public boolean hasPayload() {
            return ((AgentEvent) this.instance).hasPayload();
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((AgentEvent) this.instance).mergeClient(internalAgentClient);
            return this;
        }

        public Builder mergeExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((AgentEvent) this.instance).mergeExtension(extensionArgs);
            return this;
        }

        public Builder mergePayload(InternalPayloadBuffer internalPayloadBuffer) {
            copyOnWrite();
            ((AgentEvent) this.instance).mergePayload(internalPayloadBuffer);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            copyOnWrite();
            ((AgentEvent) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setDisplayName(String str) {
            copyOnWrite();
            ((AgentEvent) this.instance).setDisplayName(str);
            return this;
        }

        public Builder setDisplayNameBytes(ByteString byteString) {
            copyOnWrite();
            ((AgentEvent) this.instance).setDisplayNameBytes(byteString);
            return this;
        }

        public Builder setErrorCode(int i) {
            copyOnWrite();
            ((AgentEvent) this.instance).setErrorCode(i);
            return this;
        }

        public Builder setExtension(ExtensionArgs.Builder builder) {
            copyOnWrite();
            ((AgentEvent) this.instance).setExtension(builder.build());
            return this;
        }

        public Builder setPayload(InternalPayloadBuffer.Builder builder) {
            copyOnWrite();
            ((AgentEvent) this.instance).setPayload(builder.build());
            return this;
        }

        public Builder setType(EventType eventType) {
            copyOnWrite();
            ((AgentEvent) this.instance).setType(eventType);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((AgentEvent) this.instance).setTypeValue(i);
            return this;
        }

        public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            copyOnWrite();
            ((AgentEvent) this.instance).setClient(internalAgentClient);
            return this;
        }

        public Builder setExtension(ExtensionArgs extensionArgs) {
            copyOnWrite();
            ((AgentEvent) this.instance).setExtension(extensionArgs);
            return this;
        }

        public Builder setPayload(InternalPayloadBuffer internalPayloadBuffer) {
            copyOnWrite();
            ((AgentEvent) this.instance).setPayload(internalPayloadBuffer);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum EventType implements Internal.EnumLite {
        AGENT_FOUND(0),
        AGENT_CONNECTED(1),
        AGENT_DISCONNECTED(2),
        PAYLOAD_RECEIVE(3),
        PAYLOAD_UPDATE(4),
        PAYLOAD_REQUEST(5),
        EXTENSION_EVENT(6),
        AGENT_LOST(7),
        DISPLAY_DEVICES_CHANGE(8),
        UNRECOGNIZED(-1);

        public static final int AGENT_CONNECTED_VALUE = 1;
        public static final int AGENT_DISCONNECTED_VALUE = 2;
        public static final int AGENT_FOUND_VALUE = 0;
        public static final int AGENT_LOST_VALUE = 7;
        public static final int DISPLAY_DEVICES_CHANGE_VALUE = 8;
        public static final int EXTENSION_EVENT_VALUE = 6;
        public static final int PAYLOAD_RECEIVE_VALUE = 3;
        public static final int PAYLOAD_REQUEST_VALUE = 5;
        public static final int PAYLOAD_UPDATE_VALUE = 4;
        private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.oplus.pantaconnect.agents.AgentEvent.EventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EventType findValueByNumber(int i) {
                return EventType.forNumber(i);
            }
        };
        private final int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class EventTypeVerifier implements Internal.EnumVerifier {
            public static final Internal.EnumVerifier INSTANCE = new EventTypeVerifier();

            private EventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return EventType.forNumber(i) != null;
            }
        }

        EventType(int i) {
            this.value = i;
        }

        public static EventType forNumber(int i) {
            switch (i) {
                case 0:
                    return AGENT_FOUND;
                case 1:
                    return AGENT_CONNECTED;
                case 2:
                    return AGENT_DISCONNECTED;
                case 3:
                    return PAYLOAD_RECEIVE;
                case 4:
                    return PAYLOAD_UPDATE;
                case 5:
                    return PAYLOAD_REQUEST;
                case 6:
                    return EXTENSION_EVENT;
                case 7:
                    return AGENT_LOST;
                case 8:
                    return DISPLAY_DEVICES_CHANGE;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<EventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return EventTypeVerifier.INSTANCE;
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
        public static EventType valueOf(int i) {
            return forNumber(i);
        }
    }

    public static Builder newBuilder(AgentEvent agentEvent) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(agentEvent);
    }

    public static AgentEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AgentEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AgentEvent parseFrom(ByteString byteString) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AgentEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AgentEvent parseFrom(byte[] bArr) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AgentEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AgentEvent parseFrom(InputStream inputStream) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AgentEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AgentEvent parseFrom(CodedInputStream codedInputStream) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AgentEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
