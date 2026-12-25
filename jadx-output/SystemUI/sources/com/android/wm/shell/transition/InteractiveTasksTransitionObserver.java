package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InteractiveTasksTransitionObserver implements Transitions.TransitionObserver {
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Transitions transitions;

    public InteractiveTasksTransitionObserver(ShellInit shellInit, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer) {
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.transition.InteractiveTasksTransitionObserver.1
            @Override // java.lang.Runnable
            public final void run() {
                InteractiveTasksTransitionObserver.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.transitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Iterator<Object> it = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(transitionInfo.getChanges()), new InteractiveTasksTransitionObserver$$ExternalSyntheticLambda0()).iterator();
        while (it.hasNext()) {
            this.shellTaskOrganizer.onTaskInfoUpdated((ActivityManager.RunningTaskInfo) it.next());
        }
    }
}
