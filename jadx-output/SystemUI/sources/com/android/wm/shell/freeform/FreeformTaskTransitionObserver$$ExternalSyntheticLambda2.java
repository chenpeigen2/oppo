package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((TaskChangeListener) obj).onTaskMovingToBack((ActivityManager.RunningTaskInfo) obj2);
                break;
            case 1:
                ((FreeformFallbackTransitionObserver) obj).onTransitionReady((TransitionInfo) obj2);
                break;
            default:
                ((DesktopInOrderTransitionObserver) obj).onTransitionStarting((IBinder) obj2);
                break;
        }
    }
}
