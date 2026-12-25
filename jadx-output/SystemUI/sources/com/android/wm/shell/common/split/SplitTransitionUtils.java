package com.android.wm.shell.common.split;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.splitscreen.StageTaskListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SplitTransitionUtils {
    @Nullable
    public static WindowContainerTransaction handleMalformedEnterTransition(@NonNull TransitionInfo transitionInfo, @NonNull Function<ActivityManager.RunningTaskInfo, StageTaskListener> function) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            if (i >= transitionInfo.getChanges().size()) {
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            StageTaskListener stageTaskListenerApply = taskInfo != null ? function.apply(taskInfo) : null;
            if (stageTaskListenerApply != null && TransitionUtil.isOpeningMode(change.getMode())) {
                hashSet.add(stageTaskListenerApply);
                arrayList.add(taskInfo);
            }
            i++;
        }
        if (arrayList.isEmpty() || hashSet.size() > 1) {
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_SPLIT_SCREEN_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, 1147700651647054671L, 1L, Long.valueOf(transitionInfo.getDebugId()));
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            windowContainerTransaction.reparent(((ActivityManager.RunningTaskInfo) arrayList.get(i2)).token, (WindowContainerToken) null, true);
        }
        return windowContainerTransaction;
    }
}
