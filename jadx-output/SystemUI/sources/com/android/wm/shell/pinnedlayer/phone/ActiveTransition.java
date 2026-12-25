package com.android.wm.shell.pinnedlayer.phone;

import android.app.TaskInfo;
import android.os.IRemoteCallback;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ActiveTransition {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Pin extends ActiveTransition {
        private final IRemoteCallback resultCallback;
        private final TaskInfo taskInfo;

        public Pin(TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
            super(null);
            this.taskInfo = taskInfo;
            this.resultCallback = iRemoteCallback;
        }

        public static /* synthetic */ Pin copy$default(Pin pin, TaskInfo taskInfo, IRemoteCallback iRemoteCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                taskInfo = pin.taskInfo;
            }
            if ((i & 2) != 0) {
                iRemoteCallback = pin.resultCallback;
            }
            return pin.copy(taskInfo, iRemoteCallback);
        }

        public final TaskInfo component1() {
            return this.taskInfo;
        }

        public final IRemoteCallback component2() {
            return this.resultCallback;
        }

        public final Pin copy(TaskInfo taskInfo, IRemoteCallback iRemoteCallback) {
            return new Pin(taskInfo, iRemoteCallback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return Intrinsics.areEqual(this.taskInfo, pin.taskInfo) && Intrinsics.areEqual(this.resultCallback, pin.resultCallback);
        }

        public final IRemoteCallback getResultCallback() {
            return this.resultCallback;
        }

        @Override // com.android.wm.shell.pinnedlayer.phone.ActiveTransition
        public TaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public int hashCode() {
            int iHashCode = this.taskInfo.hashCode() * 31;
            IRemoteCallback iRemoteCallback = this.resultCallback;
            return iHashCode + (iRemoteCallback == null ? 0 : iRemoteCallback.hashCode());
        }

        public String toString() {
            return "Pin(taskInfo=" + this.taskInfo + ", resultCallback=" + this.resultCallback + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unpin extends ActiveTransition {
        private final TaskInfo taskInfo;

        public Unpin(TaskInfo taskInfo) {
            super(null);
            this.taskInfo = taskInfo;
        }

        public static /* synthetic */ Unpin copy$default(Unpin unpin, TaskInfo taskInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                taskInfo = unpin.taskInfo;
            }
            return unpin.copy(taskInfo);
        }

        public final TaskInfo component1() {
            return this.taskInfo;
        }

        public final Unpin copy(TaskInfo taskInfo) {
            return new Unpin(taskInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unpin) && Intrinsics.areEqual(this.taskInfo, ((Unpin) obj).taskInfo);
        }

        @Override // com.android.wm.shell.pinnedlayer.phone.ActiveTransition
        public TaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public int hashCode() {
            return this.taskInfo.hashCode();
        }

        public String toString() {
            return "Unpin(taskInfo=" + this.taskInfo + ")";
        }
    }

    public /* synthetic */ ActiveTransition(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract TaskInfo getTaskInfo();

    private ActiveTransition() {
    }
}
