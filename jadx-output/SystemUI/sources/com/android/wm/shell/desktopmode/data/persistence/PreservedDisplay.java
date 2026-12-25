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
public final class PreservedDisplay extends GeneratedMessageLite<PreservedDisplay, Builder> implements PreservedDisplayOrBuilder {
    public static final int ACTIVE_DESK_ID_FIELD_NUMBER = 2;
    private static final PreservedDisplay DEFAULT_INSTANCE;
    private static volatile Parser<PreservedDisplay> PARSER = null;
    public static final int PRESERVED_DESKTOP_FIELD_NUMBER = 1;
    private int activeDeskId_;
    private int bitField0_;
    private MapFieldLite<Integer, Desktop> preservedDesktop_ = MapFieldLite.emptyMapField();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.PreservedDisplay$1, reason: invalid class name */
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
    final class PreservedDesktopDefaultEntryHolder {
        static final MapEntryLite<Integer, Desktop> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, Desktop.getDefaultInstance());

        private PreservedDesktopDefaultEntryHolder() {
        }
    }

    static {
        PreservedDisplay preservedDisplay = new PreservedDisplay();
        DEFAULT_INSTANCE = preservedDisplay;
        GeneratedMessageLite.registerDefaultInstance(PreservedDisplay.class, preservedDisplay);
    }

    private PreservedDisplay() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActiveDeskId() {
        this.bitField0_ &= -2;
        this.activeDeskId_ = 0;
    }

    public static PreservedDisplay getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Integer, Desktop> getMutablePreservedDesktopMap() {
        return internalGetMutablePreservedDesktop();
    }

    private MapFieldLite<Integer, Desktop> internalGetMutablePreservedDesktop() {
        if (!this.preservedDesktop_.isMutable()) {
            this.preservedDesktop_ = this.preservedDesktop_.mutableCopy();
        }
        return this.preservedDesktop_;
    }

    private MapFieldLite<Integer, Desktop> internalGetPreservedDesktop() {
        return this.preservedDesktop_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static PreservedDisplay parseDelimitedFrom(InputStream inputStream) {
        return (PreservedDisplay) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PreservedDisplay parseFrom(ByteBuffer byteBuffer) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<PreservedDisplay> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveDeskId(int i) {
        this.bitField0_ |= 1;
        this.activeDeskId_ = i;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public boolean containsPreservedDesktop(int i) {
        return internalGetPreservedDesktop().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new PreservedDisplay();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u00012\u0002င\u0000", new Object[]{"bitField0_", "preservedDesktop_", PreservedDesktopDefaultEntryHolder.defaultEntry, "activeDeskId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PreservedDisplay> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PreservedDisplay.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public int getActiveDeskId() {
        return this.activeDeskId_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    @Deprecated
    public Map<Integer, Desktop> getPreservedDesktop() {
        return getPreservedDesktopMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public int getPreservedDesktopCount() {
        return internalGetPreservedDesktop().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public Map<Integer, Desktop> getPreservedDesktopMap() {
        return Collections.unmodifiableMap(internalGetPreservedDesktop());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public Desktop getPreservedDesktopOrDefault(int i, Desktop desktop) {
        Desktop desktop2 = internalGetPreservedDesktop().get(Integer.valueOf(i));
        return desktop2 != null ? desktop2 : desktop;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public Desktop getPreservedDesktopOrThrow(int i) {
        Desktop desktop = internalGetPreservedDesktop().get(Integer.valueOf(i));
        if (desktop != null) {
            return desktop;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
    public boolean hasActiveDeskId() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<PreservedDisplay, Builder> implements PreservedDisplayOrBuilder {
        private Builder() {
            super(PreservedDisplay.DEFAULT_INSTANCE);
        }

        public Builder clearActiveDeskId() {
            copyOnWrite();
            ((PreservedDisplay) this.instance).clearActiveDeskId();
            return this;
        }

        public Builder clearPreservedDesktop() {
            copyOnWrite();
            ((PreservedDisplay) this.instance).getMutablePreservedDesktopMap().clear();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public boolean containsPreservedDesktop(int i) {
            return ((PreservedDisplay) this.instance).getPreservedDesktopMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public int getActiveDeskId() {
            return ((PreservedDisplay) this.instance).getActiveDeskId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        @Deprecated
        public Map<Integer, Desktop> getPreservedDesktop() {
            return getPreservedDesktopMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public int getPreservedDesktopCount() {
            return ((PreservedDisplay) this.instance).getPreservedDesktopMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public Map<Integer, Desktop> getPreservedDesktopMap() {
            return Collections.unmodifiableMap(((PreservedDisplay) this.instance).getPreservedDesktopMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public Desktop getPreservedDesktopOrDefault(int i, Desktop desktop) {
            Map<Integer, Desktop> preservedDesktopMap = ((PreservedDisplay) this.instance).getPreservedDesktopMap();
            return preservedDesktopMap.containsKey(Integer.valueOf(i)) ? preservedDesktopMap.get(Integer.valueOf(i)) : desktop;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public Desktop getPreservedDesktopOrThrow(int i) {
            Map<Integer, Desktop> preservedDesktopMap = ((PreservedDisplay) this.instance).getPreservedDesktopMap();
            if (preservedDesktopMap.containsKey(Integer.valueOf(i))) {
                return preservedDesktopMap.get(Integer.valueOf(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PreservedDisplayOrBuilder
        public boolean hasActiveDeskId() {
            return ((PreservedDisplay) this.instance).hasActiveDeskId();
        }

        public Builder putAllPreservedDesktop(Map<Integer, Desktop> map) {
            copyOnWrite();
            ((PreservedDisplay) this.instance).getMutablePreservedDesktopMap().putAll(map);
            return this;
        }

        public Builder putPreservedDesktop(int i, Desktop desktop) {
            desktop.getClass();
            copyOnWrite();
            ((PreservedDisplay) this.instance).getMutablePreservedDesktopMap().put(Integer.valueOf(i), desktop);
            return this;
        }

        public Builder removePreservedDesktop(int i) {
            copyOnWrite();
            ((PreservedDisplay) this.instance).getMutablePreservedDesktopMap().remove(Integer.valueOf(i));
            return this;
        }

        public Builder setActiveDeskId(int i) {
            copyOnWrite();
            ((PreservedDisplay) this.instance).setActiveDeskId(i);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(PreservedDisplay preservedDisplay) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(preservedDisplay);
    }

    public static PreservedDisplay parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PreservedDisplay parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PreservedDisplay parseFrom(ByteString byteString) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PreservedDisplay parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PreservedDisplay parseFrom(byte[] bArr) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PreservedDisplay parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PreservedDisplay parseFrom(InputStream inputStream) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PreservedDisplay parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PreservedDisplay parseFrom(CodedInputStream codedInputStream) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PreservedDisplay parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PreservedDisplay) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
