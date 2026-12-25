package com.android.wm.shell.compatui.impl;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CompatUIEvents implements CompatUIEvent {
    private final int eventId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SizeCompatRestartButtonAppeared extends CompatUIEvents {
        private final int taskId;

        public SizeCompatRestartButtonAppeared(int i) {
            super(0, null);
            this.taskId = i;
        }

        public static /* synthetic */ SizeCompatRestartButtonAppeared copy$default(SizeCompatRestartButtonAppeared sizeCompatRestartButtonAppeared, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = sizeCompatRestartButtonAppeared.taskId;
            }
            return sizeCompatRestartButtonAppeared.copy(i);
        }

        public final int component1() {
            return this.taskId;
        }

        public final SizeCompatRestartButtonAppeared copy(int i) {
            return new SizeCompatRestartButtonAppeared(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SizeCompatRestartButtonAppeared) && this.taskId == ((SizeCompatRestartButtonAppeared) obj).taskId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.taskId, "SizeCompatRestartButtonAppeared(taskId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SizeCompatRestartButtonClicked extends CompatUIEvents {
        private final int taskId;

        public SizeCompatRestartButtonClicked(int i) {
            super(1, null);
            this.taskId = i;
        }

        public static /* synthetic */ SizeCompatRestartButtonClicked copy$default(SizeCompatRestartButtonClicked sizeCompatRestartButtonClicked, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = sizeCompatRestartButtonClicked.taskId;
            }
            return sizeCompatRestartButtonClicked.copy(i);
        }

        public final int component1() {
            return this.taskId;
        }

        public final SizeCompatRestartButtonClicked copy(int i) {
            return new SizeCompatRestartButtonClicked(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SizeCompatRestartButtonClicked) && this.taskId == ((SizeCompatRestartButtonClicked) obj).taskId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public int hashCode() {
            return Integer.hashCode(this.taskId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.taskId, "SizeCompatRestartButtonClicked(taskId=", ")");
        }
    }

    private CompatUIEvents(int i) {
        this.eventId = i;
    }

    @Override // com.android.wm.shell.compatui.api.CompatUIEvent
    public int getEventId() {
        return this.eventId;
    }

    public /* synthetic */ CompatUIEvents(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }
}
