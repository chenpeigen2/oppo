package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.util.StrokeCornerUtils;
import com.oplus.systemui.qs.detail.utils.QsDetailBackgroundUtils;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.view.SmoothCornersGradientDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightCardBgDrawableUtils {
    public static final FlashlightCardBgDrawableUtils INSTANCE = new FlashlightCardBgDrawableUtils();
    private static final String TAG = "FlashlightCardBgDrawable";

    public final Drawable create(View view) {
        Drawable drawableProvideBlurBackground = QsDetailBackgroundUtils.provideBlurBackground(view);
        TileDrawableWrapper tileDrawableWrapper = drawableProvideBlurBackground instanceof TileDrawableWrapper ? (TileDrawableWrapper) drawableProvideBlurBackground : null;
        if (tileDrawableWrapper == null) {
            return view.getBackground();
        }
        Drawable drawable = tileDrawableWrapper.getDrawable();
        if (drawable == null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, "create blurDrawable is null", null, 8);
            return tileDrawableWrapper;
        }
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[0] = drawable;
        Context context = view.getContext();
        boolean zIsSupportStroke = StrokeCornerUtils.isSupportStroke();
        float f = zIsSupportStroke ? 1.0f : 0.0f;
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.qs_detail_bg_corner_radius);
        OplusRoundParams roundParams = OplusQsSmoothRoundUtil.getRoundParams(context, dimensionPixelSize);
        if (roundParams != null) {
            dimensionPixelSize = roundParams.getRadius();
        }
        float weight = roundParams != null ? roundParams.getWeight() : 0.0f;
        float f2 = f;
        SmoothCornersGradientDrawable smoothCornersGradientDrawable = new SmoothCornersGradientDrawable();
        smoothCornersGradientDrawable.setSmoothRound(dimensionPixelSize - f2, weight);
        drawableArr[1] = new InsetDrawable((Drawable) smoothCornersGradientDrawable, zIsSupportStroke ? 1 : 0, zIsSupportStroke ? 1 : 0, zIsSupportStroke ? 1 : 0, zIsSupportStroke ? 1 : 0);
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        Context context2 = view.getContext();
        Integer numValueOf = ScrimUtil.isLowGaussianLevel(context2, false) ? OplusDarkModeUtil.isNightMode(context2) ? null : Integer.valueOf(Color.argb(21, 0, 0, 0)) : Integer.valueOf(Color.argb(89, 0, 0, 0));
        Drawable drawable2 = layerDrawable.getDrawable(1);
        if (drawable2 != null) {
            if (numValueOf == null) {
                drawable2.setAlpha(0);
                layerDrawable.invalidateSelf();
            } else {
                InsetDrawable insetDrawable = drawable2 instanceof InsetDrawable ? (InsetDrawable) drawable2 : null;
                Object drawable3 = insetDrawable != null ? insetDrawable.getDrawable() : null;
                SmoothCornersGradientDrawable smoothCornersGradientDrawable2 = drawable3 instanceof SmoothCornersGradientDrawable ? (SmoothCornersGradientDrawable) drawable3 : null;
                if (smoothCornersGradientDrawable2 != null) {
                    smoothCornersGradientDrawable2.setColor(numValueOf.intValue());
                }
                drawable2.setAlpha(255);
                layerDrawable.invalidateSelf();
            }
        }
        tileDrawableWrapper.setDrawable(layerDrawable);
        return tileDrawableWrapper;
    }
}
