package com.oplusos.systemui.navigationbar;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.view.View;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shared.statusbar.phone.BarTransitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBarBackgroundDrawable extends BarTransitions.BarBackgroundDrawable {
    public boolean isNavBarDrawable;

    public OplusBarBackgroundDrawable(Context context, int i, View view) {
        this.mMode = -1;
        this.mOverrideAlpha = 1.0f;
        this.mPaint = new Paint();
        context.getResources();
        this.mOpaqueDark = -16777216;
        this.mOpaqueLight = -1;
        this.mTranslucentOpaque = -16777216;
        this.mSemiTransparent = context.getColor(17171478);
        boolean z = BarTransitions.DEBUG;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorError});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.mWarning = color;
        this.mGradient = context.getDrawable(i);
        if (view instanceof NavigationBarView) {
            this.mOpaqueDark = context.getColor(com.android.systemui.R.color.nav_bar_background_opaque);
            this.mTranslucentOpaque = context.getColor(com.android.systemui.R.color.nav_bar_background_translucent_opaque);
            this.isNavBarDrawable = true;
        }
    }

    public final void setNavBarDrawable(boolean z) {
        this.isNavBarDrawable = z;
    }

    public final void setOpaque(Context context) {
        this.mOpaqueDark = context.getColor(com.android.systemui.R.color.nav_bar_background_opaque);
        this.mTranslucentOpaque = context.getColor(com.android.systemui.R.color.nav_bar_background_translucent_opaque);
    }
}
