package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.google.protobuf.StringValueOrBuilder;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$BigPictureStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$BigTextStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$InboxStyleState;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$MessagingStyleState;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$ExpandedChild extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder {
    public static final int ACTIONS_FIELD_NUMBER = 1;
    public static final int BIGPICTURESTYLESTATE_FIELD_NUMBER = 4;
    public static final int BIGTEXTSTYLESTATE_FIELD_NUMBER = 5;
    private static final IcdfNotificationManagerOuterClass$ExpandedChild DEFAULT_INSTANCE;
    public static final int INBOXSTYLESTATE_FIELD_NUMBER = 6;
    public static final int MESSAGINGSTYLESTATE_FIELD_NUMBER = 7;
    public static final int NOTIFICATIONSTYLE_FIELD_NUMBER = 3;
    private static volatile Parser<IcdfNotificationManagerOuterClass$ExpandedChild> PARSER = null;
    public static final int REPLYCONTENT_FIELD_NUMBER = 2;
    private IcdfNotificationManagerOuterClass$BigPictureStyleState bigPictureStyleState_;
    private IcdfNotificationManagerOuterClass$BigTextStyleState bigTextStyleState_;
    private int bitField0_;
    private IcdfNotificationManagerOuterClass$InboxStyleState inboxStyleState_;
    private IcdfNotificationManagerOuterClass$MessagingStyleState messagingStyleState_;
    private int notificationStyle_;
    private Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfAction> actions_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<StringValue> replyContent_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: -$$Nest$maddActions, reason: not valid java name */
    public static void m10506$$Nest$maddActions(IcdfNotificationManagerOuterClass$ExpandedChild icdfNotificationManagerOuterClass$ExpandedChild, IcdfNotificationManagerOuterClass$IcdfAction icdfNotificationManagerOuterClass$IcdfAction) {
        icdfNotificationManagerOuterClass$ExpandedChild.getClass();
        icdfNotificationManagerOuterClass$IcdfAction.getClass();
        Internal.ProtobufList<IcdfNotificationManagerOuterClass$IcdfAction> protobufList = icdfNotificationManagerOuterClass$ExpandedChild.actions_;
        if (!protobufList.isModifiable()) {
            icdfNotificationManagerOuterClass$ExpandedChild.actions_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        icdfNotificationManagerOuterClass$ExpandedChild.actions_.add(icdfNotificationManagerOuterClass$IcdfAction);
    }

    /* renamed from: -$$Nest$maddReplyContent, reason: not valid java name */
    public static void m10507$$Nest$maddReplyContent(IcdfNotificationManagerOuterClass$ExpandedChild icdfNotificationManagerOuterClass$ExpandedChild, StringValue stringValue) {
        icdfNotificationManagerOuterClass$ExpandedChild.getClass();
        stringValue.getClass();
        Internal.ProtobufList<StringValue> protobufList = icdfNotificationManagerOuterClass$ExpandedChild.replyContent_;
        if (!protobufList.isModifiable()) {
            icdfNotificationManagerOuterClass$ExpandedChild.replyContent_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
        icdfNotificationManagerOuterClass$ExpandedChild.replyContent_.add(stringValue);
    }

    static {
        IcdfNotificationManagerOuterClass$ExpandedChild icdfNotificationManagerOuterClass$ExpandedChild = new IcdfNotificationManagerOuterClass$ExpandedChild();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$ExpandedChild;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$ExpandedChild.class, icdfNotificationManagerOuterClass$ExpandedChild);
    }

    public static IcdfNotificationManagerOuterClass$ExpandedChild getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigPictureStyleState(IcdfNotificationManagerOuterClass$BigPictureStyleState icdfNotificationManagerOuterClass$BigPictureStyleState) {
        icdfNotificationManagerOuterClass$BigPictureStyleState.getClass();
        this.bigPictureStyleState_ = icdfNotificationManagerOuterClass$BigPictureStyleState;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBigTextStyleState(IcdfNotificationManagerOuterClass$BigTextStyleState icdfNotificationManagerOuterClass$BigTextStyleState) {
        icdfNotificationManagerOuterClass$BigTextStyleState.getClass();
        this.bigTextStyleState_ = icdfNotificationManagerOuterClass$BigTextStyleState;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInboxStyleState(IcdfNotificationManagerOuterClass$InboxStyleState icdfNotificationManagerOuterClass$InboxStyleState) {
        icdfNotificationManagerOuterClass$InboxStyleState.getClass();
        this.inboxStyleState_ = icdfNotificationManagerOuterClass$InboxStyleState;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessagingStyleState(IcdfNotificationManagerOuterClass$MessagingStyleState icdfNotificationManagerOuterClass$MessagingStyleState) {
        icdfNotificationManagerOuterClass$MessagingStyleState.getClass();
        this.messagingStyleState_ = icdfNotificationManagerOuterClass$MessagingStyleState;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNotificationStyle(IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle) {
        this.notificationStyle_ = icdfNotificationManagerOuterClass$NotificationStyle.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNotificationStyleValue(int i) {
        this.notificationStyle_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$ExpandedChild();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003\f\u0004ဉ\u0000\u0005ဉ\u0001\u0006ဉ\u0002\u0007ဉ\u0003", new Object[]{"bitField0_", "actions_", IcdfNotificationManagerOuterClass$IcdfAction.class, "replyContent_", StringValue.class, "notificationStyle_", "bigPictureStyleState_", "bigTextStyleState_", "inboxStyleState_", "messagingStyleState_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$ExpandedChild> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$ExpandedChild.class) {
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

    public final IcdfNotificationManagerOuterClass$IcdfAction getActions(int i) {
        return this.actions_.get(i);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public int getActionsCount() {
        return this.actions_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public List<IcdfNotificationManagerOuterClass$IcdfAction> getActionsList() {
        return this.actions_;
    }

    public List<? extends IcdfNotificationManagerOuterClass$IcdfActionOrBuilder> getActionsOrBuilderList() {
        return this.actions_;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public IcdfNotificationManagerOuterClass$BigPictureStyleState getBigPictureStyleState() {
        IcdfNotificationManagerOuterClass$BigPictureStyleState icdfNotificationManagerOuterClass$BigPictureStyleState = this.bigPictureStyleState_;
        return icdfNotificationManagerOuterClass$BigPictureStyleState == null ? IcdfNotificationManagerOuterClass$BigPictureStyleState.getDefaultInstance() : icdfNotificationManagerOuterClass$BigPictureStyleState;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public IcdfNotificationManagerOuterClass$BigTextStyleState getBigTextStyleState() {
        IcdfNotificationManagerOuterClass$BigTextStyleState icdfNotificationManagerOuterClass$BigTextStyleState = this.bigTextStyleState_;
        return icdfNotificationManagerOuterClass$BigTextStyleState == null ? IcdfNotificationManagerOuterClass$BigTextStyleState.getDefaultInstance() : icdfNotificationManagerOuterClass$BigTextStyleState;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public IcdfNotificationManagerOuterClass$InboxStyleState getInboxStyleState() {
        IcdfNotificationManagerOuterClass$InboxStyleState icdfNotificationManagerOuterClass$InboxStyleState = this.inboxStyleState_;
        return icdfNotificationManagerOuterClass$InboxStyleState == null ? IcdfNotificationManagerOuterClass$InboxStyleState.getDefaultInstance() : icdfNotificationManagerOuterClass$InboxStyleState;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public IcdfNotificationManagerOuterClass$MessagingStyleState getMessagingStyleState() {
        IcdfNotificationManagerOuterClass$MessagingStyleState icdfNotificationManagerOuterClass$MessagingStyleState = this.messagingStyleState_;
        return icdfNotificationManagerOuterClass$MessagingStyleState == null ? IcdfNotificationManagerOuterClass$MessagingStyleState.getDefaultInstance() : icdfNotificationManagerOuterClass$MessagingStyleState;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public IcdfNotificationManagerOuterClass$NotificationStyle getNotificationStyle() {
        IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle;
        switch (this.notificationStyle_) {
            case 0:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.DEFAULT;
                break;
            case 1:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.BIG_PICTURE_STYLE;
                break;
            case 2:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.BIG_TEXT_STYLE;
                break;
            case 3:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.INBOX_STYLE;
                break;
            case 4:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.MEDIA_STYLE;
                break;
            case 5:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.MESSAGING_STYLE;
                break;
            case 6:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.DECORATED_CUSTOM_VIEW_STYLE;
                break;
            case 7:
                icdfNotificationManagerOuterClass$NotificationStyle = IcdfNotificationManagerOuterClass$NotificationStyle.CUSTOM_VIEW_STYLE;
                break;
            default:
                icdfNotificationManagerOuterClass$NotificationStyle = null;
                break;
        }
        return icdfNotificationManagerOuterClass$NotificationStyle == null ? IcdfNotificationManagerOuterClass$NotificationStyle.UNRECOGNIZED : icdfNotificationManagerOuterClass$NotificationStyle;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public int getNotificationStyleValue() {
        return this.notificationStyle_;
    }

    public final StringValue getReplyContent(int i) {
        return this.replyContent_.get(i);
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public int getReplyContentCount() {
        return this.replyContent_.size();
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
    public List<StringValue> getReplyContentList() {
        return this.replyContent_;
    }

    public List<? extends StringValueOrBuilder> getReplyContentOrBuilderList() {
        return this.replyContent_;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder {
        public final void addActions(IcdfNotificationManagerOuterClass$IcdfAction icdfNotificationManagerOuterClass$IcdfAction) {
            copyOnWrite();
            IcdfNotificationManagerOuterClass$ExpandedChild.m10506$$Nest$maddActions((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance, icdfNotificationManagerOuterClass$IcdfAction);
        }

        public final void addReplyContent(StringValue stringValue) {
            copyOnWrite();
            IcdfNotificationManagerOuterClass$ExpandedChild.m10507$$Nest$maddReplyContent((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance, stringValue);
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public int getActionsCount() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getActionsCount();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public List<IcdfNotificationManagerOuterClass$IcdfAction> getActionsList() {
            return Collections.unmodifiableList(((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getActionsList());
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public IcdfNotificationManagerOuterClass$BigPictureStyleState getBigPictureStyleState() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getBigPictureStyleState();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public IcdfNotificationManagerOuterClass$BigTextStyleState getBigTextStyleState() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getBigTextStyleState();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public IcdfNotificationManagerOuterClass$InboxStyleState getInboxStyleState() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getInboxStyleState();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public IcdfNotificationManagerOuterClass$MessagingStyleState getMessagingStyleState() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getMessagingStyleState();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public IcdfNotificationManagerOuterClass$NotificationStyle getNotificationStyle() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getNotificationStyle();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public int getNotificationStyleValue() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getNotificationStyleValue();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public int getReplyContentCount() {
            return ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getReplyContentCount();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ExpandedChildOrBuilder
        public List<StringValue> getReplyContentList() {
            return Collections.unmodifiableList(((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).getReplyContentList());
        }

        public Builder setBigPictureStyleState(IcdfNotificationManagerOuterClass$BigPictureStyleState.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setBigPictureStyleState((IcdfNotificationManagerOuterClass$BigPictureStyleState) builder.build());
            return this;
        }

        public Builder setBigTextStyleState(IcdfNotificationManagerOuterClass$BigTextStyleState.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setBigTextStyleState((IcdfNotificationManagerOuterClass$BigTextStyleState) builder.build());
            return this;
        }

        public Builder setInboxStyleState(IcdfNotificationManagerOuterClass$InboxStyleState.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setInboxStyleState((IcdfNotificationManagerOuterClass$InboxStyleState) builder.build());
            return this;
        }

        public Builder setMessagingStyleState(IcdfNotificationManagerOuterClass$MessagingStyleState.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setMessagingStyleState((IcdfNotificationManagerOuterClass$MessagingStyleState) builder.build());
            return this;
        }

        public Builder setNotificationStyle(IcdfNotificationManagerOuterClass$NotificationStyle icdfNotificationManagerOuterClass$NotificationStyle) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setNotificationStyle(icdfNotificationManagerOuterClass$NotificationStyle);
            return this;
        }

        public Builder setNotificationStyleValue(int i) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setNotificationStyleValue(i);
            return this;
        }

        public Builder setBigPictureStyleState(IcdfNotificationManagerOuterClass$BigPictureStyleState icdfNotificationManagerOuterClass$BigPictureStyleState) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setBigPictureStyleState(icdfNotificationManagerOuterClass$BigPictureStyleState);
            return this;
        }

        public Builder setBigTextStyleState(IcdfNotificationManagerOuterClass$BigTextStyleState icdfNotificationManagerOuterClass$BigTextStyleState) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setBigTextStyleState(icdfNotificationManagerOuterClass$BigTextStyleState);
            return this;
        }

        public Builder setInboxStyleState(IcdfNotificationManagerOuterClass$InboxStyleState icdfNotificationManagerOuterClass$InboxStyleState) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setInboxStyleState(icdfNotificationManagerOuterClass$InboxStyleState);
            return this;
        }

        public Builder setMessagingStyleState(IcdfNotificationManagerOuterClass$MessagingStyleState icdfNotificationManagerOuterClass$MessagingStyleState) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ExpandedChild) this.instance).setMessagingStyleState(icdfNotificationManagerOuterClass$MessagingStyleState);
            return this;
        }
    }
}
