package com.android.wm.shell.desktopmode.education.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowingEducationProto extends GeneratedMessageLite<WindowingEducationProto, Builder> implements WindowingEducationProtoOrBuilder {
    public static final int APP_HANDLE_EDUCATION_FIELD_NUMBER = 3;
    public static final int APP_HANDLE_HINT_USED_TIMESTAMP_MILLIS_FIELD_NUMBER = 6;
    public static final int APP_HANDLE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 5;
    public static final int APP_TO_WEB_EDUCATION_FIELD_NUMBER = 4;
    private static final WindowingEducationProto DEFAULT_INSTANCE;
    public static final int EDUCATION_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 1;
    public static final int ENTER_DESKTOP_MODE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 7;
    public static final int EXIT_DESKTOP_MODE_HINT_VIEWED_TIMESTAMP_MILLIS_FIELD_NUMBER = 8;
    public static final int FEATURE_USED_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
    private static volatile Parser<WindowingEducationProto> PARSER;
    private long appHandleHintUsedTimestampMillis_;
    private long appHandleHintViewedTimestampMillis_;
    private int bitField0_;
    private int educationDataCase_ = 0;
    private Object educationData_;
    private long educationViewedTimestampMillis_;
    private long enterDesktopModeHintViewedTimestampMillis_;
    private long exitDesktopModeHintViewedTimestampMillis_;
    private long featureUsedTimestampMillis_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.education.data.WindowingEducationProto$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface AppHandleEducationOrBuilder extends MessageLiteOrBuilder {
        boolean containsAppUsageStats(String str);

        @Deprecated
        Map<String, Integer> getAppUsageStats();

        int getAppUsageStatsCount();

        long getAppUsageStatsLastUpdateTimestampMillis();

        Map<String, Integer> getAppUsageStatsMap();

        int getAppUsageStatsOrDefault(String str, int i);

        int getAppUsageStatsOrThrow(String str);

        boolean hasAppUsageStatsLastUpdateTimestampMillis();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface AppToWebEducationOrBuilder extends MessageLiteOrBuilder {
        long getEducationShownCount();

        boolean hasEducationShownCount();
    }

    static {
        WindowingEducationProto windowingEducationProto = new WindowingEducationProto();
        DEFAULT_INSTANCE = windowingEducationProto;
        GeneratedMessageLite.registerDefaultInstance(WindowingEducationProto.class, windowingEducationProto);
    }

    private WindowingEducationProto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppHandleEducation() {
        if (this.educationDataCase_ == 3) {
            this.educationDataCase_ = 0;
            this.educationData_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppHandleHintUsedTimestampMillis() {
        this.bitField0_ &= -9;
        this.appHandleHintUsedTimestampMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppHandleHintViewedTimestampMillis() {
        this.bitField0_ &= -5;
        this.appHandleHintViewedTimestampMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAppToWebEducation() {
        if (this.educationDataCase_ == 4) {
            this.educationDataCase_ = 0;
            this.educationData_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEducationData() {
        this.educationDataCase_ = 0;
        this.educationData_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEducationViewedTimestampMillis() {
        this.bitField0_ &= -2;
        this.educationViewedTimestampMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnterDesktopModeHintViewedTimestampMillis() {
        this.bitField0_ &= -17;
        this.enterDesktopModeHintViewedTimestampMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExitDesktopModeHintViewedTimestampMillis() {
        this.bitField0_ &= -33;
        this.exitDesktopModeHintViewedTimestampMillis_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFeatureUsedTimestampMillis() {
        this.bitField0_ &= -3;
        this.featureUsedTimestampMillis_ = 0L;
    }

    public static WindowingEducationProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAppHandleEducation(AppHandleEducation appHandleEducation) {
        appHandleEducation.getClass();
        if (this.educationDataCase_ != 3 || this.educationData_ == AppHandleEducation.getDefaultInstance()) {
            this.educationData_ = appHandleEducation;
        } else {
            this.educationData_ = AppHandleEducation.newBuilder((AppHandleEducation) this.educationData_).mergeFrom((AppHandleEducation.Builder) appHandleEducation).buildPartial();
        }
        this.educationDataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAppToWebEducation(AppToWebEducation appToWebEducation) {
        appToWebEducation.getClass();
        if (this.educationDataCase_ != 4 || this.educationData_ == AppToWebEducation.getDefaultInstance()) {
            this.educationData_ = appToWebEducation;
        } else {
            this.educationData_ = AppToWebEducation.newBuilder((AppToWebEducation) this.educationData_).mergeFrom((AppToWebEducation.Builder) appToWebEducation).buildPartial();
        }
        this.educationDataCase_ = 4;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static WindowingEducationProto parseDelimitedFrom(InputStream inputStream) {
        return (WindowingEducationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WindowingEducationProto parseFrom(ByteBuffer byteBuffer) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WindowingEducationProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppHandleEducation(AppHandleEducation appHandleEducation) {
        appHandleEducation.getClass();
        this.educationData_ = appHandleEducation;
        this.educationDataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppHandleHintUsedTimestampMillis(long j) {
        this.bitField0_ |= 8;
        this.appHandleHintUsedTimestampMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppHandleHintViewedTimestampMillis(long j) {
        this.bitField0_ |= 4;
        this.appHandleHintViewedTimestampMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAppToWebEducation(AppToWebEducation appToWebEducation) {
        appToWebEducation.getClass();
        this.educationData_ = appToWebEducation;
        this.educationDataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEducationViewedTimestampMillis(long j) {
        this.bitField0_ |= 1;
        this.educationViewedTimestampMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnterDesktopModeHintViewedTimestampMillis(long j) {
        this.bitField0_ |= 16;
        this.enterDesktopModeHintViewedTimestampMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExitDesktopModeHintViewedTimestampMillis(long j) {
        this.bitField0_ |= 32;
        this.exitDesktopModeHintViewedTimestampMillis_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFeatureUsedTimestampMillis(long j) {
        this.bitField0_ |= 2;
        this.featureUsedTimestampMillis_ = j;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new WindowingEducationProto();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003<\u0000\u0004<\u0000\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0004\bဂ\u0005", new Object[]{"educationData_", "educationDataCase_", "bitField0_", "educationViewedTimestampMillis_", "featureUsedTimestampMillis_", AppHandleEducation.class, AppToWebEducation.class, "appHandleHintViewedTimestampMillis_", "appHandleHintUsedTimestampMillis_", "enterDesktopModeHintViewedTimestampMillis_", "exitDesktopModeHintViewedTimestampMillis_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WindowingEducationProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WindowingEducationProto.class) {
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

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public AppHandleEducation getAppHandleEducation() {
        return this.educationDataCase_ == 3 ? (AppHandleEducation) this.educationData_ : AppHandleEducation.getDefaultInstance();
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public long getAppHandleHintUsedTimestampMillis() {
        return this.appHandleHintUsedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public long getAppHandleHintViewedTimestampMillis() {
        return this.appHandleHintViewedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public AppToWebEducation getAppToWebEducation() {
        return this.educationDataCase_ == 4 ? (AppToWebEducation) this.educationData_ : AppToWebEducation.getDefaultInstance();
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public EducationDataCase getEducationDataCase() {
        return EducationDataCase.forNumber(this.educationDataCase_);
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    @Deprecated
    public long getEducationViewedTimestampMillis() {
        return this.educationViewedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public long getEnterDesktopModeHintViewedTimestampMillis() {
        return this.enterDesktopModeHintViewedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public long getExitDesktopModeHintViewedTimestampMillis() {
        return this.exitDesktopModeHintViewedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    @Deprecated
    public long getFeatureUsedTimestampMillis() {
        return this.featureUsedTimestampMillis_;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasAppHandleEducation() {
        return this.educationDataCase_ == 3;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasAppHandleHintUsedTimestampMillis() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasAppHandleHintViewedTimestampMillis() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasAppToWebEducation() {
        return this.educationDataCase_ == 4;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    @Deprecated
    public boolean hasEducationViewedTimestampMillis() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasEnterDesktopModeHintViewedTimestampMillis() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    public boolean hasExitDesktopModeHintViewedTimestampMillis() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
    @Deprecated
    public boolean hasFeatureUsedTimestampMillis() {
        return (this.bitField0_ & 2) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AppHandleEducation extends GeneratedMessageLite<AppHandleEducation, Builder> implements AppHandleEducationOrBuilder {
        public static final int APP_USAGE_STATS_FIELD_NUMBER = 1;
        public static final int APP_USAGE_STATS_LAST_UPDATE_TIMESTAMP_MILLIS_FIELD_NUMBER = 2;
        private static final AppHandleEducation DEFAULT_INSTANCE;
        private static volatile Parser<AppHandleEducation> PARSER;
        private long appUsageStatsLastUpdateTimestampMillis_;
        private MapFieldLite<String, Integer> appUsageStats_ = MapFieldLite.emptyMapField();
        private int bitField0_;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class AppUsageStatsDefaultEntryHolder {
            static final MapEntryLite<String, Integer> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT32, 0);

            private AppUsageStatsDefaultEntryHolder() {
            }
        }

        static {
            AppHandleEducation appHandleEducation = new AppHandleEducation();
            DEFAULT_INSTANCE = appHandleEducation;
            GeneratedMessageLite.registerDefaultInstance(AppHandleEducation.class, appHandleEducation);
        }

        private AppHandleEducation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAppUsageStatsLastUpdateTimestampMillis() {
            this.bitField0_ &= -2;
            this.appUsageStatsLastUpdateTimestampMillis_ = 0L;
        }

        public static AppHandleEducation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, Integer> getMutableAppUsageStatsMap() {
            return internalGetMutableAppUsageStats();
        }

        private MapFieldLite<String, Integer> internalGetAppUsageStats() {
            return this.appUsageStats_;
        }

        private MapFieldLite<String, Integer> internalGetMutableAppUsageStats() {
            if (!this.appUsageStats_.isMutable()) {
                this.appUsageStats_ = this.appUsageStats_.mutableCopy();
            }
            return this.appUsageStats_;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static AppHandleEducation parseDelimitedFrom(InputStream inputStream) {
            return (AppHandleEducation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppHandleEducation parseFrom(ByteBuffer byteBuffer) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AppHandleEducation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAppUsageStatsLastUpdateTimestampMillis(long j) {
            this.bitField0_ |= 1;
            this.appUsageStatsLastUpdateTimestampMillis_ = j;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public boolean containsAppUsageStats(String str) {
            str.getClass();
            return internalGetAppUsageStats().containsKey(str);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new AppHandleEducation();
                case 2:
                    return new Builder(0);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u00012\u0002ဂ\u0000", new Object[]{"bitField0_", "appUsageStats_", AppUsageStatsDefaultEntryHolder.defaultEntry, "appUsageStatsLastUpdateTimestampMillis_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AppHandleEducation> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppHandleEducation.class) {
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

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        @Deprecated
        public Map<String, Integer> getAppUsageStats() {
            return getAppUsageStatsMap();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public int getAppUsageStatsCount() {
            return internalGetAppUsageStats().size();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public long getAppUsageStatsLastUpdateTimestampMillis() {
            return this.appUsageStatsLastUpdateTimestampMillis_;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public Map<String, Integer> getAppUsageStatsMap() {
            return Collections.unmodifiableMap(internalGetAppUsageStats());
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public int getAppUsageStatsOrDefault(String str, int i) {
            str.getClass();
            Integer num = internalGetAppUsageStats().get(str);
            return num != null ? num.intValue() : i;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public int getAppUsageStatsOrThrow(String str) {
            str.getClass();
            Integer num = internalGetAppUsageStats().get(str);
            if (num != null) {
                return num.intValue();
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return 0;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
        public boolean hasAppUsageStatsLastUpdateTimestampMillis() {
            return (this.bitField0_ & 1) != 0;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder extends GeneratedMessageLite.Builder<AppHandleEducation, Builder> implements AppHandleEducationOrBuilder {
            private Builder() {
                super(AppHandleEducation.DEFAULT_INSTANCE);
            }

            public Builder clearAppUsageStats() {
                copyOnWrite();
                ((AppHandleEducation) this.instance).getMutableAppUsageStatsMap().clear();
                return this;
            }

            public Builder clearAppUsageStatsLastUpdateTimestampMillis() {
                copyOnWrite();
                ((AppHandleEducation) this.instance).clearAppUsageStatsLastUpdateTimestampMillis();
                return this;
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public boolean containsAppUsageStats(String str) {
                str.getClass();
                return ((AppHandleEducation) this.instance).getAppUsageStatsMap().containsKey(str);
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            @Deprecated
            public Map<String, Integer> getAppUsageStats() {
                return getAppUsageStatsMap();
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public int getAppUsageStatsCount() {
                return ((AppHandleEducation) this.instance).getAppUsageStatsMap().size();
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public long getAppUsageStatsLastUpdateTimestampMillis() {
                return ((AppHandleEducation) this.instance).getAppUsageStatsLastUpdateTimestampMillis();
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public Map<String, Integer> getAppUsageStatsMap() {
                return Collections.unmodifiableMap(((AppHandleEducation) this.instance).getAppUsageStatsMap());
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public int getAppUsageStatsOrDefault(String str, int i) {
                str.getClass();
                Map<String, Integer> appUsageStatsMap = ((AppHandleEducation) this.instance).getAppUsageStatsMap();
                return appUsageStatsMap.containsKey(str) ? appUsageStatsMap.get(str).intValue() : i;
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public int getAppUsageStatsOrThrow(String str) {
                str.getClass();
                Map<String, Integer> appUsageStatsMap = ((AppHandleEducation) this.instance).getAppUsageStatsMap();
                if (appUsageStatsMap.containsKey(str)) {
                    return appUsageStatsMap.get(str).intValue();
                }
                Path$$ExternalSyntheticBUOutline0.m$1();
                return 0;
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppHandleEducationOrBuilder
            public boolean hasAppUsageStatsLastUpdateTimestampMillis() {
                return ((AppHandleEducation) this.instance).hasAppUsageStatsLastUpdateTimestampMillis();
            }

            public Builder putAllAppUsageStats(Map<String, Integer> map) {
                copyOnWrite();
                ((AppHandleEducation) this.instance).getMutableAppUsageStatsMap().putAll(map);
                return this;
            }

            public Builder putAppUsageStats(String str, int i) {
                str.getClass();
                copyOnWrite();
                ((AppHandleEducation) this.instance).getMutableAppUsageStatsMap().put(str, Integer.valueOf(i));
                return this;
            }

            public Builder removeAppUsageStats(String str) {
                str.getClass();
                copyOnWrite();
                ((AppHandleEducation) this.instance).getMutableAppUsageStatsMap().remove(str);
                return this;
            }

            public Builder setAppUsageStatsLastUpdateTimestampMillis(long j) {
                copyOnWrite();
                ((AppHandleEducation) this.instance).setAppUsageStatsLastUpdateTimestampMillis(j);
                return this;
            }

            public /* synthetic */ Builder(int i) {
                this();
            }
        }

        public static Builder newBuilder(AppHandleEducation appHandleEducation) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(appHandleEducation);
        }

        public static AppHandleEducation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppHandleEducation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AppHandleEducation parseFrom(ByteString byteString) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AppHandleEducation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AppHandleEducation parseFrom(byte[] bArr) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AppHandleEducation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AppHandleEducation parseFrom(InputStream inputStream) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppHandleEducation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppHandleEducation parseFrom(CodedInputStream codedInputStream) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AppHandleEducation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppHandleEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AppToWebEducation extends GeneratedMessageLite<AppToWebEducation, Builder> implements AppToWebEducationOrBuilder {
        private static final AppToWebEducation DEFAULT_INSTANCE;
        public static final int EDUCATION_SHOWN_COUNT_FIELD_NUMBER = 1;
        private static volatile Parser<AppToWebEducation> PARSER;
        private int bitField0_;
        private long educationShownCount_;

        static {
            AppToWebEducation appToWebEducation = new AppToWebEducation();
            DEFAULT_INSTANCE = appToWebEducation;
            GeneratedMessageLite.registerDefaultInstance(AppToWebEducation.class, appToWebEducation);
        }

        private AppToWebEducation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEducationShownCount() {
            this.bitField0_ &= -2;
            this.educationShownCount_ = 0L;
        }

        public static AppToWebEducation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static AppToWebEducation parseDelimitedFrom(InputStream inputStream) {
            return (AppToWebEducation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppToWebEducation parseFrom(ByteBuffer byteBuffer) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AppToWebEducation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEducationShownCount(long j) {
            this.bitField0_ |= 1;
            this.educationShownCount_ = j;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new AppToWebEducation();
                case 2:
                    return new Builder(0);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"bitField0_", "educationShownCount_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AppToWebEducation> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AppToWebEducation.class) {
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

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducationOrBuilder
        public long getEducationShownCount() {
            return this.educationShownCount_;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducationOrBuilder
        public boolean hasEducationShownCount() {
            return (this.bitField0_ & 1) != 0;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Builder extends GeneratedMessageLite.Builder<AppToWebEducation, Builder> implements AppToWebEducationOrBuilder {
            private Builder() {
                super(AppToWebEducation.DEFAULT_INSTANCE);
            }

            public Builder clearEducationShownCount() {
                copyOnWrite();
                ((AppToWebEducation) this.instance).clearEducationShownCount();
                return this;
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducationOrBuilder
            public long getEducationShownCount() {
                return ((AppToWebEducation) this.instance).getEducationShownCount();
            }

            @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProto.AppToWebEducationOrBuilder
            public boolean hasEducationShownCount() {
                return ((AppToWebEducation) this.instance).hasEducationShownCount();
            }

            public Builder setEducationShownCount(long j) {
                copyOnWrite();
                ((AppToWebEducation) this.instance).setEducationShownCount(j);
                return this;
            }

            public /* synthetic */ Builder(int i) {
                this();
            }
        }

        public static Builder newBuilder(AppToWebEducation appToWebEducation) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(appToWebEducation);
        }

        public static AppToWebEducation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppToWebEducation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AppToWebEducation parseFrom(ByteString byteString) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AppToWebEducation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AppToWebEducation parseFrom(byte[] bArr) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AppToWebEducation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AppToWebEducation parseFrom(InputStream inputStream) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AppToWebEducation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AppToWebEducation parseFrom(CodedInputStream codedInputStream) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AppToWebEducation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (AppToWebEducation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Builder extends GeneratedMessageLite.Builder<WindowingEducationProto, Builder> implements WindowingEducationProtoOrBuilder {
        private Builder() {
            super(WindowingEducationProto.DEFAULT_INSTANCE);
        }

        public Builder clearAppHandleEducation() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearAppHandleEducation();
            return this;
        }

        public Builder clearAppHandleHintUsedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearAppHandleHintUsedTimestampMillis();
            return this;
        }

        public Builder clearAppHandleHintViewedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearAppHandleHintViewedTimestampMillis();
            return this;
        }

        public Builder clearAppToWebEducation() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearAppToWebEducation();
            return this;
        }

        public Builder clearEducationData() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearEducationData();
            return this;
        }

        @Deprecated
        public Builder clearEducationViewedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearEducationViewedTimestampMillis();
            return this;
        }

        public Builder clearEnterDesktopModeHintViewedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearEnterDesktopModeHintViewedTimestampMillis();
            return this;
        }

        public Builder clearExitDesktopModeHintViewedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearExitDesktopModeHintViewedTimestampMillis();
            return this;
        }

        @Deprecated
        public Builder clearFeatureUsedTimestampMillis() {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).clearFeatureUsedTimestampMillis();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public AppHandleEducation getAppHandleEducation() {
            return ((WindowingEducationProto) this.instance).getAppHandleEducation();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public long getAppHandleHintUsedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getAppHandleHintUsedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public long getAppHandleHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getAppHandleHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public AppToWebEducation getAppToWebEducation() {
            return ((WindowingEducationProto) this.instance).getAppToWebEducation();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public EducationDataCase getEducationDataCase() {
            return ((WindowingEducationProto) this.instance).getEducationDataCase();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        @Deprecated
        public long getEducationViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getEducationViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public long getEnterDesktopModeHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getEnterDesktopModeHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public long getExitDesktopModeHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getExitDesktopModeHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        @Deprecated
        public long getFeatureUsedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).getFeatureUsedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasAppHandleEducation() {
            return ((WindowingEducationProto) this.instance).hasAppHandleEducation();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasAppHandleHintUsedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasAppHandleHintUsedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasAppHandleHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasAppHandleHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasAppToWebEducation() {
            return ((WindowingEducationProto) this.instance).hasAppToWebEducation();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        @Deprecated
        public boolean hasEducationViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasEducationViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasEnterDesktopModeHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasEnterDesktopModeHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        public boolean hasExitDesktopModeHintViewedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasExitDesktopModeHintViewedTimestampMillis();
        }

        @Override // com.android.wm.shell.desktopmode.education.data.WindowingEducationProtoOrBuilder
        @Deprecated
        public boolean hasFeatureUsedTimestampMillis() {
            return ((WindowingEducationProto) this.instance).hasFeatureUsedTimestampMillis();
        }

        public Builder mergeAppHandleEducation(AppHandleEducation appHandleEducation) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).mergeAppHandleEducation(appHandleEducation);
            return this;
        }

        public Builder mergeAppToWebEducation(AppToWebEducation appToWebEducation) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).mergeAppToWebEducation(appToWebEducation);
            return this;
        }

        public Builder setAppHandleEducation(AppHandleEducation.Builder builder) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppHandleEducation(builder.build());
            return this;
        }

        public Builder setAppHandleHintUsedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppHandleHintUsedTimestampMillis(j);
            return this;
        }

        public Builder setAppHandleHintViewedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppHandleHintViewedTimestampMillis(j);
            return this;
        }

        public Builder setAppToWebEducation(AppToWebEducation.Builder builder) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppToWebEducation(builder.build());
            return this;
        }

        @Deprecated
        public Builder setEducationViewedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setEducationViewedTimestampMillis(j);
            return this;
        }

        public Builder setEnterDesktopModeHintViewedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setEnterDesktopModeHintViewedTimestampMillis(j);
            return this;
        }

        public Builder setExitDesktopModeHintViewedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setExitDesktopModeHintViewedTimestampMillis(j);
            return this;
        }

        @Deprecated
        public Builder setFeatureUsedTimestampMillis(long j) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setFeatureUsedTimestampMillis(j);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }

        public Builder setAppHandleEducation(AppHandleEducation appHandleEducation) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppHandleEducation(appHandleEducation);
            return this;
        }

        public Builder setAppToWebEducation(AppToWebEducation appToWebEducation) {
            copyOnWrite();
            ((WindowingEducationProto) this.instance).setAppToWebEducation(appToWebEducation);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum EducationDataCase implements AbstractMessageLite.InternalOneOfEnum {
        APP_HANDLE_EDUCATION(3),
        APP_TO_WEB_EDUCATION(4),
        EDUCATIONDATA_NOT_SET(0);

        private final int value;

        EducationDataCase(int i) {
            this.value = i;
        }

        public static EducationDataCase forNumber(int i) {
            if (i == 0) {
                return EDUCATIONDATA_NOT_SET;
            }
            if (i == 3) {
                return APP_HANDLE_EDUCATION;
            }
            if (i != 4) {
                return null;
            }
            return APP_TO_WEB_EDUCATION;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static EducationDataCase valueOf(int i) {
            return forNumber(i);
        }
    }

    public static Builder newBuilder(WindowingEducationProto windowingEducationProto) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(windowingEducationProto);
    }

    public static WindowingEducationProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WindowingEducationProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WindowingEducationProto parseFrom(ByteString byteString) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WindowingEducationProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WindowingEducationProto parseFrom(byte[] bArr) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WindowingEducationProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WindowingEducationProto parseFrom(InputStream inputStream) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WindowingEducationProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WindowingEducationProto parseFrom(CodedInputStream codedInputStream) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WindowingEducationProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (WindowingEducationProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
