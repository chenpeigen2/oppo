package com.android.wm.shell.compatui.impl;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.wm.shell.compatui.api.CompatUIRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CompatUIRequests implements CompatUIRequest {
    private final int requestId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplayCompatShowRestartDialog extends CompatUIRequests {
        private final int taskId;

        public DisplayCompatShowRestartDialog(int i) {
            super(0, null);
            this.taskId = i;
        }

        public static /* synthetic */ DisplayCompatShowRestartDialog copy$default(DisplayCompatShowRestartDialog displayCompatShowRestartDialog, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = displayCompatShowRestartDialog.taskId;
            }
            return displayCompatShowRestartDialog.copy(i);
        }

        public final int component1() {
            return this.taskId;
        }

        public final DisplayCompatShowRestartDialog copy(int i) {
            return new DisplayCompatShowRestartDialog(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayCompatShowRestartDialog) && this.taskId == ((DisplayCompatShowRestartDialog) obj).taskId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.taskId, "DisplayCompatShowRestartDialog(taskId=", ")");
        }
    }

    private CompatUIRequests(int i) {
        this.requestId = i;
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIRequest
    public int getRequestId() {
        return this.requestId;
    }

    public /* synthetic */ CompatUIRequests(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
