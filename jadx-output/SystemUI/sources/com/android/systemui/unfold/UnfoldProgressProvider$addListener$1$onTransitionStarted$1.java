package com.android.systemui.unfold;

import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldProgressProvider$addListener$1$onTransitionStarted$1 implements Runnable {
    public /* synthetic */ ShellUnfoldProgressProvider.UnfoldListener $listener;
    public final /* synthetic */ int $r8$classId;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$listener.onStateChangeStarted();
                break;
            default:
                this.$listener.onStateChangeFinished();
                break;
        }
    }
}
