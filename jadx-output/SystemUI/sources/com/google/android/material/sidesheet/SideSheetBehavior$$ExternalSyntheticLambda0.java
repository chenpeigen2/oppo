package com.google.android.material.sidesheet;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SideSheetBehavior$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SideSheetBehavior f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SideSheetBehavior sideSheetBehavior = this.f$0;
        int i = this.f$1;
        View view = (View) sideSheetBehavior.viewRef.get();
        if (view != null) {
            sideSheetBehavior.startSettling$1(view, i, false);
        }
    }
}
