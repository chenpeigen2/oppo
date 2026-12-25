package com.android.wm.shell.apptoweb.data;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppToWebUserRepository extends GeneratedMessageLite<AppToWebUserRepository, Builder> implements AppToWebUserRepositoryOrBuilder {
    private static final AppToWebUserRepository DEFAULT_INSTANCE;
    public static final int FIRST_RUN_PROMPT_ACKED_PACKAGES_FIELD_NUMBER = 1;
    private static volatile Parser<AppToWebUserRepository> PARSER;
    private Internal.ProtobufList<String> firstRunPromptAckedPackages_ = GeneratedMessageLite.emptyProtobufList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.apptoweb.data.AppToWebUserRepository$1, reason: invalid class name */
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

    static {
        AppToWebUserRepository appToWebUserRepository = new AppToWebUserRepository();
        DEFAULT_INSTANCE = appToWebUserRepository;
        GeneratedMessageLite.registerDefaultInstance(AppToWebUserRepository.class, appToWebUserRepository);
    }

    private AppToWebUserRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFirstRunPromptAckedPackages(Iterable<String> iterable) {
        ensureFirstRunPromptAckedPackagesIsMutable();
        AbstractMessageLite.addAll(iterable, this.firstRunPromptAckedPackages_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFirstRunPromptAckedPackages(String str) {
        str.getClass();
        ensureFirstRunPromptAckedPackagesIsMutable();
        this.firstRunPromptAckedPackages_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFirstRunPromptAckedPackagesBytes(ByteString byteString) {
        ensureFirstRunPromptAckedPackagesIsMutable();
        this.firstRunPromptAckedPackages_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFirstRunPromptAckedPackages() {
        this.firstRunPromptAckedPackages_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureFirstRunPromptAckedPackagesIsMutable() {
        Internal.ProtobufList<String> protobufList = this.firstRunPromptAckedPackages_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.firstRunPromptAckedPackages_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static AppToWebUserRepository getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static AppToWebUserRepository parseDelimitedFrom(InputStream inputStream) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AppToWebUserRepository parseFrom(ByteBuffer byteBuffer) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<AppToWebUserRepository> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFirstRunPromptAckedPackages(int i, String str) {
        str.getClass();
        ensureFirstRunPromptAckedPackagesIsMutable();
        this.firstRunPromptAckedPackages_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new AppToWebUserRepository();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"firstRunPromptAckedPackages_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AppToWebUserRepository> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AppToWebUserRepository.class) {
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

    @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
    public String getFirstRunPromptAckedPackages(int i) {
        return this.firstRunPromptAckedPackages_.get(i);
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
    public ByteString getFirstRunPromptAckedPackagesBytes(int i) {
        return ByteString.copyFromUtf8(this.firstRunPromptAckedPackages_.get(i));
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
    public int getFirstRunPromptAckedPackagesCount() {
        return this.firstRunPromptAckedPackages_.size();
    }

    @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
    public List<String> getFirstRunPromptAckedPackagesList() {
        return this.firstRunPromptAckedPackages_;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<AppToWebUserRepository, Builder> implements AppToWebUserRepositoryOrBuilder {
        private Builder() {
            super(AppToWebUserRepository.DEFAULT_INSTANCE);
        }

        public Builder addAllFirstRunPromptAckedPackages(Iterable<String> iterable) {
            copyOnWrite();
            ((AppToWebUserRepository) this.instance).addAllFirstRunPromptAckedPackages(iterable);
            return this;
        }

        public Builder addFirstRunPromptAckedPackages(String str) {
            copyOnWrite();
            ((AppToWebUserRepository) this.instance).addFirstRunPromptAckedPackages(str);
            return this;
        }

        public Builder addFirstRunPromptAckedPackagesBytes(ByteString byteString) {
            copyOnWrite();
            ((AppToWebUserRepository) this.instance).addFirstRunPromptAckedPackagesBytes(byteString);
            return this;
        }

        public Builder clearFirstRunPromptAckedPackages() {
            copyOnWrite();
            ((AppToWebUserRepository) this.instance).clearFirstRunPromptAckedPackages();
            return this;
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
        public String getFirstRunPromptAckedPackages(int i) {
            return ((AppToWebUserRepository) this.instance).getFirstRunPromptAckedPackages(i);
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
        public ByteString getFirstRunPromptAckedPackagesBytes(int i) {
            return ((AppToWebUserRepository) this.instance).getFirstRunPromptAckedPackagesBytes(i);
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
        public int getFirstRunPromptAckedPackagesCount() {
            return ((AppToWebUserRepository) this.instance).getFirstRunPromptAckedPackagesCount();
        }

        @Override // com.android.wm.shell.apptoweb.data.AppToWebUserRepositoryOrBuilder
        public List<String> getFirstRunPromptAckedPackagesList() {
            return Collections.unmodifiableList(((AppToWebUserRepository) this.instance).getFirstRunPromptAckedPackagesList());
        }

        public Builder setFirstRunPromptAckedPackages(int i, String str) {
            copyOnWrite();
            ((AppToWebUserRepository) this.instance).setFirstRunPromptAckedPackages(i, str);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(AppToWebUserRepository appToWebUserRepository) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(appToWebUserRepository);
    }

    public static AppToWebUserRepository parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AppToWebUserRepository parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AppToWebUserRepository parseFrom(ByteString byteString) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AppToWebUserRepository parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AppToWebUserRepository parseFrom(byte[] bArr) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AppToWebUserRepository parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AppToWebUserRepository parseFrom(InputStream inputStream) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AppToWebUserRepository parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AppToWebUserRepository parseFrom(CodedInputStream codedInputStream) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AppToWebUserRepository parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (AppToWebUserRepository) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
