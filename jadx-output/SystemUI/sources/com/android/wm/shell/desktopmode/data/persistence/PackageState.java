package com.android.wm.shell.desktopmode.data.persistence;

import com.android.wm.shell.desktopmode.data.persistence.RectF;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PackageState extends GeneratedMessageLite<PackageState, Builder> implements PackageStateOrBuilder {
    private static final PackageState DEFAULT_INSTANCE;
    private static volatile Parser<PackageState> PARSER = null;
    public static final int REMEMBERED_BOUNDS_RATIO_FIELD_NUMBER = 1;
    private int bitField0_;
    private RectF rememberedBoundsRatio_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.PackageState$1, reason: invalid class name */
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
        PackageState packageState = new PackageState();
        DEFAULT_INSTANCE = packageState;
        GeneratedMessageLite.registerDefaultInstance(PackageState.class, packageState);
    }

    private PackageState() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRememberedBoundsRatio() {
        this.rememberedBoundsRatio_ = null;
        this.bitField0_ &= -2;
    }

    public static PackageState getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRememberedBoundsRatio(RectF rectF) {
        rectF.getClass();
        RectF rectF2 = this.rememberedBoundsRatio_;
        if (rectF2 == null || rectF2 == RectF.getDefaultInstance()) {
            this.rememberedBoundsRatio_ = rectF;
        } else {
            this.rememberedBoundsRatio_ = RectF.newBuilder(this.rememberedBoundsRatio_).mergeFrom((RectF.Builder) rectF).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static PackageState parseDelimitedFrom(InputStream inputStream) {
        return (PackageState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PackageState parseFrom(ByteBuffer byteBuffer) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<PackageState> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRememberedBoundsRatio(RectF rectF) {
        rectF.getClass();
        this.rememberedBoundsRatio_ = rectF;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new PackageState();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "rememberedBoundsRatio_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PackageState> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PackageState.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.PackageStateOrBuilder
    public RectF getRememberedBoundsRatio() {
        RectF rectF = this.rememberedBoundsRatio_;
        return rectF == null ? RectF.getDefaultInstance() : rectF;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.PackageStateOrBuilder
    public boolean hasRememberedBoundsRatio() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<PackageState, Builder> implements PackageStateOrBuilder {
        private Builder() {
            super(PackageState.DEFAULT_INSTANCE);
        }

        public Builder clearRememberedBoundsRatio() {
            copyOnWrite();
            ((PackageState) this.instance).clearRememberedBoundsRatio();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PackageStateOrBuilder
        public RectF getRememberedBoundsRatio() {
            return ((PackageState) this.instance).getRememberedBoundsRatio();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.PackageStateOrBuilder
        public boolean hasRememberedBoundsRatio() {
            return ((PackageState) this.instance).hasRememberedBoundsRatio();
        }

        public Builder mergeRememberedBoundsRatio(RectF rectF) {
            copyOnWrite();
            ((PackageState) this.instance).mergeRememberedBoundsRatio(rectF);
            return this;
        }

        public Builder setRememberedBoundsRatio(RectF.Builder builder) {
            copyOnWrite();
            ((PackageState) this.instance).setRememberedBoundsRatio(builder.build());
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }

        public Builder setRememberedBoundsRatio(RectF rectF) {
            copyOnWrite();
            ((PackageState) this.instance).setRememberedBoundsRatio(rectF);
            return this;
        }
    }

    public static Builder newBuilder(PackageState packageState) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(packageState);
    }

    public static PackageState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PackageState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PackageState parseFrom(ByteString byteString) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PackageState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PackageState parseFrom(byte[] bArr) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PackageState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PackageState parseFrom(InputStream inputStream) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PackageState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PackageState parseFrom(CodedInputStream codedInputStream) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PackageState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (PackageState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
