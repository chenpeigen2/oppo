package com.oplus.systemui.qs;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterImpl$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ OplusQSFooterImpl f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Resources.NotFoundException {
        OplusQSFooterImpl oplusQSFooterImpl = this.f$0;
        Interpolator interpolator = OplusQSFooterImpl.DATE_X_EXPAND;
        int i9 = i3 - i;
        if (i9 == i7 - i5 || i9 <= 0) {
            return;
        }
        oplusQSFooterImpl.createAndUpdateExpandAnimators(oplusQSFooterImpl.mShowUserSwitcher);
        oplusQSFooterImpl.updateExpand(oplusQSFooterImpl.mExpansionAmount);
    }
}
