package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopRepositoryState extends GeneratedMessageLite<DesktopRepositoryState, Builder> implements DesktopRepositoryStateOrBuilder {
    public static final int ACTIVE_DESK_BY_UNIQUE_DISPLAY_ID_FIELD_NUMBER = 2;
    private static final DesktopRepositoryState DEFAULT_INSTANCE;
    public static final int DESKTOP_FIELD_NUMBER = 1;
    public static final int PACKAGE_STATE_BY_PACKAGE_NAME_FIELD_NUMBER = 4;
    private static volatile Parser<DesktopRepositoryState> PARSER = null;
    public static final int PRESERVED_DISPLAY_BY_UNIQUE_ID_FIELD_NUMBER = 3;
    private MapFieldLite<Integer, Desktop> desktop_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, Integer> activeDeskByUniqueDisplayId_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, PreservedDisplay> preservedDisplayByUniqueId_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, PackageState> packageStateByPackageName_ = MapFieldLite.emptyMapField();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState$1, reason: invalid class name */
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
    final class ActiveDeskByUniqueDisplayIdDefaultEntryHolder {
        static final MapEntryLite<String, Integer> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT32, 0);

        private ActiveDeskByUniqueDisplayIdDefaultEntryHolder() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DesktopDefaultEntryHolder {
        static final MapEntryLite<Integer, Desktop> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, Desktop.getDefaultInstance());

        private DesktopDefaultEntryHolder() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PackageStateByPackageNameDefaultEntryHolder {
        static final MapEntryLite<String, PackageState> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, PackageState.getDefaultInstance());

        private PackageStateByPackageNameDefaultEntryHolder() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PreservedDisplayByUniqueIdDefaultEntryHolder {
        static final MapEntryLite<String, PreservedDisplay> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, PreservedDisplay.getDefaultInstance());

        private PreservedDisplayByUniqueIdDefaultEntryHolder() {
        }
    }

    static {
        DesktopRepositoryState desktopRepositoryState = new DesktopRepositoryState();
        DEFAULT_INSTANCE = desktopRepositoryState;
        GeneratedMessageLite.registerDefaultInstance(DesktopRepositoryState.class, desktopRepositoryState);
    }

    private DesktopRepositoryState() {
    }

    public static DesktopRepositoryState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Integer> getMutableActiveDeskByUniqueDisplayIdMap() {
        return internalGetMutableActiveDeskByUniqueDisplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Integer, Desktop> getMutableDesktopMap() {
        return internalGetMutableDesktop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, PackageState> getMutablePackageStateByPackageNameMap() {
        return internalGetMutablePackageStateByPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, PreservedDisplay> getMutablePreservedDisplayByUniqueIdMap() {
        return internalGetMutablePreservedDisplayByUniqueId();
    }

    private MapFieldLite<String, Integer> internalGetActiveDeskByUniqueDisplayId() {
        return this.activeDeskByUniqueDisplayId_;
    }

    private MapFieldLite<Integer, Desktop> internalGetDesktop() {
        return this.desktop_;
    }

    private MapFieldLite<String, Integer> internalGetMutableActiveDeskByUniqueDisplayId() {
        if (!this.activeDeskByUniqueDisplayId_.isMutable()) {
            this.activeDeskByUniqueDisplayId_ = this.activeDeskByUniqueDisplayId_.mutableCopy();
        }
        return this.activeDeskByUniqueDisplayId_;
    }

    private MapFieldLite<Integer, Desktop> internalGetMutableDesktop() {
        if (!this.desktop_.isMutable()) {
            this.desktop_ = this.desktop_.mutableCopy();
        }
        return this.desktop_;
    }

    private MapFieldLite<String, PackageState> internalGetMutablePackageStateByPackageName() {
        if (!this.packageStateByPackageName_.isMutable()) {
            this.packageStateByPackageName_ = this.packageStateByPackageName_.mutableCopy();
        }
        return this.packageStateByPackageName_;
    }

    private MapFieldLite<String, PreservedDisplay> internalGetMutablePreservedDisplayByUniqueId() {
        if (!this.preservedDisplayByUniqueId_.isMutable()) {
            this.preservedDisplayByUniqueId_ = this.preservedDisplayByUniqueId_.mutableCopy();
        }
        return this.preservedDisplayByUniqueId_;
    }

    private MapFieldLite<String, PackageState> internalGetPackageStateByPackageName() {
        return this.packageStateByPackageName_;
    }

    private MapFieldLite<String, PreservedDisplay> internalGetPreservedDisplayByUniqueId() {
        return this.preservedDisplayByUniqueId_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static DesktopRepositoryState parseDelimitedFrom(InputStream inputStream) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopRepositoryState parseFrom(ByteBuffer byteBuffer) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DesktopRepositoryState> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public boolean containsActiveDeskByUniqueDisplayId(String str) {
        str.getClass();
        return internalGetActiveDeskByUniqueDisplayId().containsKey(str);
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public boolean containsDesktop(int i) {
        return internalGetDesktop().containsKey(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public boolean containsPackageStateByPackageName(String str) {
        str.getClass();
        return internalGetPackageStateByPackageName().containsKey(str);
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public boolean containsPreservedDisplayByUniqueId(String str) {
        str.getClass();
        return internalGetPreservedDisplayByUniqueId().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DesktopRepositoryState();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0004\u0000\u0000\u00012\u00022\u00032\u00042", new Object[]{"desktop_", DesktopDefaultEntryHolder.defaultEntry, "activeDeskByUniqueDisplayId_", ActiveDeskByUniqueDisplayIdDefaultEntryHolder.defaultEntry, "preservedDisplayByUniqueId_", PreservedDisplayByUniqueIdDefaultEntryHolder.defaultEntry, "packageStateByPackageName_", PackageStateByPackageNameDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DesktopRepositoryState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopRepositoryState.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    @Deprecated
    public Map<String, Integer> getActiveDeskByUniqueDisplayId() {
        return getActiveDeskByUniqueDisplayIdMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getActiveDeskByUniqueDisplayIdCount() {
        return internalGetActiveDeskByUniqueDisplayId().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Map<String, Integer> getActiveDeskByUniqueDisplayIdMap() {
        return Collections.unmodifiableMap(internalGetActiveDeskByUniqueDisplayId());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getActiveDeskByUniqueDisplayIdOrDefault(String str, int i) {
        str.getClass();
        Integer num = internalGetActiveDeskByUniqueDisplayId().get(str);
        return num != null ? num.intValue() : i;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getActiveDeskByUniqueDisplayIdOrThrow(String str) {
        str.getClass();
        Integer num = internalGetActiveDeskByUniqueDisplayId().get(str);
        if (num != null) {
            return num.intValue();
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    @Deprecated
    public Map<Integer, Desktop> getDesktop() {
        return getDesktopMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getDesktopCount() {
        return internalGetDesktop().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Map<Integer, Desktop> getDesktopMap() {
        return Collections.unmodifiableMap(internalGetDesktop());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Desktop getDesktopOrDefault(int i, Desktop desktop) {
        Desktop desktop2 = internalGetDesktop().get(Integer.valueOf(i));
        return desktop2 != null ? desktop2 : desktop;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Desktop getDesktopOrThrow(int i) {
        Desktop desktop = internalGetDesktop().get(Integer.valueOf(i));
        if (desktop != null) {
            return desktop;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    @Deprecated
    public Map<String, PackageState> getPackageStateByPackageName() {
        return getPackageStateByPackageNameMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getPackageStateByPackageNameCount() {
        return internalGetPackageStateByPackageName().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Map<String, PackageState> getPackageStateByPackageNameMap() {
        return Collections.unmodifiableMap(internalGetPackageStateByPackageName());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public PackageState getPackageStateByPackageNameOrDefault(String str, PackageState packageState) {
        str.getClass();
        PackageState packageState2 = internalGetPackageStateByPackageName().get(str);
        return packageState2 != null ? packageState2 : packageState;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public PackageState getPackageStateByPackageNameOrThrow(String str) {
        str.getClass();
        PackageState packageState = internalGetPackageStateByPackageName().get(str);
        if (packageState != null) {
            return packageState;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    @Deprecated
    public Map<String, PreservedDisplay> getPreservedDisplayByUniqueId() {
        return getPreservedDisplayByUniqueIdMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public int getPreservedDisplayByUniqueIdCount() {
        return internalGetPreservedDisplayByUniqueId().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public Map<String, PreservedDisplay> getPreservedDisplayByUniqueIdMap() {
        return Collections.unmodifiableMap(internalGetPreservedDisplayByUniqueId());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public PreservedDisplay getPreservedDisplayByUniqueIdOrDefault(String str, PreservedDisplay preservedDisplay) {
        str.getClass();
        PreservedDisplay preservedDisplay2 = internalGetPreservedDisplayByUniqueId().get(str);
        return preservedDisplay2 != null ? preservedDisplay2 : preservedDisplay;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
    public PreservedDisplay getPreservedDisplayByUniqueIdOrThrow(String str) {
        str.getClass();
        PreservedDisplay preservedDisplay = internalGetPreservedDisplayByUniqueId().get(str);
        if (preservedDisplay != null) {
            return preservedDisplay;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<DesktopRepositoryState, Builder> implements DesktopRepositoryStateOrBuilder {
        private Builder() {
            super(DesktopRepositoryState.DEFAULT_INSTANCE);
        }

        public Builder clearActiveDeskByUniqueDisplayId() {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableActiveDeskByUniqueDisplayIdMap().clear();
            return this;
        }

        public Builder clearDesktop() {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableDesktopMap().clear();
            return this;
        }

        public Builder clearPackageStateByPackageName() {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePackageStateByPackageNameMap().clear();
            return this;
        }

        public Builder clearPreservedDisplayByUniqueId() {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePreservedDisplayByUniqueIdMap().clear();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public boolean containsActiveDeskByUniqueDisplayId(String str) {
            str.getClass();
            return ((DesktopRepositoryState) this.instance).getActiveDeskByUniqueDisplayIdMap().containsKey(str);
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public boolean containsDesktop(int i) {
            return ((DesktopRepositoryState) this.instance).getDesktopMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public boolean containsPackageStateByPackageName(String str) {
            str.getClass();
            return ((DesktopRepositoryState) this.instance).getPackageStateByPackageNameMap().containsKey(str);
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public boolean containsPreservedDisplayByUniqueId(String str) {
            str.getClass();
            return ((DesktopRepositoryState) this.instance).getPreservedDisplayByUniqueIdMap().containsKey(str);
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        @Deprecated
        public Map<String, Integer> getActiveDeskByUniqueDisplayId() {
            return getActiveDeskByUniqueDisplayIdMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getActiveDeskByUniqueDisplayIdCount() {
            return ((DesktopRepositoryState) this.instance).getActiveDeskByUniqueDisplayIdMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Map<String, Integer> getActiveDeskByUniqueDisplayIdMap() {
            return Collections.unmodifiableMap(((DesktopRepositoryState) this.instance).getActiveDeskByUniqueDisplayIdMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getActiveDeskByUniqueDisplayIdOrDefault(String str, int i) {
            str.getClass();
            Map<String, Integer> activeDeskByUniqueDisplayIdMap = ((DesktopRepositoryState) this.instance).getActiveDeskByUniqueDisplayIdMap();
            return activeDeskByUniqueDisplayIdMap.containsKey(str) ? activeDeskByUniqueDisplayIdMap.get(str).intValue() : i;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getActiveDeskByUniqueDisplayIdOrThrow(String str) {
            str.getClass();
            Map<String, Integer> activeDeskByUniqueDisplayIdMap = ((DesktopRepositoryState) this.instance).getActiveDeskByUniqueDisplayIdMap();
            if (activeDeskByUniqueDisplayIdMap.containsKey(str)) {
                return activeDeskByUniqueDisplayIdMap.get(str).intValue();
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return 0;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        @Deprecated
        public Map<Integer, Desktop> getDesktop() {
            return getDesktopMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getDesktopCount() {
            return ((DesktopRepositoryState) this.instance).getDesktopMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Map<Integer, Desktop> getDesktopMap() {
            return Collections.unmodifiableMap(((DesktopRepositoryState) this.instance).getDesktopMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Desktop getDesktopOrDefault(int i, Desktop desktop) {
            Map<Integer, Desktop> desktopMap = ((DesktopRepositoryState) this.instance).getDesktopMap();
            return desktopMap.containsKey(Integer.valueOf(i)) ? desktopMap.get(Integer.valueOf(i)) : desktop;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Desktop getDesktopOrThrow(int i) {
            Map<Integer, Desktop> desktopMap = ((DesktopRepositoryState) this.instance).getDesktopMap();
            if (desktopMap.containsKey(Integer.valueOf(i))) {
                return desktopMap.get(Integer.valueOf(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        @Deprecated
        public Map<String, PackageState> getPackageStateByPackageName() {
            return getPackageStateByPackageNameMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getPackageStateByPackageNameCount() {
            return ((DesktopRepositoryState) this.instance).getPackageStateByPackageNameMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Map<String, PackageState> getPackageStateByPackageNameMap() {
            return Collections.unmodifiableMap(((DesktopRepositoryState) this.instance).getPackageStateByPackageNameMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public PackageState getPackageStateByPackageNameOrDefault(String str, PackageState packageState) {
            str.getClass();
            Map<String, PackageState> packageStateByPackageNameMap = ((DesktopRepositoryState) this.instance).getPackageStateByPackageNameMap();
            return packageStateByPackageNameMap.containsKey(str) ? packageStateByPackageNameMap.get(str) : packageState;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public PackageState getPackageStateByPackageNameOrThrow(String str) {
            str.getClass();
            Map<String, PackageState> packageStateByPackageNameMap = ((DesktopRepositoryState) this.instance).getPackageStateByPackageNameMap();
            if (packageStateByPackageNameMap.containsKey(str)) {
                return packageStateByPackageNameMap.get(str);
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        @Deprecated
        public Map<String, PreservedDisplay> getPreservedDisplayByUniqueId() {
            return getPreservedDisplayByUniqueIdMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public int getPreservedDisplayByUniqueIdCount() {
            return ((DesktopRepositoryState) this.instance).getPreservedDisplayByUniqueIdMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public Map<String, PreservedDisplay> getPreservedDisplayByUniqueIdMap() {
            return Collections.unmodifiableMap(((DesktopRepositoryState) this.instance).getPreservedDisplayByUniqueIdMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public PreservedDisplay getPreservedDisplayByUniqueIdOrDefault(String str, PreservedDisplay preservedDisplay) {
            str.getClass();
            Map<String, PreservedDisplay> preservedDisplayByUniqueIdMap = ((DesktopRepositoryState) this.instance).getPreservedDisplayByUniqueIdMap();
            return preservedDisplayByUniqueIdMap.containsKey(str) ? preservedDisplayByUniqueIdMap.get(str) : preservedDisplay;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryStateOrBuilder
        public PreservedDisplay getPreservedDisplayByUniqueIdOrThrow(String str) {
            str.getClass();
            Map<String, PreservedDisplay> preservedDisplayByUniqueIdMap = ((DesktopRepositoryState) this.instance).getPreservedDisplayByUniqueIdMap();
            if (preservedDisplayByUniqueIdMap.containsKey(str)) {
                return preservedDisplayByUniqueIdMap.get(str);
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        public Builder putActiveDeskByUniqueDisplayId(String str, int i) {
            str.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableActiveDeskByUniqueDisplayIdMap().put(str, Integer.valueOf(i));
            return this;
        }

        public Builder putAllActiveDeskByUniqueDisplayId(Map<String, Integer> map) {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableActiveDeskByUniqueDisplayIdMap().putAll(map);
            return this;
        }

        public Builder putAllDesktop(Map<Integer, Desktop> map) {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableDesktopMap().putAll(map);
            return this;
        }

        public Builder putAllPackageStateByPackageName(Map<String, PackageState> map) {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePackageStateByPackageNameMap().putAll(map);
            return this;
        }

        public Builder putAllPreservedDisplayByUniqueId(Map<String, PreservedDisplay> map) {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePreservedDisplayByUniqueIdMap().putAll(map);
            return this;
        }

        public Builder putDesktop(int i, Desktop desktop) {
            desktop.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableDesktopMap().put(Integer.valueOf(i), desktop);
            return this;
        }

        public Builder putPackageStateByPackageName(String str, PackageState packageState) {
            str.getClass();
            packageState.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePackageStateByPackageNameMap().put(str, packageState);
            return this;
        }

        public Builder putPreservedDisplayByUniqueId(String str, PreservedDisplay preservedDisplay) {
            str.getClass();
            preservedDisplay.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePreservedDisplayByUniqueIdMap().put(str, preservedDisplay);
            return this;
        }

        public Builder removeActiveDeskByUniqueDisplayId(String str) {
            str.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableActiveDeskByUniqueDisplayIdMap().remove(str);
            return this;
        }

        public Builder removeDesktop(int i) {
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutableDesktopMap().remove(Integer.valueOf(i));
            return this;
        }

        public Builder removePackageStateByPackageName(String str) {
            str.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePackageStateByPackageNameMap().remove(str);
            return this;
        }

        public Builder removePreservedDisplayByUniqueId(String str) {
            str.getClass();
            copyOnWrite();
            ((DesktopRepositoryState) this.instance).getMutablePreservedDisplayByUniqueIdMap().remove(str);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(DesktopRepositoryState desktopRepositoryState) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(desktopRepositoryState);
    }

    public static DesktopRepositoryState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopRepositoryState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DesktopRepositoryState parseFrom(ByteString byteString) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DesktopRepositoryState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DesktopRepositoryState parseFrom(byte[] bArr) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DesktopRepositoryState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DesktopRepositoryState parseFrom(InputStream inputStream) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopRepositoryState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopRepositoryState parseFrom(CodedInputStream codedInputStream) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DesktopRepositoryState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopRepositoryState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
