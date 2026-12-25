package com.android.systemui.navigationbar.views;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavigationBarView$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ NavigationBarView f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NavigationBarView navigationBarView = this.f$0;
        navigationBarView.mEdgeBackGestureHandler.setPipStashExclusionBounds(this.f$1);
    }
}
