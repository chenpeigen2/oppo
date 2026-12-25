package com.android.wm.shell.recents;

import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.sysui.ShellInit;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes3.dex */
public final class PerDisplayRecentsTransitionStateListener implements RecentsTransitionStateListener {
    private final HashSet<Integer> animatingDisplays = new HashSet<>();
    private final RecentsTransitionHandler recentsTransitionHandler;

    public PerDisplayRecentsTransitionStateListener(ShellInit shellInit, RecentsTransitionHandler recentsTransitionHandler) {
        this.recentsTransitionHandler = recentsTransitionHandler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener.1
            @Override // java.lang.Runnable
            public final void run() {
                PerDisplayRecentsTransitionStateListener.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.recentsTransitionHandler.addTransitionStateListener(this);
    }

    public final boolean isRecentsAnimationActive(int i) {
        return this.animatingDisplays.contains(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
    public void onTransitionStateChanged(int i, int i2) {
        if (i == 1) {
            this.animatingDisplays.remove(Integer.valueOf(i2));
        } else {
            if (i != 2) {
                return;
            }
            this.animatingDisplays.add(Integer.valueOf(i2));
        }
    }
}
