package com.android.systemui.statusbar;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CrossFadeHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ View f$0;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        if (view.getVisibility() != 8) {
            view.setVisibility(4);
        }
    }
}
