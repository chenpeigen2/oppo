package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Desktop extends GeneratedMessageLite<Desktop, Builder> implements DesktopOrBuilder {
    private static final Desktop DEFAULT_INSTANCE;
    public static final int DESKTOP_ID_FIELD_NUMBER = 2;
    public static final int DISPLAY_ID_FIELD_NUMBER = 1;
    private static volatile Parser<Desktop> PARSER = null;
    public static final int TASKS_BY_TASK_ID_FIELD_NUMBER = 3;
    public static final int UNIQUE_DISPLAY_ID_FIELD_NUMBER = 5;
    public static final int Z_ORDERED_TASKS_FIELD_NUMBER = 4;
    private int bitField0_;
    private int desktopId_;
    private int displayId_;
    private MapFieldLite<Integer, DesktopTask> tasksByTaskId_ = MapFieldLite.emptyMapField();
    private Internal.IntList zOrderedTasks_ = GeneratedMessageLite.emptyIntList();
    private String uniqueDisplayId_ = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.data.persistence.Desktop$1, reason: invalid class name */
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
    final class TasksByTaskIdDefaultEntryHolder {
        static final MapEntryLite<Integer, DesktopTask> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, DesktopTask.getDefaultInstance());

        private TasksByTaskIdDefaultEntryHolder() {
        }
    }

    static {
        Desktop desktop = new Desktop();
        DEFAULT_INSTANCE = desktop;
        GeneratedMessageLite.registerDefaultInstance(Desktop.class, desktop);
    }

    private Desktop() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllZOrderedTasks(Iterable<? extends Integer> iterable) {
        ensureZOrderedTasksIsMutable();
        AbstractMessageLite.addAll(iterable, this.zOrderedTasks_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addZOrderedTasks(int i) {
        ensureZOrderedTasksIsMutable();
        this.zOrderedTasks_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDesktopId() {
        this.bitField0_ &= -3;
        this.desktopId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisplayId() {
        this.bitField0_ &= -2;
        this.displayId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUniqueDisplayId() {
        this.bitField0_ &= -5;
        this.uniqueDisplayId_ = getDefaultInstance().getUniqueDisplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearZOrderedTasks() {
        this.zOrderedTasks_ = GeneratedMessageLite.emptyIntList();
    }

    private void ensureZOrderedTasksIsMutable() {
        Internal.IntList intList = this.zOrderedTasks_;
        if (intList.isModifiable()) {
            return;
        }
        this.zOrderedTasks_ = GeneratedMessageLite.mutableCopy(intList);
    }

    public static Desktop getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Integer, DesktopTask> getMutableTasksByTaskIdMap() {
        return internalGetMutableTasksByTaskId();
    }

    private MapFieldLite<Integer, DesktopTask> internalGetMutableTasksByTaskId() {
        if (!this.tasksByTaskId_.isMutable()) {
            this.tasksByTaskId_ = this.tasksByTaskId_.mutableCopy();
        }
        return this.tasksByTaskId_;
    }

    private MapFieldLite<Integer, DesktopTask> internalGetTasksByTaskId() {
        return this.tasksByTaskId_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Desktop parseDelimitedFrom(InputStream inputStream) {
        return (Desktop) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Desktop parseFrom(ByteBuffer byteBuffer) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Desktop> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDesktopId(int i) {
        this.bitField0_ |= 2;
        this.desktopId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayId(int i) {
        this.bitField0_ |= 1;
        this.displayId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUniqueDisplayId(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.uniqueDisplayId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUniqueDisplayIdBytes(ByteString byteString) {
        this.uniqueDisplayId_ = byteString.toStringUtf8();
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setZOrderedTasks(int i, int i2) {
        ensureZOrderedTasksIsMutable();
        this.zOrderedTasks_.setInt(i, i2);
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public boolean containsTasksByTaskId(int i) {
        return internalGetTasksByTaskId().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Desktop();
            case 2:
                return new Builder(0);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0001\u0000\u0001င\u0000\u0002င\u0001\u00032\u0004\u0016\u0005ဈ\u0002", new Object[]{"bitField0_", "displayId_", "desktopId_", "tasksByTaskId_", TasksByTaskIdDefaultEntryHolder.defaultEntry, "zOrderedTasks_", "uniqueDisplayId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Desktop> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Desktop.class) {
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

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public int getDesktopId() {
        return this.desktopId_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    @Deprecated
    public int getDisplayId() {
        return this.displayId_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    @Deprecated
    public Map<Integer, DesktopTask> getTasksByTaskId() {
        return getTasksByTaskIdMap();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public int getTasksByTaskIdCount() {
        return internalGetTasksByTaskId().size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public Map<Integer, DesktopTask> getTasksByTaskIdMap() {
        return Collections.unmodifiableMap(internalGetTasksByTaskId());
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public DesktopTask getTasksByTaskIdOrDefault(int i, DesktopTask desktopTask) {
        DesktopTask desktopTask2 = internalGetTasksByTaskId().get(Integer.valueOf(i));
        return desktopTask2 != null ? desktopTask2 : desktopTask;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public DesktopTask getTasksByTaskIdOrThrow(int i) {
        DesktopTask desktopTask = internalGetTasksByTaskId().get(Integer.valueOf(i));
        if (desktopTask != null) {
            return desktopTask;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public String getUniqueDisplayId() {
        return this.uniqueDisplayId_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public ByteString getUniqueDisplayIdBytes() {
        return ByteString.copyFromUtf8(this.uniqueDisplayId_);
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public int getZOrderedTasks(int i) {
        return this.zOrderedTasks_.getInt(i);
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public int getZOrderedTasksCount() {
        return this.zOrderedTasks_.size();
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public List<Integer> getZOrderedTasksList() {
        return this.zOrderedTasks_;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public boolean hasDesktopId() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    @Deprecated
    public boolean hasDisplayId() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
    public boolean hasUniqueDisplayId() {
        return (this.bitField0_ & 4) != 0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder extends GeneratedMessageLite.Builder<Desktop, Builder> implements DesktopOrBuilder {
        private Builder() {
            super(Desktop.DEFAULT_INSTANCE);
        }

        public Builder addAllZOrderedTasks(Iterable<? extends Integer> iterable) {
            copyOnWrite();
            ((Desktop) this.instance).addAllZOrderedTasks(iterable);
            return this;
        }

        public Builder addZOrderedTasks(int i) {
            copyOnWrite();
            ((Desktop) this.instance).addZOrderedTasks(i);
            return this;
        }

        public Builder clearDesktopId() {
            copyOnWrite();
            ((Desktop) this.instance).clearDesktopId();
            return this;
        }

        @Deprecated
        public Builder clearDisplayId() {
            copyOnWrite();
            ((Desktop) this.instance).clearDisplayId();
            return this;
        }

        public Builder clearTasksByTaskId() {
            copyOnWrite();
            ((Desktop) this.instance).getMutableTasksByTaskIdMap().clear();
            return this;
        }

        public Builder clearUniqueDisplayId() {
            copyOnWrite();
            ((Desktop) this.instance).clearUniqueDisplayId();
            return this;
        }

        public Builder clearZOrderedTasks() {
            copyOnWrite();
            ((Desktop) this.instance).clearZOrderedTasks();
            return this;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public boolean containsTasksByTaskId(int i) {
            return ((Desktop) this.instance).getTasksByTaskIdMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public int getDesktopId() {
            return ((Desktop) this.instance).getDesktopId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        @Deprecated
        public int getDisplayId() {
            return ((Desktop) this.instance).getDisplayId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        @Deprecated
        public Map<Integer, DesktopTask> getTasksByTaskId() {
            return getTasksByTaskIdMap();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public int getTasksByTaskIdCount() {
            return ((Desktop) this.instance).getTasksByTaskIdMap().size();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public Map<Integer, DesktopTask> getTasksByTaskIdMap() {
            return Collections.unmodifiableMap(((Desktop) this.instance).getTasksByTaskIdMap());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public DesktopTask getTasksByTaskIdOrDefault(int i, DesktopTask desktopTask) {
            Map<Integer, DesktopTask> tasksByTaskIdMap = ((Desktop) this.instance).getTasksByTaskIdMap();
            return tasksByTaskIdMap.containsKey(Integer.valueOf(i)) ? tasksByTaskIdMap.get(Integer.valueOf(i)) : desktopTask;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public DesktopTask getTasksByTaskIdOrThrow(int i) {
            Map<Integer, DesktopTask> tasksByTaskIdMap = ((Desktop) this.instance).getTasksByTaskIdMap();
            if (tasksByTaskIdMap.containsKey(Integer.valueOf(i))) {
                return tasksByTaskIdMap.get(Integer.valueOf(i));
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public String getUniqueDisplayId() {
            return ((Desktop) this.instance).getUniqueDisplayId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public ByteString getUniqueDisplayIdBytes() {
            return ((Desktop) this.instance).getUniqueDisplayIdBytes();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public int getZOrderedTasks(int i) {
            return ((Desktop) this.instance).getZOrderedTasks(i);
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public int getZOrderedTasksCount() {
            return ((Desktop) this.instance).getZOrderedTasksCount();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public List<Integer> getZOrderedTasksList() {
            return Collections.unmodifiableList(((Desktop) this.instance).getZOrderedTasksList());
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public boolean hasDesktopId() {
            return ((Desktop) this.instance).hasDesktopId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        @Deprecated
        public boolean hasDisplayId() {
            return ((Desktop) this.instance).hasDisplayId();
        }

        @Override // com.android.wm.shell.desktopmode.data.persistence.DesktopOrBuilder
        public boolean hasUniqueDisplayId() {
            return ((Desktop) this.instance).hasUniqueDisplayId();
        }

        public Builder putAllTasksByTaskId(Map<Integer, DesktopTask> map) {
            copyOnWrite();
            ((Desktop) this.instance).getMutableTasksByTaskIdMap().putAll(map);
            return this;
        }

        public Builder putTasksByTaskId(int i, DesktopTask desktopTask) {
            desktopTask.getClass();
            copyOnWrite();
            ((Desktop) this.instance).getMutableTasksByTaskIdMap().put(Integer.valueOf(i), desktopTask);
            return this;
        }

        public Builder removeTasksByTaskId(int i) {
            copyOnWrite();
            ((Desktop) this.instance).getMutableTasksByTaskIdMap().remove(Integer.valueOf(i));
            return this;
        }

        public Builder setDesktopId(int i) {
            copyOnWrite();
            ((Desktop) this.instance).setDesktopId(i);
            return this;
        }

        @Deprecated
        public Builder setDisplayId(int i) {
            copyOnWrite();
            ((Desktop) this.instance).setDisplayId(i);
            return this;
        }

        public Builder setUniqueDisplayId(String str) {
            copyOnWrite();
            ((Desktop) this.instance).setUniqueDisplayId(str);
            return this;
        }

        public Builder setUniqueDisplayIdBytes(ByteString byteString) {
            copyOnWrite();
            ((Desktop) this.instance).setUniqueDisplayIdBytes(byteString);
            return this;
        }

        public Builder setZOrderedTasks(int i, int i2) {
            copyOnWrite();
            ((Desktop) this.instance).setZOrderedTasks(i, i2);
            return this;
        }

        public /* synthetic */ Builder(int i) {
            this();
        }
    }

    public static Builder newBuilder(Desktop desktop) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(desktop);
    }

    public static Desktop parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Desktop parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Desktop parseFrom(ByteString byteString) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Desktop parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Desktop parseFrom(byte[] bArr) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Desktop parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Desktop parseFrom(InputStream inputStream) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Desktop parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Desktop parseFrom(CodedInputStream codedInputStream) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Desktop parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Desktop) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
