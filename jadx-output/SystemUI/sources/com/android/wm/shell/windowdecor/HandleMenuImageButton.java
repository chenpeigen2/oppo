package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageButton;
import android.window.DesktopModeFlags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HandleMenuImageButton extends ImageButton {
    public ActivityManager.RunningTaskInfo taskInfo;

    public HandleMenuImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        if (runningTaskInfo != null) {
            return runningTaskInfo;
        }
        return null;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue() || getTaskInfo().isFreeform()) {
            return super.onHoverEvent(motionEvent);
        }
        return false;
    }

    public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.taskInfo = runningTaskInfo;
    }
}
