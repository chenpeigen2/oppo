package com.android.systemui.qs.deprecated;

import android.view.animation.Interpolator;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagedTileLayout$$ExternalSyntheticLambda1 implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        PagedTileLayout$$ExternalSyntheticLambda1 pagedTileLayout$$ExternalSyntheticLambda1 = PagedTileLayout.SCROLL_CUBIC;
        float f2 = f - 1.0f;
        return Cam$$ExternalSyntheticOutline0.m(f2, f2, f2, 1.0f);
    }
}
