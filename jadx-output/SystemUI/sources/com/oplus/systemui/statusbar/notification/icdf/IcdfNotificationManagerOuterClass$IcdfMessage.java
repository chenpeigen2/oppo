package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPerson;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$IcdfMessage extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder {
    private static final IcdfNotificationManagerOuterClass$IcdfMessage DEFAULT_INSTANCE;
    public static final int MESSAGINGMESSAGE_FIELD_NUMBER = 1;
    private static volatile Parser<IcdfNotificationManagerOuterClass$IcdfMessage> PARSER = null;
    public static final int PERSON_FIELD_NUMBER = 2;
    private int bitField0_;
    private Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> messagingMessage_ = GeneratedMessageLite.emptyProtobufList();
    private IcdfNotificationManagerOuterClass$IcdfPerson person_;

    /* renamed from: -$$Nest$maddMessagingMessage, reason: not valid java name */
    public static void m10536$$Nest$maddMessagingMessage(IcdfNotificationManagerOuterClass$IcdfMessage icdfNotificationManagerOuterClass$IcdfMessage, IcdfNotificationManagerOuterClass$IcdfMessagingMessage icdfNotificationManagerOuterClass$IcdfMessagingMessage) {
        icdfNotificationManagerOuterClass$IcdfMessage.getClass();
        icdfNotificationManagerOuterClass$IcdfMessagingMessage.getClass();
        Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> protobufList = icdfNotificationManagerOuterClass$IcdfMessage.messagingMessage_;
        if (!protobufList.isModifiable()) {
            icdfNotificationManagerOuterClass$IcdfMessage.messagingMessage_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        icdfNotificationManagerOuterClass$IcdfMessage.messagingMessage_.add(icdfNotificationManagerOuterClass$IcdfMessagingMessage);
    }

    static {
        IcdfNotificationManagerOuterClass$IcdfMessage icdfNotificationManagerOuterClass$IcdfMessage = new IcdfNotificationManagerOuterClass$IcdfMessage();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$IcdfMessage;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$IcdfMessage.class, icdfNotificationManagerOuterClass$IcdfMessage);
    }

    public static IcdfNotificationManagerOuterClass$IcdfMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPerson(IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson) {
        icdfNotificationManagerOuterClass$IcdfPerson.getClass();
        this.person_ = icdfNotificationManagerOuterClass$IcdfPerson;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$IcdfMessage();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "messagingMessage_", IcdfNotificationManagerOuterClass$IcdfMessagingMessage.class, "person_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$IcdfMessage> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$IcdfMessage.class) {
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

    public final IcdfNotificationManagerOuterClass$IcdfMessagingMessage getMessagingMessage(int i) {
        return this.messagingMessage_.get(i);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
    public int getMessagingMessageCount() {
        return this.messagingMessage_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
    public List<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> getMessagingMessageList() {
        return this.messagingMessage_;
    }

    public List<? extends IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder> getMessagingMessageOrBuilderList() {
        return this.messagingMessage_;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
    public IcdfNotificationManagerOuterClass$IcdfPerson getPerson() {
        IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson = this.person_;
        return icdfNotificationManagerOuterClass$IcdfPerson == null ? IcdfNotificationManagerOuterClass$IcdfPerson.getDefaultInstance() : icdfNotificationManagerOuterClass$IcdfPerson;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder {
        public final void addMessagingMessage(IcdfNotificationManagerOuterClass$IcdfMessagingMessage icdfNotificationManagerOuterClass$IcdfMessagingMessage) {
            copyOnWrite();
            IcdfNotificationManagerOuterClass$IcdfMessage.m10536$$Nest$maddMessagingMessage((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance, icdfNotificationManagerOuterClass$IcdfMessagingMessage);
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
        public int getMessagingMessageCount() {
            return ((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance).getMessagingMessageCount();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
        public List<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> getMessagingMessageList() {
            return Collections.unmodifiableList(((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance).getMessagingMessageList());
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder
        public IcdfNotificationManagerOuterClass$IcdfPerson getPerson() {
            return ((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance).getPerson();
        }

        public Builder setPerson(IcdfNotificationManagerOuterClass$IcdfPerson.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance).setPerson((IcdfNotificationManagerOuterClass$IcdfPerson) builder.build());
            return this;
        }

        public Builder setPerson(IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessage) this.instance).setPerson(icdfNotificationManagerOuterClass$IcdfPerson);
            return this;
        }
    }
}
