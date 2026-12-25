package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Int32Value;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$ReplyMsg extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder {
    public static final int ACTIONID_FIELD_NUMBER = 3;
    private static final IcdfNotificationManagerOuterClass$ReplyMsg DEFAULT_INSTANCE;
    public static final int NOTIFICATIONKEY_FIELD_NUMBER = 1;
    private static volatile Parser<IcdfNotificationManagerOuterClass$ReplyMsg> PARSER = null;
    public static final int REPLYTEXT_FIELD_NUMBER = 2;
    private Int32Value actionId_;
    private int bitField0_;
    private StringValue notificationKey_;
    private StringValue replyText_;

    static {
        IcdfNotificationManagerOuterClass$ReplyMsg icdfNotificationManagerOuterClass$ReplyMsg = new IcdfNotificationManagerOuterClass$ReplyMsg();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$ReplyMsg;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$ReplyMsg.class, icdfNotificationManagerOuterClass$ReplyMsg);
    }

    public static IcdfNotificationManagerOuterClass$ReplyMsg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionId(Int32Value int32Value) {
        int32Value.getClass();
        this.actionId_ = int32Value;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNotificationKey(StringValue stringValue) {
        stringValue.getClass();
        this.notificationKey_ = stringValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReplyText(StringValue stringValue) {
        stringValue.getClass();
        this.replyText_ = stringValue;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$ReplyMsg();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "notificationKey_", "replyText_", "actionId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$ReplyMsg> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$ReplyMsg.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
    public Int32Value getActionId() {
        Int32Value int32Value = this.actionId_;
        return int32Value == null ? Int32Value.getDefaultInstance() : int32Value;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
    public StringValue getNotificationKey() {
        StringValue stringValue = this.notificationKey_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
    public StringValue getReplyText() {
        StringValue stringValue = this.replyText_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
        public Int32Value getActionId() {
            return ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).getActionId();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
        public StringValue getNotificationKey() {
            return ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).getNotificationKey();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ReplyMsgOrBuilder
        public StringValue getReplyText() {
            return ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).getReplyText();
        }

        public Builder setActionId(Int32Value.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setActionId(builder.build());
            return this;
        }

        public Builder setNotificationKey(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setNotificationKey(builder.build());
            return this;
        }

        public Builder setReplyText(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setReplyText(builder.build());
            return this;
        }

        public Builder setActionId(Int32Value int32Value) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setActionId(int32Value);
            return this;
        }

        public Builder setNotificationKey(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setNotificationKey(stringValue);
            return this;
        }

        public Builder setReplyText(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ReplyMsg) this.instance).setReplyText(stringValue);
            return this;
        }
    }
}
