package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.R;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSelectAppActivity$initAppBarLayout$3$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ AppBarLayout $appBarLayout;
    public /* synthetic */ FpQLSelectAppActivity this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() throws Resources.NotFoundException {
        this.$appBarLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.this$0.mMarginTop = this.$appBarLayout.getMeasuredHeight();
        View viewFindViewById = this.this$0.findViewById(R.id.tab_new_layout);
        if (viewFindViewById != null) {
            FpQLSelectAppActivity fpQLSelectAppActivity = this.this$0;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin += fpQLSelectAppActivity.mMarginTop;
                viewFindViewById.setLayoutParams(marginLayoutParams);
            }
        }
        this.this$0.applyBottomNavInsets(null);
    }
}
