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
/* loaded from: classes4.dex */
public final class DesktopPersistentRepositories extends GeneratedMessageLite<DesktopPersistentRepositories, Builder> implements DesktopPersistentRepositoriesOrBuilder {
    private static final DesktopPersistentRepositories DEFAULT_INSTANCE;
    public static final int DESKTOP_REPO_BY_USER_FIELD_NUMBER = 1;
    private static volatile Parser<DesktopPersistentRepositories> PARSER;
    private MapFieldLite<Integer, DesktopRepositoryState> desktopRepoByUser_ = MapFieldLite.emptyMapField();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories$1, reason: invalid class name */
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
    final class DesktopRepoByUserDefaultEntryHolder {
        static final MapEntryLite<Integer, DesktopRepositoryState> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, DesktopRepositoryState.getDefaultInstance());

        private DesktopRepoByUserDefaultEntryHolder() {
        }
    }

    static {
        DesktopPersistentRepositories desktopPersistentRepositories = new DesktopPersistentRepositories();
        DEFAULT_INSTANCE = desktopPersistentRepositories;
        GeneratedMessageLite.registerDefaultInstance(DesktopPersistentRepositories.class, desktopPersistentRepositories);
    }

    private DesktopPersistentRepositories() {
    }

    public static DesktopPersistentRepositories getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Integer, DesktopRepositoryState> getMutableDesktopRepoByUserMap() {
        return internalGetMutableDesktopRepoByUser();
    }

    private MapFieldLite<Integer, DesktopRepositoryState> internalGetDesktopRepoByUser() {
        return this.desktopRepoByUser_;
    }

    private MapFieldLite<Integer, DesktopRepositoryState> internalGetMutableDesktopRepoByUser() {
        if (!this.desktopRepoByUser_.isMutable()) {
            this.desktopRepoByUser_ = this.desktopRepoByUser_.mutableCopy();
        }
        return this.desktopRepoByUser_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static DesktopPersistentRepositories parseDelimitedFrom(InputStream inputStream) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopPersistentRepositories parseFrom(ByteBuffer byteBuffer) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DesktopPersistentRepositories> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    public boolean containsDesktopRepoByUser(int i) {
        return internalGetDesktopRepoByUser().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DesktopPersistentRepositories();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"desktopRepoByUser_", DesktopRepoByUserDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DesktopPersistentRepositories> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopPersistentRepositories.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    @Deprecated
    public Map<Integer, DesktopRepositoryState> getDesktopRepoByUser() {
        return getDesktopRepoByUserMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    public int getDesktopRepoByUserCount() {
        return internalGetDesktopRepoByUser().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    public Map<Integer, DesktopRepositoryState> getDesktopRepoByUserMap() {
        return Collections.unmodifiableMap(internalGetDesktopRepoByUser());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    public DesktopRepositoryState getDesktopRepoByUserOrDefault(int i, DesktopRepositoryState desktopRepositoryState) {
        DesktopRepositoryState desktopRepositoryState2 = internalGetDesktopRepoByUser().get(Integer.valueOf(i));
        return desktopRepositoryState2 != null ? desktopRepositoryState2 : desktopRepositoryState;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
    public DesktopRepositoryState getDesktopRepoByUserOrThrow(int i) {
        DesktopRepositoryState desktopRepositoryState = internalGetDesktopRepoByUser().get(Integer.valueOf(i));
        if (desktopRepositoryState != null) {
            return desktopRepositoryState;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Builder extends GeneratedMessageLite.Builder<DesktopPersistentRepositories, Builder> implements DesktopPersistentRepositoriesOrBuilder {
        private Builder() {
            super(DesktopPersistentRepositories.DEFAULT_INSTANCE);
        }

        public Builder clearDesktopRepoByUser() {
            copyOnWrite();
            ((DesktopPersistentRepositories) this.instance).getMutableDesktopRepoByUserMap().clear();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        public boolean containsDesktopRepoByUser(int i) {
            return ((DesktopPersistentRepositories) this.instance).getDesktopRepoByUserMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        @Deprecated
        public Map<Integer, DesktopRepositoryState> getDesktopRepoByUser() {
            return getDesktopRepoByUserMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        public int getDesktopRepoByUserCount() {
            return ((DesktopPersistentRepositories) this.instance).getDesktopRepoByUserMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        public Map<Integer, DesktopRepositoryState> getDesktopRepoByUserMap() {
            return Collections.unmodifiableMap(((DesktopPersistentRepositories) this.instance).getDesktopRepoByUserMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        public DesktopRepositoryState getDesktopRepoByUserOrDefault(int i, DesktopRepositoryState desktopRepositoryState) {
            Map<Integer, DesktopRepositoryState> desktopRepoByUserMap = ((DesktopPersistentRepositories) this.instance).getDesktopRepoByUserMap();
            return desktopRepoByUserMap.containsKey(Integer.valueOf(i)) ? desktopRepoByUserMap.get(Integer.valueOf(i)) : desktopRepositoryState;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositoriesOrBuilder
        public DesktopRepositoryState getDesktopRepoByUserOrThrow(int i) {
            Map<Integer, DesktopRepositoryState> desktopRepoByUserMap = ((DesktopPersistentRepositories) this.instance).getDesktopRepoByUserMap();
            if (desktopRepoByUserMap.containsKey(Integer.valueOf(i))) {
                return desktopRepoByUserMap.get(Integer.valueOf(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        public Builder putAllDesktopRepoByUser(Map<Integer, DesktopRepositoryState> map) {
            copyOnWrite();
            ((DesktopPersistentRepositories) this.instance).getMutableDesktopRepoByUserMap().putAll(map);
            return this;
        }

        public Builder putDesktopRepoByUser(int i, DesktopRepositoryState desktopRepositoryState) {
            desktopRepositoryState.getClass();
            copyOnWrite();
            ((DesktopPersistentRepositories) this.instance).getMutableDesktopRepoByUserMap().put(Integer.valueOf(i), desktopRepositoryState);
            return this;
        }

        public Builder removeDesktopRepoByUser(int i) {
            copyOnWrite();
            ((DesktopPersistentRepositories) this.instance).getMutableDesktopRepoByUserMap().remove(Integer.valueOf(i));
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(DesktopPersistentRepositories desktopPersistentRepositories) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(desktopPersistentRepositories);
    }

    public static DesktopPersistentRepositories parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopPersistentRepositories parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DesktopPersistentRepositories parseFrom(ByteString byteString) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DesktopPersistentRepositories parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DesktopPersistentRepositories parseFrom(byte[] bArr) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DesktopPersistentRepositories parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DesktopPersistentRepositories parseFrom(InputStream inputStream) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopPersistentRepositories parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopPersistentRepositories parseFrom(CodedInputStream codedInputStream) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DesktopPersistentRepositories parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
