package com.android.wm.shell.common;

import android.content.ComponentName;
import android.view.inputmethod.ImeTracker;
import com.android.wm.shell.common.DisplayInsetsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$hideInsets$4(this.f$1, (ImeTracker.Token) this.f$2);
                break;
            case 1:
                this.f$0.lambda$showInsets$3(this.f$1, (ImeTracker.Token) this.f$2);
                break;
            default:
                this.f$0.lambda$topFocusedWindowChanged$0((ComponentName) this.f$2, this.f$1);
                break;
        }
    }
}
