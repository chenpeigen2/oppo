package com.android.systemui.accessibility.floatingmenu;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ MenuView f$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        MenuView menuView = this.f$0;
        ((ViewGroup) menuView.getParent()).setSystemGestureExclusionRects(Collections.singletonList(menuView.mBoundsInParent));
    }
}
