package com.android.wm.shell.apptoweb.data;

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
public final class AppToWebProto extends GeneratedMessageLite<AppToWebProto, Builder> implements AppToWebProtoOrBuilder {
    public static final int APP_TO_WEB_REPO_BY_USER_FIELD_NUMBER = 1;
    private static final AppToWebProto DEFAULT_INSTANCE;
    private static volatile Parser<AppToWebProto> PARSER;
    private MapFieldLite<Integer, AppToWebUserRepository> appToWebRepoByUser_ = MapFieldLite.emptyMapField();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.data.AppToWebProto$1, reason: invalid class name */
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
    final class AppToWebRepoByUserDefaultEntryHolder {
        static final MapEntryLite<Integer, AppToWebUserRepository> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, AppToWebUserRepository.getDefaultInstance());

        private AppToWebRepoByUserDefaultEntryHolder() {
        }
    }

    static {
        AppToWebProto appToWebProto = new AppToWebProto();
        DEFAULT_INSTANCE = appToWebProto;
        GeneratedMessageLite.registerDefaultInstance(AppToWebProto.class, appToWebProto);
    }

    private AppToWebProto() {
    }

    public static AppToWebProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Integer, AppToWebUserRepository> getMutableAppToWebRepoByUserMap() {
        return internalGetMutableAppToWebRepoByUser();
    }

    private MapFieldLite<Integer, AppToWebUserRepository> internalGetAppToWebRepoByUser() {
        return this.appToWebRepoByUser_;
    }

    private MapFieldLite<Integer, AppToWebUserRepository> internalGetMutableAppToWebRepoByUser() {
        if (!this.appToWebRepoByUser_.isMutable()) {
            this.appToWebRepoByUser_ = this.appToWebRepoByUser_.mutableCopy();
        }
        return this.appToWebRepoByUser_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static AppToWebProto parseDelimitedFrom(InputStream inputStream) {
        return (AppToWebProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AppToWebProto parseFrom(ByteBuffer byteBuffer) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<AppToWebProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    public boolean containsAppToWebRepoByUser(int i) {
        return internalGetAppToWebRepoByUser().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new AppToWebProto();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"appToWebRepoByUser_", AppToWebRepoByUserDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AppToWebProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AppToWebProto.class) {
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

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    @Deprecated
    public Map<Integer, AppToWebUserRepository> getAppToWebRepoByUser() {
        return getAppToWebRepoByUserMap();
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    public int getAppToWebRepoByUserCount() {
        return internalGetAppToWebRepoByUser().size();
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    public Map<Integer, AppToWebUserRepository> getAppToWebRepoByUserMap() {
        return Collections.unmodifiableMap(internalGetAppToWebRepoByUser());
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    public AppToWebUserRepository getAppToWebRepoByUserOrDefault(int i, AppToWebUserRepository appToWebUserRepository) {
        AppToWebUserRepository appToWebUserRepository2 = internalGetAppToWebRepoByUser().get(Integer.valueOf(i));
        return appToWebUserRepository2 != null ? appToWebUserRepository2 : appToWebUserRepository;
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
    public AppToWebUserRepository getAppToWebRepoByUserOrThrow(int i) {
        AppToWebUserRepository appToWebUserRepository = internalGetAppToWebRepoByUser().get(Integer.valueOf(i));
        if (appToWebUserRepository != null) {
            return appToWebUserRepository;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Builder extends GeneratedMessageLite.Builder<AppToWebProto, Builder> implements AppToWebProtoOrBuilder {
        private Builder() {
            super(AppToWebProto.DEFAULT_INSTANCE);
        }

        public Builder clearAppToWebRepoByUser() {
            copyOnWrite();
            ((AppToWebProto) this.instance).getMutableAppToWebRepoByUserMap().clear();
            return this;
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        public boolean containsAppToWebRepoByUser(int i) {
            return ((AppToWebProto) this.instance).getAppToWebRepoByUserMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        @Deprecated
        public Map<Integer, AppToWebUserRepository> getAppToWebRepoByUser() {
            return getAppToWebRepoByUserMap();
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        public int getAppToWebRepoByUserCount() {
            return ((AppToWebProto) this.instance).getAppToWebRepoByUserMap().size();
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        public Map<Integer, AppToWebUserRepository> getAppToWebRepoByUserMap() {
            return Collections.unmodifiableMap(((AppToWebProto) this.instance).getAppToWebRepoByUserMap());
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        public AppToWebUserRepository getAppToWebRepoByUserOrDefault(int i, AppToWebUserRepository appToWebUserRepository) {
            Map<Integer, AppToWebUserRepository> appToWebRepoByUserMap = ((AppToWebProto) this.instance).getAppToWebRepoByUserMap();
            return appToWebRepoByUserMap.containsKey(Integer.valueOf(i)) ? appToWebRepoByUserMap.get(Integer.valueOf(i)) : appToWebUserRepository;
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebProtoOrBuilder
        public AppToWebUserRepository getAppToWebRepoByUserOrThrow(int i) {
            Map<Integer, AppToWebUserRepository> appToWebRepoByUserMap = ((AppToWebProto) this.instance).getAppToWebRepoByUserMap();
            if (appToWebRepoByUserMap.containsKey(Integer.valueOf(i))) {
                return appToWebRepoByUserMap.get(Integer.valueOf(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        public Builder putAllAppToWebRepoByUser(Map<Integer, AppToWebUserRepository> map) {
            copyOnWrite();
            ((AppToWebProto) this.instance).getMutableAppToWebRepoByUserMap().putAll(map);
            return this;
        }

        public Builder putAppToWebRepoByUser(int i, AppToWebUserRepository appToWebUserRepository) {
            appToWebUserRepository.getClass();
            copyOnWrite();
            ((AppToWebProto) this.instance).getMutableAppToWebRepoByUserMap().put(Integer.valueOf(i), appToWebUserRepository);
            return this;
        }

        public Builder removeAppToWebRepoByUser(int i) {
            copyOnWrite();
            ((AppToWebProto) this.instance).getMutableAppToWebRepoByUserMap().remove(Integer.valueOf(i));
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(AppToWebProto appToWebProto) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(appToWebProto);
    }

    public static AppToWebProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AppToWebProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AppToWebProto parseFrom(ByteString byteString) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AppToWebProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AppToWebProto parseFrom(byte[] bArr) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AppToWebProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AppToWebProto parseFrom(InputStream inputStream) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AppToWebProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AppToWebProto parseFrom(CodedInputStream codedInputStream) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AppToWebProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
