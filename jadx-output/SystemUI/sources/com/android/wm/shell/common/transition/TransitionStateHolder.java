package com.android.wm.shell.common.transition;

import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionStateListener;
import com.android.wm.shell.sysui.ShellInit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes7.dex */
public final class TransitionStateHolder {
    private final RecentsTransitionHandler recentsTransitionHandler;
    private volatile int recentsTransitionState = 1;

    public TransitionStateHolder(ShellInit shellInit, RecentsTransitionHandler recentsTransitionHandler) {
        this.recentsTransitionHandler = recentsTransitionHandler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.common.transition.TransitionStateHolder.1
            @Override // java.lang.Runnable
            public final void run() {
                TransitionStateHolder.this.onInit();
            }
        }, this);
    }

    private static /* synthetic */ void getRecentsTransitionState$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.recentsTransitionHandler.addTransitionStateListener(new RecentsTransitionStateListener() { // from class: com.android.wm.shell.common.transition.TransitionStateHolder.onInit.1
            @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
            public void onTransitionStateChanged(int i, int i2) {
                TransitionStateHolder.this.recentsTransitionState = i;
            }
        });
    }

    public final boolean isRecentsTransitionRunning() {
        return RecentsTransitionStateListener.isRunning(this.recentsTransitionState);
    }
}
