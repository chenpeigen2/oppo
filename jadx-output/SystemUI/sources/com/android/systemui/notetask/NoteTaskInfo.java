package com.android.systemui.notetask;

import android.os.UserHandle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.notetask.NoteTaskLaunchMode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskInfo {
    private final NoteTaskEntryPoint entryPoint;
    public final boolean isKeyguardLocked;
    private final NoteTaskLaunchMode launchMode;
    private final String packageName;
    public final int uid;
    private final UserHandle user;

    public NoteTaskInfo(String str, int i, UserHandle userHandle, NoteTaskEntryPoint noteTaskEntryPoint, boolean z) {
        this.packageName = str;
        this.uid = i;
        this.user = userHandle;
        this.entryPoint = noteTaskEntryPoint;
        this.isKeyguardLocked = z;
        this.launchMode = (z || noteTaskEntryPoint == NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT_LAUNCH_IN_ACTIVITY) ? NoteTaskLaunchMode.Activity.INSTANCE : noteTaskEntryPoint == NoteTaskEntryPoint.QS_NOTES_TILE ? new NoteTaskLaunchMode.AppBubble(NoteTaskBubbleExpandBehavior.KEEP_IF_EXPANDED) : new NoteTaskLaunchMode.AppBubble(NoteTaskBubbleExpandBehavior.DEFAULT);
    }

    public final String component1() {
        return this.packageName;
    }

    public final UserHandle component3() {
        return this.user;
    }

    public final NoteTaskEntryPoint component4() {
        return this.entryPoint;
    }

    public final NoteTaskInfo copy(String str, int i, UserHandle userHandle, NoteTaskEntryPoint noteTaskEntryPoint, boolean z) {
        return new NoteTaskInfo(str, i, userHandle, noteTaskEntryPoint, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteTaskInfo)) {
            return false;
        }
        NoteTaskInfo noteTaskInfo = (NoteTaskInfo) obj;
        return Intrinsics.areEqual(this.packageName, noteTaskInfo.packageName) && this.uid == noteTaskInfo.uid && Intrinsics.areEqual(this.user, noteTaskInfo.user) && this.entryPoint == noteTaskInfo.entryPoint && this.isKeyguardLocked == noteTaskInfo.isKeyguardLocked;
    }

    public final NoteTaskEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    public final NoteTaskLaunchMode getLaunchMode() {
        return this.launchMode;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getUid() {
        return this.uid;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        int iHashCode = (this.user.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.uid, this.packageName.hashCode() * 31, 31)) * 31;
        NoteTaskEntryPoint noteTaskEntryPoint = this.entryPoint;
        return Boolean.hashCode(this.isKeyguardLocked) + ((iHashCode + (noteTaskEntryPoint == null ? 0 : noteTaskEntryPoint.hashCode())) * 31);
    }

    public String toString() {
        String str = this.packageName;
        UserHandle userHandle = this.user;
        NoteTaskEntryPoint noteTaskEntryPoint = this.entryPoint;
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.uid, "NoteTaskInfo(packageName=", str, ", uid=", ", user=");
        sbM4621m.append(userHandle);
        sbM4621m.append(", entryPoint=");
        sbM4621m.append(noteTaskEntryPoint);
        sbM4621m.append(", isKeyguardLocked=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM4621m, this.isKeyguardLocked);
    }
}
