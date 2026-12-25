package com.oplus.systemui.plugins.qs.customize.view.animation.deform.tile.fixed;

import android.graphics.Rect;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.outline.RoundRectOutlineProvider;
import com.oplusos.systemui.common.util.GradientStrokeLineAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TileDeformOutlineProvider extends RoundRectOutlineProvider {
    public int currentSpanSize;

    public TileDeformOutlineProvider(float f, Float f2) {
        super(f, f2);
    }

    public final int getCurrentSpanSize() {
        return this.currentSpanSize;
    }

    public final void setCurrentSpanSize(int i) {
        this.currentSpanSize = i;
    }

    @Override // com.oplusos.systemui.common.outline.RoundRectOutlineProvider
    public String toString() {
        return "TileDeformOutlineProvider(cornerRadius=" + getCornerRadius() + ", cornerWeight=" + getCornerWeight() + "})";
    }

    @Override // com.oplusos.systemui.common.outline.CornerOutlineProvider
    public void updateStrokeParams(AutoBlurDrawable autoBlurDrawable, GradientStrokeLineAdapter.StrokeParamsTemplate strokeParamsTemplate) {
        Rect bounds = autoBlurDrawable.getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        boolean z = false;
        boolean z2 = strokeParamsTemplate != null;
        if (iWidth > 0 && iHeight > 0) {
            z = true;
        }
        BlurConfig blurConfig = autoBlurDrawable.getViewBlurProxy().getBlurConfig();
        if (!z2 || !z) {
            GradientStrokeLineAdapter.clearGradientStrokeParams(blurConfig);
            return;
        }
        CornerOutlineProvider.Companion companion = CornerOutlineProvider.Companion;
        float cornerRadius = getCornerRadius();
        companion.getClass();
        GradientStrokeLineAdapter.adaptStrokeCornerParams(blurConfig, getCornerRadius(), getCornerWeight(), CornerOutlineProvider.Companion.isShapeNearCircle(cornerRadius, iHeight, iWidth));
        GradientStrokeLineAdapter.adaptStrokeLineParams(blurConfig, strokeParamsTemplate);
    }

    public TileDeformOutlineProvider(float[] fArr, Float f) {
        super(fArr, f);
    }
}
