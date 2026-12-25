package com.android.wm.shell.desktopmode.multidesks;

import android.graphics.Rect;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.IBinder;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DeskTransition {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AddTaskToDesk implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final boolean minimized;
        private final Rect taskBounds;
        private final int taskId;
        private final IBinder token;
        private final int userId;

        public AddTaskToDesk(IBinder iBinder, int i, int i2, int i3, int i4, Rect rect, boolean z) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.taskId = i4;
            this.taskBounds = rect;
            this.minimized = z;
        }

        public static /* synthetic */ AddTaskToDesk copy$default(AddTaskToDesk addTaskToDesk, IBinder iBinder, int i, int i2, int i3, int i4, Rect rect, boolean z, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                iBinder = addTaskToDesk.token;
            }
            if ((i5 & 2) != 0) {
                i = addTaskToDesk.userId;
            }
            if ((i5 & 4) != 0) {
                i2 = addTaskToDesk.displayId;
            }
            if ((i5 & 8) != 0) {
                i3 = addTaskToDesk.deskId;
            }
            if ((i5 & 16) != 0) {
                i4 = addTaskToDesk.taskId;
            }
            if ((i5 & 32) != 0) {
                rect = addTaskToDesk.taskBounds;
            }
            if ((i5 & 64) != 0) {
                z = addTaskToDesk.minimized;
            }
            Rect rect2 = rect;
            boolean z2 = z;
            int i6 = i4;
            int i7 = i2;
            return addTaskToDesk.copy(iBinder, i, i7, i3, i6, rect2, z2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final int component4() {
            return this.deskId;
        }

        public final int component5() {
            return this.taskId;
        }

        public final Rect component6() {
            return this.taskBounds;
        }

        public final boolean component7() {
            return this.minimized;
        }

        public final AddTaskToDesk copy(IBinder iBinder, int i, int i2, int i3, int i4, Rect rect, boolean z) {
            return new AddTaskToDesk(iBinder, i, i2, i3, i4, rect, z);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, 0, null, false, 126, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddTaskToDesk)) {
                return false;
            }
            AddTaskToDesk addTaskToDesk = (AddTaskToDesk) obj;
            return Intrinsics.areEqual(this.token, addTaskToDesk.token) && this.userId == addTaskToDesk.userId && this.displayId == addTaskToDesk.displayId && this.deskId == addTaskToDesk.deskId && this.taskId == addTaskToDesk.taskId && Intrinsics.areEqual(this.taskBounds, addTaskToDesk.taskBounds) && this.minimized == addTaskToDesk.minimized;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final boolean getMinimized() {
            return this.minimized;
        }

        public final Rect getTaskBounds() {
            return this.taskBounds;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31);
            Rect rect = this.taskBounds;
            return Boolean.hashCode(this.minimized) + ((iM + (rect == null ? 0 : rect.hashCode())) * 31);
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.displayId;
            int i3 = this.deskId;
            int i4 = this.taskId;
            Rect rect = this.taskBounds;
            boolean z = this.minimized;
            StringBuilder sb = new StringBuilder("AddTaskToDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", displayId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", deskId=", ", taskId=", sb);
            sb.append(i4);
            sb.append(", taskBounds=");
            sb.append(rect);
            sb.append(", minimized=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChangeDeskDisplay implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final IBinder token;
        private final String uniqueDisplayId;
        private final int userId;

        public ChangeDeskDisplay(IBinder iBinder, int i, int i2, int i3, String str) {
            this.token = iBinder;
            this.userId = i;
            this.deskId = i2;
            this.displayId = i3;
            this.uniqueDisplayId = str;
        }

        public static /* synthetic */ ChangeDeskDisplay copy$default(ChangeDeskDisplay changeDeskDisplay, IBinder iBinder, int i, int i2, int i3, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                iBinder = changeDeskDisplay.token;
            }
            if ((i4 & 2) != 0) {
                i = changeDeskDisplay.userId;
            }
            if ((i4 & 4) != 0) {
                i2 = changeDeskDisplay.deskId;
            }
            if ((i4 & 8) != 0) {
                i3 = changeDeskDisplay.displayId;
            }
            if ((i4 & 16) != 0) {
                str = changeDeskDisplay.uniqueDisplayId;
            }
            String str2 = str;
            int i5 = i2;
            return changeDeskDisplay.copy(iBinder, i, i5, i3, str2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.deskId;
        }

        public final int component4() {
            return this.displayId;
        }

        public final String component5() {
            return this.uniqueDisplayId;
        }

        public final ChangeDeskDisplay copy(IBinder iBinder, int i, int i2, int i3, String str) {
            return new ChangeDeskDisplay(iBinder, i, i2, i3, str);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, null, 30, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChangeDeskDisplay)) {
                return false;
            }
            ChangeDeskDisplay changeDeskDisplay = (ChangeDeskDisplay) obj;
            return Intrinsics.areEqual(this.token, changeDeskDisplay.token) && this.userId == changeDeskDisplay.userId && this.deskId == changeDeskDisplay.deskId && this.displayId == changeDeskDisplay.displayId && Intrinsics.areEqual(this.uniqueDisplayId, changeDeskDisplay.uniqueDisplayId);
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        public final String getUniqueDisplayId() {
            return this.uniqueDisplayId;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31);
            String str = this.uniqueDisplayId;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.deskId;
            int i3 = this.displayId;
            String str = this.uniqueDisplayId;
            StringBuilder sb = new StringBuilder("ChangeDeskDisplay(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", deskId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", displayId=", ", uniqueDisplayId=", sb);
            return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveDisplay implements DeskTransition {
        private final int displayId;
        private final IBinder token;
        private final int userId;

        public RemoveDisplay(IBinder iBinder, int i, int i2) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
        }

        public static /* synthetic */ RemoveDisplay copy$default(RemoveDisplay removeDisplay, IBinder iBinder, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                iBinder = removeDisplay.token;
            }
            if ((i3 & 2) != 0) {
                i = removeDisplay.userId;
            }
            if ((i3 & 4) != 0) {
                i2 = removeDisplay.displayId;
            }
            return removeDisplay.copy(iBinder, i, i2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final RemoveDisplay copy(IBinder iBinder, int i, int i2) {
            return new RemoveDisplay(iBinder, i, i2);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 6, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoveDisplay)) {
                return false;
            }
            RemoveDisplay removeDisplay = (RemoveDisplay) obj;
            return Intrinsics.areEqual(this.token, removeDisplay.token) && this.userId == removeDisplay.userId && this.displayId == removeDisplay.displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return Integer.hashCode(this.displayId) + MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31);
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.displayId;
            StringBuilder sb = new StringBuilder("RemoveDisplay(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", displayId=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(i2, ")", sb);
        }
    }

    DeskTransition copyWithToken(IBinder iBinder);

    IBinder getToken();

    int getUserId();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActivateDesk implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final DesktopModeEventLogger.Companion.EnterReason enterReason;
        private Function0 runOnTransitEnd;
        private final IBinder token;
        private final int userId;

        public ActivateDesk(IBinder iBinder, int i, int i2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.enterReason = enterReason;
        }

        public static /* synthetic */ ActivateDesk copy$default(ActivateDesk activateDesk, IBinder iBinder, int i, int i2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                iBinder = activateDesk.token;
            }
            if ((i4 & 2) != 0) {
                i = activateDesk.userId;
            }
            if ((i4 & 4) != 0) {
                i2 = activateDesk.displayId;
            }
            if ((i4 & 8) != 0) {
                i3 = activateDesk.deskId;
            }
            if ((i4 & 16) != 0) {
                enterReason = activateDesk.enterReason;
            }
            DesktopModeEventLogger.Companion.EnterReason enterReason2 = enterReason;
            int i5 = i2;
            return activateDesk.copy(iBinder, i, i5, i3, enterReason2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final int component4() {
            return this.deskId;
        }

        public final DesktopModeEventLogger.Companion.EnterReason component5() {
            return this.enterReason;
        }

        public final ActivateDesk copy(IBinder iBinder, int i, int i2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason) {
            return new ActivateDesk(iBinder, i, i2, i3, enterReason);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, null, 30, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActivateDesk)) {
                return false;
            }
            ActivateDesk activateDesk = (ActivateDesk) obj;
            return Intrinsics.areEqual(this.token, activateDesk.token) && this.userId == activateDesk.userId && this.displayId == activateDesk.displayId && this.deskId == activateDesk.deskId && this.enterReason == activateDesk.enterReason;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesktopModeEventLogger.Companion.EnterReason getEnterReason() {
            return this.enterReason;
        }

        public final Function0 getRunOnTransitEnd() {
            return this.runOnTransitEnd;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return this.enterReason.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31);
        }

        public final void setRunOnTransitEnd(Function0 function0) {
            this.runOnTransitEnd = function0;
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.displayId;
            int i3 = this.deskId;
            DesktopModeEventLogger.Companion.EnterReason enterReason = this.enterReason;
            StringBuilder sb = new StringBuilder("ActivateDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", displayId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", deskId=", ", enterReason=", sb);
            sb.append(enterReason);
            sb.append(")");
            return sb.toString();
        }

        public ActivateDesk(IBinder iBinder, int i, int i2, int i3, DesktopModeEventLogger.Companion.EnterReason enterReason, Function0 function0) {
            this(iBinder, i, i2, i3, enterReason);
            this.runOnTransitEnd = function0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActivateDeskWithTask implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final DesktopModeEventLogger.Companion.EnterReason enterReason;
        private final int enterTaskId;
        private Function0 runOnTransitEnd;
        private final IBinder token;
        private final int userId;

        public ActivateDeskWithTask(IBinder iBinder, int i, int i2, int i3, int i4, DesktopModeEventLogger.Companion.EnterReason enterReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.enterTaskId = i4;
            this.enterReason = enterReason;
        }

        public static /* synthetic */ ActivateDeskWithTask copy$default(ActivateDeskWithTask activateDeskWithTask, IBinder iBinder, int i, int i2, int i3, int i4, DesktopModeEventLogger.Companion.EnterReason enterReason, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                iBinder = activateDeskWithTask.token;
            }
            if ((i5 & 2) != 0) {
                i = activateDeskWithTask.userId;
            }
            if ((i5 & 4) != 0) {
                i2 = activateDeskWithTask.displayId;
            }
            if ((i5 & 8) != 0) {
                i3 = activateDeskWithTask.deskId;
            }
            if ((i5 & 16) != 0) {
                i4 = activateDeskWithTask.enterTaskId;
            }
            if ((i5 & 32) != 0) {
                enterReason = activateDeskWithTask.enterReason;
            }
            int i6 = i4;
            DesktopModeEventLogger.Companion.EnterReason enterReason2 = enterReason;
            return activateDeskWithTask.copy(iBinder, i, i2, i3, i6, enterReason2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final int component4() {
            return this.deskId;
        }

        public final int component5() {
            return this.enterTaskId;
        }

        public final DesktopModeEventLogger.Companion.EnterReason component6() {
            return this.enterReason;
        }

        public final ActivateDeskWithTask copy(IBinder iBinder, int i, int i2, int i3, int i4, DesktopModeEventLogger.Companion.EnterReason enterReason) {
            return new ActivateDeskWithTask(iBinder, i, i2, i3, i4, enterReason);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, 0, null, 62, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActivateDeskWithTask)) {
                return false;
            }
            ActivateDeskWithTask activateDeskWithTask = (ActivateDeskWithTask) obj;
            return Intrinsics.areEqual(this.token, activateDeskWithTask.token) && this.userId == activateDeskWithTask.userId && this.displayId == activateDeskWithTask.displayId && this.deskId == activateDeskWithTask.deskId && this.enterTaskId == activateDeskWithTask.enterTaskId && this.enterReason == activateDeskWithTask.enterReason;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesktopModeEventLogger.Companion.EnterReason getEnterReason() {
            return this.enterReason;
        }

        public final int getEnterTaskId() {
            return this.enterTaskId;
        }

        public final Function0 getRunOnTransitEnd() {
            return this.runOnTransitEnd;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return this.enterReason.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.enterTaskId, MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31);
        }

        public final void setRunOnTransitEnd(Function0 function0) {
            this.runOnTransitEnd = function0;
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.displayId;
            int i3 = this.deskId;
            int i4 = this.enterTaskId;
            DesktopModeEventLogger.Companion.EnterReason enterReason = this.enterReason;
            StringBuilder sb = new StringBuilder("ActivateDeskWithTask(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", displayId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", deskId=", ", enterTaskId=", sb);
            sb.append(i4);
            sb.append(", enterReason=");
            sb.append(enterReason);
            sb.append(")");
            return sb.toString();
        }

        public ActivateDeskWithTask(IBinder iBinder, int i, int i2, int i3, int i4, DesktopModeEventLogger.Companion.EnterReason enterReason, Function0 function0) {
            this(iBinder, i, i2, i3, i4, enterReason);
            this.runOnTransitEnd = function0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeactivateDesk implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final DesktopModeEventLogger.Companion.ExitReason exitReason;
        private Function0 runOnTransitEnd;
        private final boolean switchingUser;
        private final IBinder token;
        private final int userId;

        public DeactivateDesk(IBinder iBinder, int i, int i2, int i3, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            this.token = iBinder;
            this.userId = i;
            this.deskId = i2;
            this.displayId = i3;
            this.switchingUser = z;
            this.exitReason = exitReason;
        }

        public static /* synthetic */ DeactivateDesk copy$default(DeactivateDesk deactivateDesk, IBinder iBinder, int i, int i2, int i3, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                iBinder = deactivateDesk.token;
            }
            if ((i4 & 2) != 0) {
                i = deactivateDesk.userId;
            }
            if ((i4 & 4) != 0) {
                i2 = deactivateDesk.deskId;
            }
            if ((i4 & 8) != 0) {
                i3 = deactivateDesk.displayId;
            }
            if ((i4 & 16) != 0) {
                z = deactivateDesk.switchingUser;
            }
            if ((i4 & 32) != 0) {
                exitReason = deactivateDesk.exitReason;
            }
            boolean z2 = z;
            DesktopModeEventLogger.Companion.ExitReason exitReason2 = exitReason;
            return deactivateDesk.copy(iBinder, i, i2, i3, z2, exitReason2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.deskId;
        }

        public final int component4() {
            return this.displayId;
        }

        public final boolean component5() {
            return this.switchingUser;
        }

        public final DesktopModeEventLogger.Companion.ExitReason component6() {
            return this.exitReason;
        }

        public final DeactivateDesk copy(IBinder iBinder, int i, int i2, int i3, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            return new DeactivateDesk(iBinder, i, i2, i3, z, exitReason);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, false, null, 62, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeactivateDesk)) {
                return false;
            }
            DeactivateDesk deactivateDesk = (DeactivateDesk) obj;
            return Intrinsics.areEqual(this.token, deactivateDesk.token) && this.userId == deactivateDesk.userId && this.deskId == deactivateDesk.deskId && this.displayId == deactivateDesk.displayId && this.switchingUser == deactivateDesk.switchingUser && this.exitReason == deactivateDesk.exitReason;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesktopModeEventLogger.Companion.ExitReason getExitReason() {
            return this.exitReason;
        }

        public final Function0 getRunOnTransitEnd() {
            return this.runOnTransitEnd;
        }

        public final boolean getSwitchingUser() {
            return this.switchingUser;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            return this.exitReason.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31), 31, this.switchingUser);
        }

        public final void setRunOnTransitEnd(Function0 function0) {
            this.runOnTransitEnd = function0;
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.deskId;
            int i3 = this.displayId;
            boolean z = this.switchingUser;
            DesktopModeEventLogger.Companion.ExitReason exitReason = this.exitReason;
            StringBuilder sb = new StringBuilder("DeactivateDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", deskId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", displayId=", ", switchingUser=", sb);
            sb.append(z);
            sb.append(", exitReason=");
            sb.append(exitReason);
            sb.append(")");
            return sb.toString();
        }

        public DeactivateDesk(IBinder iBinder, int i, int i2, int i3, boolean z, DesktopModeEventLogger.Companion.ExitReason exitReason, Function0 function0) {
            this(iBinder, i, i2, i3, z, exitReason);
            this.runOnTransitEnd = function0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveDesk implements DeskTransition {
        private final int deskId;
        private final int displayId;
        private final DesktopModeEventLogger.Companion.ExitReason exitReason;
        private final OnDeskRemovedListener onDeskRemovedListener;
        private Function0 runOnTransitEnd;
        private final Set<Integer> tasks;
        private final IBinder token;
        private final int userId;

        public RemoveDesk(IBinder iBinder, int i, int i2, int i3, Set<Integer> set, OnDeskRemovedListener onDeskRemovedListener, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            this.token = iBinder;
            this.userId = i;
            this.displayId = i2;
            this.deskId = i3;
            this.tasks = set;
            this.onDeskRemovedListener = onDeskRemovedListener;
            this.exitReason = exitReason;
        }

        public static /* synthetic */ RemoveDesk copy$default(RemoveDesk removeDesk, IBinder iBinder, int i, int i2, int i3, Set set, OnDeskRemovedListener onDeskRemovedListener, DesktopModeEventLogger.Companion.ExitReason exitReason, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                iBinder = removeDesk.token;
            }
            if ((i4 & 2) != 0) {
                i = removeDesk.userId;
            }
            if ((i4 & 4) != 0) {
                i2 = removeDesk.displayId;
            }
            if ((i4 & 8) != 0) {
                i3 = removeDesk.deskId;
            }
            if ((i4 & 16) != 0) {
                set = removeDesk.tasks;
            }
            if ((i4 & 32) != 0) {
                onDeskRemovedListener = removeDesk.onDeskRemovedListener;
            }
            if ((i4 & 64) != 0) {
                exitReason = removeDesk.exitReason;
            }
            OnDeskRemovedListener onDeskRemovedListener2 = onDeskRemovedListener;
            DesktopModeEventLogger.Companion.ExitReason exitReason2 = exitReason;
            Set set2 = set;
            int i5 = i2;
            return removeDesk.copy(iBinder, i, i5, i3, set2, onDeskRemovedListener2, exitReason2);
        }

        public final IBinder component1() {
            return this.token;
        }

        public final int component2() {
            return this.userId;
        }

        public final int component3() {
            return this.displayId;
        }

        public final int component4() {
            return this.deskId;
        }

        public final Set<Integer> component5() {
            return this.tasks;
        }

        public final OnDeskRemovedListener component6() {
            return this.onDeskRemovedListener;
        }

        public final DesktopModeEventLogger.Companion.ExitReason component7() {
            return this.exitReason;
        }

        public final RemoveDesk copy(IBinder iBinder, int i, int i2, int i3, Set<Integer> set, OnDeskRemovedListener onDeskRemovedListener, DesktopModeEventLogger.Companion.ExitReason exitReason) {
            return new RemoveDesk(iBinder, i, i2, i3, set, onDeskRemovedListener, exitReason);
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public DeskTransition copyWithToken(IBinder iBinder) {
            return copy$default(this, iBinder, 0, 0, 0, null, null, null, 126, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoveDesk)) {
                return false;
            }
            RemoveDesk removeDesk = (RemoveDesk) obj;
            return Intrinsics.areEqual(this.token, removeDesk.token) && this.userId == removeDesk.userId && this.displayId == removeDesk.displayId && this.deskId == removeDesk.deskId && Intrinsics.areEqual(this.tasks, removeDesk.tasks) && Intrinsics.areEqual(this.onDeskRemovedListener, removeDesk.onDeskRemovedListener) && this.exitReason == removeDesk.exitReason;
        }

        public final int getDeskId() {
            return this.deskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final DesktopModeEventLogger.Companion.ExitReason getExitReason() {
            return this.exitReason;
        }

        public final OnDeskRemovedListener getOnDeskRemovedListener() {
            return this.onDeskRemovedListener;
        }

        public final Function0 getRunOnTransitEnd() {
            return this.runOnTransitEnd;
        }

        public final Set<Integer> getTasks() {
            return this.tasks;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public IBinder getToken() {
            return this.token;
        }

        @Override // com.android.wm.shell.desktopmode.multidesks.DeskTransition
        public int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            int iHashCode = (this.tasks.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.deskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, this.token.hashCode() * 31, 31), 31), 31)) * 31;
            OnDeskRemovedListener onDeskRemovedListener = this.onDeskRemovedListener;
            return this.exitReason.hashCode() + ((iHashCode + (onDeskRemovedListener == null ? 0 : onDeskRemovedListener.hashCode())) * 31);
        }

        public final void setRunOnTransitEnd(Function0 function0) {
            this.runOnTransitEnd = function0;
        }

        public String toString() {
            IBinder iBinder = this.token;
            int i = this.userId;
            int i2 = this.displayId;
            int i3 = this.deskId;
            Set<Integer> set = this.tasks;
            OnDeskRemovedListener onDeskRemovedListener = this.onDeskRemovedListener;
            DesktopModeEventLogger.Companion.ExitReason exitReason = this.exitReason;
            StringBuilder sb = new StringBuilder("RemoveDesk(token=");
            sb.append(iBinder);
            sb.append(", userId=");
            sb.append(i);
            sb.append(", displayId=");
            RectList$$ExternalSyntheticOutline0.m(i2, i3, ", deskId=", ", tasks=", sb);
            sb.append(set);
            sb.append(", onDeskRemovedListener=");
            sb.append(onDeskRemovedListener);
            sb.append(", exitReason=");
            sb.append(exitReason);
            sb.append(")");
            return sb.toString();
        }

        public RemoveDesk(IBinder iBinder, int i, int i2, int i3, Set<Integer> set, OnDeskRemovedListener onDeskRemovedListener, DesktopModeEventLogger.Companion.ExitReason exitReason, Function0 function0) {
            this(iBinder, i, i2, i3, set, onDeskRemovedListener, exitReason);
            this.runOnTransitEnd = function0;
        }
    }
}
