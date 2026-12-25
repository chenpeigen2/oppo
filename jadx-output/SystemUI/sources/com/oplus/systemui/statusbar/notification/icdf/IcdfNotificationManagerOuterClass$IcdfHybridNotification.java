package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$IcdfHybridNotification extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder {
    private static final IcdfNotificationManagerOuterClass$IcdfHybridNotification DEFAULT_INSTANCE;
    private static volatile Parser<IcdfNotificationManagerOuterClass$IcdfHybridNotification> PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 2;
    public static final int TITLE_FIELD_NUMBER = 1;
    private int bitField0_;
    private StringValue text_;
    private StringValue title_;

    static {
        IcdfNotificationManagerOuterClass$IcdfHybridNotification icdfNotificationManagerOuterClass$IcdfHybridNotification = new IcdfNotificationManagerOuterClass$IcdfHybridNotification();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$IcdfHybridNotification;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$IcdfHybridNotification.class, icdfNotificationManagerOuterClass$IcdfHybridNotification);
    }

    public static IcdfNotificationManagerOuterClass$IcdfHybridNotification getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(StringValue stringValue) {
        stringValue.getClass();
        this.text_ = stringValue;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTitle(StringValue stringValue) {
        stringValue.getClass();
        this.title_ = stringValue;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$IcdfHybridNotification();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "title_", "text_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$IcdfHybridNotification> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$IcdfHybridNotification.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder
    public StringValue getText() {
        StringValue stringValue = this.text_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder
    public StringValue getTitle() {
        StringValue stringValue = this.title_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder
        public StringValue getText() {
            return ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).getText();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfHybridNotificationOrBuilder
        public StringValue getTitle() {
            return ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).getTitle();
        }

        public Builder setText(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).setText(builder.build());
            return this;
        }

        public Builder setTitle(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).setTitle(builder.build());
            return this;
        }

        public Builder setText(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).setText(stringValue);
            return this;
        }

        public Builder setTitle(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfHybridNotification) this.instance).setTitle(stringValue);
            return this;
        }
    }
}
