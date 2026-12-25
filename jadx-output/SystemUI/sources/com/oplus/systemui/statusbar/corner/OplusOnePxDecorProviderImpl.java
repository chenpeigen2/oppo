package com.oplus.systemui.statusbar.corner;

import android.content.Context;
import android.os.SystemProperties;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.decor.BoundDecorProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOnePxDecorProviderImpl extends BoundDecorProvider {
    public final int alignedBound;
    public final int sEdgeBold = SystemProperties.getInt("debug.screen_decorations.edges.bold", 1);
    public final int viewId;

    public OplusOnePxDecorProviderImpl(int i, int i2) {
        this.viewId = i;
        this.alignedBound = i2;
    }

    @Override // com.android.systemui.decor.BoundDecorProvider
    public int getAlignedBound() {
        return this.alignedBound;
    }

    public final FrameLayout.LayoutParams getOnePxViewLayoutParams(int i, int i2) {
        int i3 = i - i2;
        int i4 = i3 < 0 ? i3 + 4 : i3;
        boolean z = (i4 == 3) | (i4 == 1);
        int i5 = this.sEdgeBold;
        int i6 = z ? -1 : i5;
        int i7 = i3 < 0 ? i3 + 4 : i3;
        if (!((i7 == 3) | (i7 == 1))) {
            i5 = -1;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i5);
        if (i3 < 0) {
            i3 += 4;
        }
        layoutParams.gravity = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? -1 : 80 : 5 : 48 : 3;
        return layoutParams;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public int getViewId() {
        return this.viewId;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public View inflateView(Context context, ViewGroup viewGroup, int i, int i2) {
        View view = new View(context);
        view.setId(getViewId());
        view.setForceDarkAllowed(false);
        view.setBackgroundColor(i2);
        viewGroup.addView(view, getOnePxViewLayoutParams(getAlignedBound(), i));
        return view;
    }

    @Override // com.android.systemui.decor.DecorProvider
    public void onReloadResAndMeasure(View view, int i, int i2, int i3, String str) {
        view.setForceDarkAllowed(false);
        view.setBackgroundColor(i3);
        view.setLayoutParams(getOnePxViewLayoutParams(getAlignedBound(), i2));
    }
}
