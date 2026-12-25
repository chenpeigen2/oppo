package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RectF extends GeneratedMessageLite<RectF, Builder> implements RectFOrBuilder {
    public static final int BOTTOM_FIELD_NUMBER = 4;
    private static final RectF DEFAULT_INSTANCE;
    public static final int LEFT_FIELD_NUMBER = 1;
    private static volatile Parser<RectF> PARSER = null;
    public static final int RIGHT_FIELD_NUMBER = 3;
    public static final int TOP_FIELD_NUMBER = 2;
    private int bitField0_;
    private float bottom_;
    private float left_;
    private float right_;
    private float top_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.RectF$1, reason: invalid class name */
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
        RectF rectF = new RectF();
        DEFAULT_INSTANCE = rectF;
        GeneratedMessageLite.registerDefaultInstance(RectF.class, rectF);
    }

    private RectF() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBottom() {
        this.bitField0_ &= -9;
        this.bottom_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLeft() {
        this.bitField0_ &= -2;
        this.left_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRight() {
        this.bitField0_ &= -5;
        this.right_ = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTop() {
        this.bitField0_ &= -3;
        this.top_ = 0.0f;
    }

    public static RectF getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static RectF parseDelimitedFrom(InputStream inputStream) {
        return (RectF) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RectF parseFrom(ByteBuffer byteBuffer) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<RectF> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottom(float f) {
        this.bitField0_ |= 8;
        this.bottom_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLeft(float f) {
        this.bitField0_ |= 1;
        this.left_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRight(float f) {
        this.bitField0_ |= 4;
        this.right_ = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTop(float f) {
        this.bitField0_ |= 2;
        this.top_ = f;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new RectF();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"bitField0_", "left_", "top_", "right_", "bottom_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RectF> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (RectF.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public float getBottom() {
        return this.bottom_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public float getLeft() {
        return this.left_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public float getRight() {
        return this.right_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public float getTop() {
        return this.top_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public boolean hasBottom() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public boolean hasLeft() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public boolean hasRight() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
    public boolean hasTop() {
        return (this.bitField0_ & 2) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<RectF, Builder> implements RectFOrBuilder {
        private Builder() {
            super(RectF.DEFAULT_INSTANCE);
        }

        public Builder clearBottom() {
            copyOnWrite();
            ((RectF) this.instance).clearBottom();
            return this;
        }

        public Builder clearLeft() {
            copyOnWrite();
            ((RectF) this.instance).clearLeft();
            return this;
        }

        public Builder clearRight() {
            copyOnWrite();
            ((RectF) this.instance).clearRight();
            return this;
        }

        public Builder clearTop() {
            copyOnWrite();
            ((RectF) this.instance).clearTop();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public float getBottom() {
            return ((RectF) this.instance).getBottom();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public float getLeft() {
            return ((RectF) this.instance).getLeft();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public float getRight() {
            return ((RectF) this.instance).getRight();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public float getTop() {
            return ((RectF) this.instance).getTop();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public boolean hasBottom() {
            return ((RectF) this.instance).hasBottom();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public boolean hasLeft() {
            return ((RectF) this.instance).hasLeft();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public boolean hasRight() {
            return ((RectF) this.instance).hasRight();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectFOrBuilder
        public boolean hasTop() {
            return ((RectF) this.instance).hasTop();
        }

        public Builder setBottom(float f) {
            copyOnWrite();
            ((RectF) this.instance).setBottom(f);
            return this;
        }

        public Builder setLeft(float f) {
            copyOnWrite();
            ((RectF) this.instance).setLeft(f);
            return this;
        }

        public Builder setRight(float f) {
            copyOnWrite();
            ((RectF) this.instance).setRight(f);
            return this;
        }

        public Builder setTop(float f) {
            copyOnWrite();
            ((RectF) this.instance).setTop(f);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(RectF rectF) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(rectF);
    }

    public static RectF parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RectF parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RectF parseFrom(ByteString byteString) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static RectF parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RectF parseFrom(byte[] bArr) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RectF parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RectF parseFrom(InputStream inputStream) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RectF parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RectF parseFrom(CodedInputStream codedInputStream) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RectF parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RectF) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
