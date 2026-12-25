package com.oplus.systemui.statusbar.notification.icdf;

import com.google.protobuf.BytesValue;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ProgressState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerOuterClass$ContractedChild extends GeneratedMessageLite implements IcdfNotificationManagerOuterClass$ContractedChildOrBuilder {
    public static final int CONTRACTEDCONTENT_FIELD_NUMBER = 2;
    public static final int CONTRACTEDTITLE_FIELD_NUMBER = 1;
    private static final IcdfNotificationManagerOuterClass$ContractedChild DEFAULT_INSTANCE;
    public static final int LARGEICON_FIELD_NUMBER = 3;
    private static volatile Parser<IcdfNotificationManagerOuterClass$ContractedChild> PARSER = null;
    public static final int PROGRESS_FIELD_NUMBER = 4;
    private int bitField0_;
    private StringValue contractedContent_;
    private StringValue contractedTitle_;
    private BytesValue largeIcon_;
    private IcdfNotificationManagerOuterClass$ProgressState progress_;

    static {
        IcdfNotificationManagerOuterClass$ContractedChild icdfNotificationManagerOuterClass$ContractedChild = new IcdfNotificationManagerOuterClass$ContractedChild();
        DEFAULT_INSTANCE = icdfNotificationManagerOuterClass$ContractedChild;
        GeneratedMessageLite.registerDefaultInstance(IcdfNotificationManagerOuterClass$ContractedChild.class, icdfNotificationManagerOuterClass$ContractedChild);
    }

    public static IcdfNotificationManagerOuterClass$ContractedChild getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContractedContent(StringValue stringValue) {
        stringValue.getClass();
        this.contractedContent_ = stringValue;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContractedTitle(StringValue stringValue) {
        stringValue.getClass();
        this.contractedTitle_ = stringValue;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLargeIcon(BytesValue bytesValue) {
        bytesValue.getClass();
        this.largeIcon_ = bytesValue;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress(IcdfNotificationManagerOuterClass$ProgressState icdfNotificationManagerOuterClass$ProgressState) {
        icdfNotificationManagerOuterClass$ProgressState.getClass();
        this.progress_ = icdfNotificationManagerOuterClass$ProgressState;
        this.bitField0_ |= 8;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (IcdfNotificationManagerOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new IcdfNotificationManagerOuterClass$ContractedChild();
            case 2:
                return new Builder(DEFAULT_INSTANCE);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "contractedTitle_", "contractedContent_", "largeIcon_", "progress_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<IcdfNotificationManagerOuterClass$ContractedChild> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (IcdfNotificationManagerOuterClass$ContractedChild.class) {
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

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
    public StringValue getContractedContent() {
        StringValue stringValue = this.contractedContent_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
    public StringValue getContractedTitle() {
        StringValue stringValue = this.contractedTitle_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
    public BytesValue getLargeIcon() {
        BytesValue bytesValue = this.largeIcon_;
        return bytesValue == null ? BytesValue.getDefaultInstance() : bytesValue;
    }

    @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
    public IcdfNotificationManagerOuterClass$ProgressState getProgress() {
        IcdfNotificationManagerOuterClass$ProgressState icdfNotificationManagerOuterClass$ProgressState = this.progress_;
        return icdfNotificationManagerOuterClass$ProgressState == null ? IcdfNotificationManagerOuterClass$ProgressState.getDefaultInstance() : icdfNotificationManagerOuterClass$ProgressState;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder implements IcdfNotificationManagerOuterClass$ContractedChildOrBuilder {
        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
        public StringValue getContractedContent() {
            return ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).getContractedContent();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
        public StringValue getContractedTitle() {
            return ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).getContractedTitle();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
        public BytesValue getLargeIcon() {
            return ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).getLargeIcon();
        }

        @Override // com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$ContractedChildOrBuilder
        public IcdfNotificationManagerOuterClass$ProgressState getProgress() {
            return ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).getProgress();
        }

        public Builder setContractedContent(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setContractedContent(builder.build());
            return this;
        }

        public Builder setContractedTitle(StringValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setContractedTitle(builder.build());
            return this;
        }

        public Builder setLargeIcon(BytesValue.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setLargeIcon(builder.build());
            return this;
        }

        public Builder setProgress(IcdfNotificationManagerOuterClass$ProgressState.Builder builder) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setProgress((IcdfNotificationManagerOuterClass$ProgressState) builder.build());
            return this;
        }

        public Builder setContractedContent(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setContractedContent(stringValue);
            return this;
        }

        public Builder setContractedTitle(StringValue stringValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setContractedTitle(stringValue);
            return this;
        }

        public Builder setLargeIcon(BytesValue bytesValue) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setLargeIcon(bytesValue);
            return this;
        }

        public Builder setProgress(IcdfNotificationManagerOuterClass$ProgressState icdfNotificationManagerOuterClass$ProgressState) {
            copyOnWrite();
            ((IcdfNotificationManagerOuterClass$ContractedChild) this.instance).setProgress(icdfNotificationManagerOuterClass$ProgressState);
            return this;
        }
    }
}
