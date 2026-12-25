package com.coui.appcompat.toolbar;

import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AppBarBlurOverlayBehavior$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ AppBarBlurOverlayBehavior f$0;
    public /* synthetic */ CoordinatorLayout f$1;
    public /* synthetic */ AppBarBlurOverlayView f$2;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f$0.lambda$scheduleDiscoverAppBar$1(this.f$1, this.f$2);
    }
}
