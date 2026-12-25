package com.android.systemui.animation;

import android.util.ArrayMap;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;
import com.oplus.wrapper.view.WindowManager;
import java.util.ArrayList;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusQsRemoteAnimationTargetCompat {
    public static RemoteAnimationTarget[] wrap(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, ArrayMap arrayMap, Predicate predicate) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i >= transitionInfo.getChanges().size()) {
                z = false;
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.getTaskInfo() != null && change.getTaskInfo().topActivityType == 2) {
                z = true;
                break;
            }
            i++;
        }
        for (int i2 = 0; i2 < transitionInfo.getChanges().size(); i2++) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
            if (predicate.test(change2) && (change2.getTaskInfo() != null || !z)) {
                RemoteAnimationTarget remoteAnimationTargetNewTarget = TransitionUtil.newTarget(change2, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, i2), transitionInfo, transaction, arrayMap);
                if (change2.getMode() == WindowManager.TRANSIT_CHANGE) {
                    SurfaceControl surfaceControl = (SurfaceControl) arrayMap.get(change2.getLeash());
                    if (surfaceControl != null) {
                        transaction.setAlpha(surfaceControl, 0.0f);
                    } else {
                        Log.w("RemoteAnimationTargetCompat", "wrap leashMap.get returned null for change.getLeash()");
                    }
                }
                arrayList.add(remoteAnimationTargetNewTarget);
            }
        }
        return (RemoteAnimationTarget[]) arrayList.toArray(new RemoteAnimationTarget[arrayList.size()]);
    }
}
