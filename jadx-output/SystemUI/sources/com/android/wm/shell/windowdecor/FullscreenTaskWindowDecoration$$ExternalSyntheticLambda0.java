package com.android.wm.shell.windowdecor;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu;
import com.android.wm.shell.windowdecor.FullscreenTaskWindowDecoration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((FullscreenTaskWindowDecoration) this.f$0).lambda$relayout$1((WindowContainerTransaction) this.f$1);
                break;
            default:
                ((FullscreenTaskWindowDecoration.AnonymousClass1) this.f$0).lambda$onHandleMenuDismiss$0((FullscreenCaptionHandleMenu) this.f$1);
                break;
        }
    }
}
