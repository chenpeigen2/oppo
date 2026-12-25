package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DragSession {
    ActivityInfo activityInfo;
    Intent appData;
    final DisplayLayout displayLayout;
    boolean dragItemSupportsSplitscreen;
    final int hideDragSourceTaskId;
    PendingIntent launchableIntent;
    private final ActivityTaskManager mActivityTaskManager;
    private final ClipData mInitialDragData;
    private final int mInitialDragFlags;
    ActivityManager.RunningTaskInfo runningTaskInfo;
    int runningTaskWinMode = 0;
    int runningTaskActType = 1;

    public DragSession(ActivityTaskManager activityTaskManager, DisplayLayout displayLayout, ClipData clipData, int i) {
        this.mActivityTaskManager = activityTaskManager;
        this.mInitialDragData = clipData;
        this.mInitialDragFlags = i;
        this.displayLayout = displayLayout;
        int i2 = -1;
        if (clipData != null && clipData.getDescription().getExtras() != null) {
            i2 = clipData.getDescription().getExtras().getInt("android.intent.extra.HIDE_DRAG_SOURCE_TASK_ID", -1);
        }
        this.hideDragSourceTaskId = i2;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, -7476564039895466497L, 1L, Long.valueOf(i2));
        }
    }

    public ClipDescription getClipDescription() {
        return this.mInitialDragData.getDescription();
    }

    public void initialize(boolean z) {
        if (!z) {
            updateRunningTask();
        }
        ActivityInfo activityInfo = this.mInitialDragData.getItemAt(0).getActivityInfo();
        this.activityInfo = activityInfo;
        this.dragItemSupportsSplitscreen = activityInfo == null || ActivityInfo.isResizeableMode(activityInfo.resizeMode);
        Intent intent = DragUtils.isAppDrag(getClipDescription()) ? this.mInitialDragData.getItemAt(0).getIntent() : null;
        this.appData = intent;
        this.launchableIntent = intent == null ? DragUtils.getLaunchIntent(this.mInitialDragData, this.mInitialDragFlags) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateRunningTask() {
        /*
            r14 = this;
            int r0 = r14.hideDragSourceTaskId
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = r2
        L9:
            android.app.ActivityTaskManager r1 = r14.mActivityTaskManager
            r3 = 5
            java.util.List r1 = r1.getTasks(r3, r2)
            r3 = r2
        L11:
            int r4 = r1.size()
            if (r3 >= r4) goto L98
            java.lang.Object r4 = r1.get(r3)
            android.app.ActivityManager$RunningTaskInfo r4 = (android.app.ActivityManager.RunningTaskInfo) r4
            java.lang.String r5 = "null"
            if (r0 == 0) goto L4f
            int r6 = r14.hideDragSourceTaskId
            int r7 = r4.taskId
            if (r6 != r7) goto L4f
            boolean[] r6 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled
            boolean r6 = r6[r2]
            if (r6 == 0) goto L5e
            long r6 = (long) r7
            android.content.Intent r4 = r4.baseIntent
            if (r4 == 0) goto L36
            android.content.ComponentName r5 = r4.getComponent()
        L36:
            java.lang.String r4 = java.lang.String.valueOf(r5)
            com.android.wm.shell.protolog.ShellProtoLogGroup r8 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP
            java.lang.Long r5 = java.lang.Long.valueOf(r6)
            java.lang.Object[] r13 = new java.lang.Object[]{r5, r4}
            r9 = -8010626571342564658(0x90d4899352d232ce, double:-1.3545930340066303E-227)
            r11 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.v(r8, r9, r11, r13)
            goto L5e
        L4f:
            boolean r6 = r4.isVisible
            if (r6 != 0) goto L54
            goto L5e
        L54:
            android.content.res.Configuration r6 = r4.configuration
            android.app.WindowConfiguration r6 = r6.windowConfiguration
            boolean r6 = r6.isAlwaysOnTop()
            if (r6 == 0) goto L61
        L5e:
            int r3 = r3 + 1
            goto L11
        L61:
            r14.runningTaskInfo = r4
            int r0 = r4.getWindowingMode()
            r14.runningTaskWinMode = r0
            int r0 = r4.getActivityType()
            r14.runningTaskActType = r0
            boolean[] r14 = com.android.internal.protolog.ProtoLogImpl_938057023.Cache.WM_SHELL_DRAG_AND_DROP_enabled
            boolean r14 = r14[r2]
            if (r14 == 0) goto L98
            int r14 = r4.taskId
            long r0 = (long) r14
            android.content.Intent r14 = r4.baseIntent
            if (r14 == 0) goto L80
            android.content.ComponentName r5 = r14.getComponent()
        L80:
            java.lang.String r14 = java.lang.String.valueOf(r5)
            com.android.wm.shell.protolog.ShellProtoLogGroup r2 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r14}
            r3 = -2392824589187272349(0xdecafab6bfac3163, double:-4.312204797349179E148)
            r5 = 1
            com.android.internal.protolog.ProtoLogImpl_938057023.v(r2, r3, r5, r7)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.draganddrop.DragSession.updateRunningTask():void");
    }
}
