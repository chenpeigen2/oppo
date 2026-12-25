package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPerson;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IcdfNotificationManagerOuterClass$MessagingStyleState extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder {
    public static final int CONVERSATIONTITLE_FIELD_NUMBER = 1;
    private static final IcdfNotificationManagerOuterClass$MessagingStyleState DEFAULT_INSTANCE;
    public static final int HISTORICMESSAGES_FIELD_NUMBER = 3;
    public static final int MESSAGES_FIELD_NUMBER = 2;
    private static volatile Parser<IcdfNotificationManagerOuterClass$MessagingStyleState> PARSER = null;
    public static final int PERSON_FIELD_NUMBER = 4;
    private int bitField0_;
    private StringValue conversationTitle_;
    private IcdfNotificationManagerOuterClass$IcdfPerson person_;
    private Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfMessage> messages_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfMessage> historicMessages_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: -$$Nest$maddMessages, reason: not valid java name */
    public static void m10565$$Nest$maddMessages(IcdfNotificationManagerOuterClass$MessagingStyleState icdfNotificationManagerOuterClass$MessagingStyleState, IcdfNotificationManagerOuterClass$IcdfMessage icdfNotificationManagerOuterClass$IcdfMessage) {
        icdfNotificationManagerOuterClass$MessagingStyleState.getClass();
        icdfNotificationManagerOuterClass$IcdfMessage.getClass();
        Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfMessage> protobufList = icdfNotificationManagerOuterClass$MessagingStyleState.messages_;
        if (!protobufList.isModifiable()) {
            icdfNotificationManagerOuterClass$MessagingStyleState.messages_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        icdfNotificationManagerOuterClass$MessagingStyleState.messages_.add(icdfNotificationManagerOuterClass$IcdfMessage);
    }

    static {
        IcdfNotificationManagerOuterClass$MessagingStyleState icdfNotificationManagerOuterClass$MessagingStyleState = new IcdfNotificationManagerOuterClass$MessagingStyleState();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$MessagingStyleState;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$MessagingStyleState.class, icdfNotificationManagerOuterClass$MessagingStyleState);
    }

    public static IcdfNotificationManagerOuterClass$MessagingStyleState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConversationTitle(StringValue stringValue) {
        stringValue.getClass();
        this.conversationTitle_ = stringValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPerson(IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson) {
        icdfNotificationManagerOuterClass$IcdfPerson.getClass();
        this.person_ = icdfNotificationManagerOuterClass$IcdfPerson;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$MessagingStyleState();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b\u0004ဉ\u0001", new Object[]{"bitField0_", "conversationTitle_", "messages_", IcdfNotificationManagerOuterClass$IcdfMessage.class, "historicMessages_", IcdfNotificationManagerOuterClass$IcdfMessage.class, "person_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$MessagingStyleState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$MessagingStyleState.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public StringValue getConversationTitle() {
        StringValue stringValue = this.conversationTitle_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    public final IcdfNotificationManagerOuterClass$IcdfMessage getHistoricMessages(int i) {
        return this.historicMessages_.get(i);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public int getHistoricMessagesCount() {
        return this.historicMessages_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public List<IcdfNotificationManagerOuterClass$IcdfMessage> getHistoricMessagesList() {
        return this.historicMessages_;
    }

    public List<? extends IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder> getHistoricMessagesOrBuilderList() {
        return this.historicMessages_;
    }

    public final IcdfNotificationManagerOuterClass$IcdfMessage getMessages(int i) {
        return this.messages_.get(i);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public int getMessagesCount() {
        return this.messages_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public List<IcdfNotificationManagerOuterClass$IcdfMessage> getMessagesList() {
        return this.messages_;
    }

    public List<? extends IcdfNotificationManagerOuterClass$IcdfMessageOrBuilder> getMessagesOrBuilderList() {
        return this.messages_;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
    public IcdfNotificationManagerOuterClass$IcdfPerson getPerson() {
        IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson = this.person_;
        return icdfNotificationManagerOuterClass$IcdfPerson == null ? IcdfNotificationManagerOuterClass$IcdfPerson.getDefaultInstance() : icdfNotificationManagerOuterClass$IcdfPerson;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder {
        public final void addMessages(IcdfNotificationManagerOuterClass$IcdfMessage icdfNotificationManagerOuterClass$IcdfMessage) {
            copyOnWrite();
            IcdfNotificationManagerOuterClass$MessagingStyleState.m10565$$Nest$maddMessages((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance, icdfNotificationManagerOuterClass$IcdfMessage);
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public StringValue getConversationTitle() {
            return ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getConversationTitle();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public int getHistoricMessagesCount() {
            return ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getHistoricMessagesCount();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public List<IcdfNotificationManagerOuterClass$IcdfMessage> getHistoricMessagesList() {
            return Collections.unmodifiableList(((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getHistoricMessagesList());
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public int getMessagesCount() {
            return ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getMessagesCount();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public List<IcdfNotificationManagerOuterClass$IcdfMessage> getMessagesList() {
            return Collections.unmodifiableList(((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getMessagesList());
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleStateOrBuilder
        public IcdfNotificationManagerOuterClass$IcdfPerson getPerson() {
            return ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).getPerson();
        }

        public Builder setConversationTitle(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).setConversationTitle(builder.build());
            return this;
        }

        public Builder setPerson(IcdfNotificationManagerOuterClass$IcdfPerson.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).setPerson((IcdfNotificationManagerOuterClass$IcdfPerson) builder.build());
            return this;
        }

        public Builder setConversationTitle(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).setConversationTitle(stringValue);
            return this;
        }

        public Builder setPerson(IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$MessagingStyleState) this.instance).setPerson(icdfNotificationManagerOuterClass$IcdfPerson);
            return this;
        }
    }
}
