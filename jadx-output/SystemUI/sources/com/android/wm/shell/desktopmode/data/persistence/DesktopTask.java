package com.android.wm.shell.desktopmode.data.persistence;

import com.android.wm.shell.desktopmode.data.persistence.Rect;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTask extends GeneratedMessageLite<DesktopTask, Builder> implements DesktopTaskOrBuilder {
    public static final int BOUNDS_BEFORE_SNAP_OR_MAXIMIZE_FIELD_NUMBER = 5;
    private static final DesktopTask DEFAULT_INSTANCE;
    public static final int DESKTOP_TASK_STATE_FIELD_NUMBER = 2;
    public static final int DESKTOP_TASK_TILING_STATE_FIELD_NUMBER = 3;
    private static volatile Parser<DesktopTask> PARSER = null;
    public static final int TASK_BOUNDS_FIELD_NUMBER = 4;
    public static final int TASK_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private Rect boundsBeforeSnapOrMaximize_;
    private int desktopTaskState_;
    private int desktopTaskTilingState_ = 1;
    private Rect taskBounds_;
    private int taskId_;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopTask$1, reason: invalid class name */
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
        DesktopTask desktopTask = new DesktopTask();
        DEFAULT_INSTANCE = desktopTask;
        GeneratedMessageLite.registerDefaultInstance(DesktopTask.class, desktopTask);
    }

    private DesktopTask() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBoundsBeforeSnapOrMaximize() {
        this.boundsBeforeSnapOrMaximize_ = null;
        this.bitField0_ &= -17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDesktopTaskState() {
        this.bitField0_ &= -3;
        this.desktopTaskState_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDesktopTaskTilingState() {
        this.bitField0_ &= -5;
        this.desktopTaskTilingState_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTaskBounds() {
        this.taskBounds_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTaskId() {
        this.bitField0_ &= -2;
        this.taskId_ = 0;
    }

    public static DesktopTask getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBoundsBeforeSnapOrMaximize(Rect rect) {
        rect.getClass();
        Rect rect2 = this.boundsBeforeSnapOrMaximize_;
        if (rect2 == null || rect2 == Rect.getDefaultInstance()) {
            this.boundsBeforeSnapOrMaximize_ = rect;
        } else {
            this.boundsBeforeSnapOrMaximize_ = Rect.newBuilder(this.boundsBeforeSnapOrMaximize_).mergeFrom((Rect.Builder) rect).buildPartial();
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTaskBounds(Rect rect) {
        rect.getClass();
        Rect rect2 = this.taskBounds_;
        if (rect2 == null || rect2 == Rect.getDefaultInstance()) {
            this.taskBounds_ = rect;
        } else {
            this.taskBounds_ = Rect.newBuilder(this.taskBounds_).mergeFrom((Rect.Builder) rect).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static DesktopTask parseDelimitedFrom(InputStream inputStream) {
        return (DesktopTask) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopTask parseFrom(ByteBuffer byteBuffer) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DesktopTask> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBoundsBeforeSnapOrMaximize(Rect rect) {
        rect.getClass();
        this.boundsBeforeSnapOrMaximize_ = rect;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDesktopTaskState(DesktopTaskState desktopTaskState) {
        this.desktopTaskState_ = desktopTaskState.getNumber();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDesktopTaskTilingState(DesktopTaskTilingState desktopTaskTilingState) {
        this.desktopTaskTilingState_ = desktopTaskTilingState.getNumber();
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTaskBounds(Rect rect) {
        rect.getClass();
        this.taskBounds_ = rect;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTaskId(int i) {
        this.bitField0_ |= 1;
        this.taskId_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DesktopTask();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "taskId_", "desktopTaskState_", DesktopTaskState.internalGetVerifier(), "desktopTaskTilingState_", DesktopTaskTilingState.internalGetVerifier(), "taskBounds_", "boundsBeforeSnapOrMaximize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DesktopTask> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopTask.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public Rect getBoundsBeforeSnapOrMaximize() {
        Rect rect = this.boundsBeforeSnapOrMaximize_;
        return rect == null ? Rect.getDefaultInstance() : rect;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public DesktopTaskState getDesktopTaskState() {
        DesktopTaskState desktopTaskStateForNumber = DesktopTaskState.forNumber(this.desktopTaskState_);
        return desktopTaskStateForNumber == null ? DesktopTaskState.VISIBLE : desktopTaskStateForNumber;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public DesktopTaskTilingState getDesktopTaskTilingState() {
        DesktopTaskTilingState desktopTaskTilingStateForNumber = DesktopTaskTilingState.forNumber(this.desktopTaskTilingState_);
        return desktopTaskTilingStateForNumber == null ? DesktopTaskTilingState.NONE : desktopTaskTilingStateForNumber;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public Rect getTaskBounds() {
        Rect rect = this.taskBounds_;
        return rect == null ? Rect.getDefaultInstance() : rect;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public int getTaskId() {
        return this.taskId_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public boolean hasBoundsBeforeSnapOrMaximize() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public boolean hasDesktopTaskState() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public boolean hasDesktopTaskTilingState() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public boolean hasTaskBounds() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
    public boolean hasTaskId() {
        return (this.bitField0_ & 1) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<DesktopTask, Builder> implements DesktopTaskOrBuilder {
        private Builder() {
            super(DesktopTask.DEFAULT_INSTANCE);
        }

        public Builder clearBoundsBeforeSnapOrMaximize() {
            copyOnWrite();
            ((DesktopTask) this.instance).clearBoundsBeforeSnapOrMaximize();
            return this;
        }

        public Builder clearDesktopTaskState() {
            copyOnWrite();
            ((DesktopTask) this.instance).clearDesktopTaskState();
            return this;
        }

        public Builder clearDesktopTaskTilingState() {
            copyOnWrite();
            ((DesktopTask) this.instance).clearDesktopTaskTilingState();
            return this;
        }

        public Builder clearTaskBounds() {
            copyOnWrite();
            ((DesktopTask) this.instance).clearTaskBounds();
            return this;
        }

        public Builder clearTaskId() {
            copyOnWrite();
            ((DesktopTask) this.instance).clearTaskId();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public Rect getBoundsBeforeSnapOrMaximize() {
            return ((DesktopTask) this.instance).getBoundsBeforeSnapOrMaximize();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public DesktopTaskState getDesktopTaskState() {
            return ((DesktopTask) this.instance).getDesktopTaskState();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public DesktopTaskTilingState getDesktopTaskTilingState() {
            return ((DesktopTask) this.instance).getDesktopTaskTilingState();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public Rect getTaskBounds() {
            return ((DesktopTask) this.instance).getTaskBounds();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public int getTaskId() {
            return ((DesktopTask) this.instance).getTaskId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public boolean hasBoundsBeforeSnapOrMaximize() {
            return ((DesktopTask) this.instance).hasBoundsBeforeSnapOrMaximize();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public boolean hasDesktopTaskState() {
            return ((DesktopTask) this.instance).hasDesktopTaskState();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public boolean hasDesktopTaskTilingState() {
            return ((DesktopTask) this.instance).hasDesktopTaskTilingState();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public boolean hasTaskBounds() {
            return ((DesktopTask) this.instance).hasTaskBounds();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopTaskOrBuilder
        public boolean hasTaskId() {
            return ((DesktopTask) this.instance).hasTaskId();
        }

        public Builder mergeBoundsBeforeSnapOrMaximize(Rect rect) {
            copyOnWrite();
            ((DesktopTask) this.instance).mergeBoundsBeforeSnapOrMaximize(rect);
            return this;
        }

        public Builder mergeTaskBounds(Rect rect) {
            copyOnWrite();
            ((DesktopTask) this.instance).mergeTaskBounds(rect);
            return this;
        }

        public Builder setBoundsBeforeSnapOrMaximize(Rect.Builder builder) {
            copyOnWrite();
            ((DesktopTask) this.instance).setBoundsBeforeSnapOrMaximize(builder.build());
            return this;
        }

        public Builder setDesktopTaskState(DesktopTaskState desktopTaskState) {
            copyOnWrite();
            ((DesktopTask) this.instance).setDesktopTaskState(desktopTaskState);
            return this;
        }

        public Builder setDesktopTaskTilingState(DesktopTaskTilingState desktopTaskTilingState) {
            copyOnWrite();
            ((DesktopTask) this.instance).setDesktopTaskTilingState(desktopTaskTilingState);
            return this;
        }

        public Builder setTaskBounds(Rect.Builder builder) {
            copyOnWrite();
            ((DesktopTask) this.instance).setTaskBounds(builder.build());
            return this;
        }

        public Builder setTaskId(int i) {
            copyOnWrite();
            ((DesktopTask) this.instance).setTaskId(i);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }

        public Builder setBoundsBeforeSnapOrMaximize(Rect rect) {
            copyOnWrite();
            ((DesktopTask) this.instance).setBoundsBeforeSnapOrMaximize(rect);
            return this;
        }

        public Builder setTaskBounds(Rect rect) {
            copyOnWrite();
            ((DesktopTask) this.instance).setTaskBounds(rect);
            return this;
        }
    }

    public static Builder newBuilder(DesktopTask desktopTask) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(desktopTask);
    }

    public static DesktopTask parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopTask parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DesktopTask parseFrom(ByteString byteString) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DesktopTask parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DesktopTask parseFrom(byte[] bArr) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DesktopTask parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DesktopTask parseFrom(InputStream inputStream) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DesktopTask parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DesktopTask parseFrom(CodedInputStream codedInputStream) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DesktopTask parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (DesktopTask) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
