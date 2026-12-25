package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.BytesValue;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$IcdfPerson extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder {
    private static final IcdfNotificationManagerOuterClass$IcdfPerson DEFAULT_INSTANCE;
    public static final int ICON_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<IcdfNotificationManagerOuterClass$IcdfPerson> PARSER;
    private int bitField0_;
    private BytesValue icon_;
    private StringValue name_;

    static {
        IcdfNotificationManagerOuterClass$IcdfPerson icdfNotificationManagerOuterClass$IcdfPerson = new IcdfNotificationManagerOuterClass$IcdfPerson();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$IcdfPerson;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$IcdfPerson.class, icdfNotificationManagerOuterClass$IcdfPerson);
    }

    public static IcdfNotificationManagerOuterClass$IcdfPerson getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIcon(BytesValue bytesValue) {
        bytesValue.getClass();
        this.icon_ = bytesValue;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(StringValue stringValue) {
        stringValue.getClass();
        this.name_ = stringValue;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$IcdfPerson();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "name_", "icon_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$IcdfPerson> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$IcdfPerson.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder
    public BytesValue getIcon() {
        BytesValue bytesValue = this.icon_;
        return bytesValue == null ? BytesValue.getDefaultInstance() : bytesValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder
    public StringValue getName() {
        StringValue stringValue = this.name_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder
        public BytesValue getIcon() {
            return ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).getIcon();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfPersonOrBuilder
        public StringValue getName() {
            return ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).getName();
        }

        public Builder setIcon(BytesValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).setIcon(builder.build());
            return this;
        }

        public Builder setName(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).setName(builder.build());
            return this;
        }

        public Builder setIcon(BytesValue bytesValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).setIcon(bytesValue);
            return this;
        }

        public Builder setName(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$IcdfPerson) this.instance).setName(stringValue);
            return this;
        }
    }
}
