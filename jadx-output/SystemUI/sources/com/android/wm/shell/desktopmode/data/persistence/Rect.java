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
public final class Rect extends GeneratedMessageLite<Rect, Builder> implements RectOrBuilder {
    public static final int BOTTOM_FIELD_NUMBER = 4;
    private static final Rect DEFAULT_INSTANCE;
    public static final int LEFT_FIELD_NUMBER = 1;
    private static volatile Parser<Rect> PARSER = null;
    public static final int RIGHT_FIELD_NUMBER = 3;
    public static final int TOP_FIELD_NUMBER = 2;
    private int bitField0_;
    private int bottom_;
    private int left_;
    private int right_;
    private int top_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.Rect$1, reason: invalid class name */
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
        Rect rect = new Rect();
        DEFAULT_INSTANCE = rect;
        GeneratedMessageLite.registerDefaultInstance(Rect.class, rect);
    }

    private Rect() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBottom() {
        this.bitField0_ &= -9;
        this.bottom_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLeft() {
        this.bitField0_ &= -2;
        this.left_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRight() {
        this.bitField0_ &= -5;
        this.right_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTop() {
        this.bitField0_ &= -3;
        this.top_ = 0;
    }

    public static Rect getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Rect parseDelimitedFrom(InputStream inputStream) {
        return (Rect) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Rect parseFrom(ByteBuffer byteBuffer) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Rect> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottom(int i) {
        this.bitField0_ |= 8;
        this.bottom_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLeft(int i) {
        this.bitField0_ |= 1;
        this.left_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRight(int i) {
        this.bitField0_ |= 4;
        this.right_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTop(int i) {
        this.bitField0_ |= 2;
        this.top_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Rect();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"bitField0_", "left_", "top_", "right_", "bottom_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Rect> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Rect.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public int getBottom() {
        return this.bottom_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public int getLeft() {
        return this.left_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public int getRight() {
        return this.right_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public int getTop() {
        return this.top_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public boolean hasBottom() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public boolean hasLeft() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public boolean hasRight() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
    public boolean hasTop() {
        return (this.bitField0_ & 2) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<Rect, Builder> implements RectOrBuilder {
        private Builder() {
            super(Rect.DEFAULT_INSTANCE);
        }

        public Builder clearBottom() {
            copyOnWrite();
            ((Rect) this.instance).clearBottom();
            return this;
        }

        public Builder clearLeft() {
            copyOnWrite();
            ((Rect) this.instance).clearLeft();
            return this;
        }

        public Builder clearRight() {
            copyOnWrite();
            ((Rect) this.instance).clearRight();
            return this;
        }

        public Builder clearTop() {
            copyOnWrite();
            ((Rect) this.instance).clearTop();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public int getBottom() {
            return ((Rect) this.instance).getBottom();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public int getLeft() {
            return ((Rect) this.instance).getLeft();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public int getRight() {
            return ((Rect) this.instance).getRight();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public int getTop() {
            return ((Rect) this.instance).getTop();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public boolean hasBottom() {
            return ((Rect) this.instance).hasBottom();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public boolean hasLeft() {
            return ((Rect) this.instance).hasLeft();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public boolean hasRight() {
            return ((Rect) this.instance).hasRight();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.RectOrBuilder
        public boolean hasTop() {
            return ((Rect) this.instance).hasTop();
        }

        public Builder setBottom(int i) {
            copyOnWrite();
            ((Rect) this.instance).setBottom(i);
            return this;
        }

        public Builder setLeft(int i) {
            copyOnWrite();
            ((Rect) this.instance).setLeft(i);
            return this;
        }

        public Builder setRight(int i) {
            copyOnWrite();
            ((Rect) this.instance).setRight(i);
            return this;
        }

        public Builder setTop(int i) {
            copyOnWrite();
            ((Rect) this.instance).setTop(i);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(Rect rect) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(rect);
    }

    public static Rect parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Rect parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Rect parseFrom(ByteString byteString) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Rect parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Rect parseFrom(byte[] bArr) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Rect parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Rect parseFrom(InputStream inputStream) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Rect parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Rect parseFrom(CodedInputStream codedInputStream) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Rect parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Rect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
