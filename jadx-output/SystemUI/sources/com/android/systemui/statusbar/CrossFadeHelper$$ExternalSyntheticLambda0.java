package com.android.systemui.statusbar;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CrossFadeHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ View f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f$0;
        View view = this.f$1;
        if (runnable != null) {
            runnable.run();
        }
        if (view.getVisibility() != 8) {
            view.setVisibility(4);
        }
    }
}
