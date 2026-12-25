package com.google.android.material.appbar;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.google.android.material.appbar.COUIViewOffsetHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIAppBarLayout$BaseBehavior$$ExternalSyntheticLambda0 implements COUIViewOffsetHelper.OnAnimateUpdateListener {
    public /* synthetic */ COUIAppBarLayout.BaseBehavior f$0;
    public /* synthetic */ COUIAppBarLayout f$1;
    public /* synthetic */ CoordinatorLayout f$2;

    @Override // com.google.android.material.appbar.COUIViewOffsetHelper.OnAnimateUpdateListener
    public final void onAnimateUpdate(COUIViewOffsetHelper cOUIViewOffsetHelper, int i) {
        this.f$0.lambda$installSpringDispatchListener$0(this.f$1, this.f$2, cOUIViewOffsetHelper, i);
    }
}
