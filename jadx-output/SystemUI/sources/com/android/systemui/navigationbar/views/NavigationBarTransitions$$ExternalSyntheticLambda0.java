package com.android.systemui.navigationbar.views;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NavigationBarTransitions$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ NavigationBarTransitions f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        NavigationBarTransitions navigationBarTransitions = this.f$0;
        View currentView = navigationBarTransitions.mView.getCurrentView();
        if (currentView != null) {
            navigationBarTransitions.mNavButtons = currentView.findViewById(R.id.nav_buttons);
            navigationBarTransitions.applyLightsOut(false, true);
        }
    }
}
