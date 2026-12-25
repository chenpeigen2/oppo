package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.BytesValue;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$IcdfMessagingMessage extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder {
    private static final IcdfNotificationManagerOuterClass$IcdfMessagingMessage DEFAULT_INSTANCE;
    public static final int DRAWABLE_FIELD_NUMBER = 2;
    private static volatile Parser<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    private int bitField0_;
    private BytesValue drawable_;
    private StringValue text_;

    static {
        IcdfNotificationManagerOuterClass$IcdfMessagingMessage icdfNotificationManagerOuterClass$IcdfMessagingMessage = new IcdfNotificationManagerOuterClass$IcdfMessagingMessage();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$IcdfMessagingMessage;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$IcdfMessagingMessage.class, icdfNotificationManagerOuterClass$IcdfMessagingMessage);
    }

    public static IcdfNotificationManagerOuterClass$IcdfMessagingMessage getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawable(BytesValue bytesValue) {
        bytesValue.getClass();
        this.drawable_ = bytesValue;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(StringValue stringValue) {
        stringValue.getClass();
        this.text_ = stringValue;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$IcdfMessagingMessage();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "text_", "drawable_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$IcdfMessagingMessage> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$IcdfMessagingMessage.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder
    public BytesValue getDrawable() {
        BytesValue bytesValue = this.drawable_;
        return bytesValue == null ? BytesValue.getDefaultInstance() : bytesValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder
    public StringValue getText() {
        StringValue stringValue = this.text_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder
        public BytesValue getDrawable() {
            return ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).getDrawable();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessagingMessageOrBuilder
        public StringValue getText() {
            return ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).getText();
        }

        public Builder setDrawable(BytesValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).setDrawable(builder.build());
            return this;
        }

        public Builder setText(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).setText(builder.build());
            return this;
        }

        public Builder setDrawable(BytesValue bytesValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).setDrawable(bytesValue);
            return this;
        }

        public Builder setText(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfMessagingMessage) this.instance).setText(stringValue);
            return this;
        }
    }
}
