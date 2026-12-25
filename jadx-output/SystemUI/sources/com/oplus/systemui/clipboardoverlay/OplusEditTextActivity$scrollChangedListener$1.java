package com.oplus.systemui.clipboardoverlay;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity$scrollChangedListener$1 implements View.OnScrollChangeListener {
    public /* synthetic */ OplusEditTextActivity this$0;

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        OplusEditTextActivity oplusEditTextActivity = this.this$0;
        int i5 = oplusEditTextActivity.marginCommon;
        int i6 = oplusEditTextActivity.slideWidthThreshold;
        oplusEditTextActivity.marginLeftRight = ((i6 - i2) * i5) / i6;
        View view2 = oplusEditTextActivity.dividerLine;
        if (view2 == null) {
            view2 = null;
        }
        view2.setAlpha(i2 / oplusEditTextActivity.slideAlphaOffset);
        AppBarLayout.LayoutParams layoutParams = this.this$0.dividerParams;
        if (layoutParams != null) {
            int i7 = this.this$0.marginLeftRight;
            layoutParams.setMargins(i7, ((LinearLayout.LayoutParams) layoutParams).topMargin, i7, ((LinearLayout.LayoutParams) layoutParams).bottomMargin);
        } else {
            layoutParams = null;
        }
        View view3 = this.this$0.dividerLine;
        (view3 != null ? view3 : null).setLayoutParams(layoutParams);
    }
}
