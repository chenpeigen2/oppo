package com.coui.appcompat.passworddial.gesture;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialGlobalBlurHelper {
    public static final PasswordDialGlobalBlurHelper INSTANCE = new PasswordDialGlobalBlurHelper();
    private static final WeakHashMap<View, Float> lastDismissByTarget = new WeakHashMap<>();
    private static final WeakHashMap<View, Float> lastQuantizedRadiusByTarget = new WeakHashMap<>();

    public final void applyOverlayGradientBlur(View view, float f, float f2) {
        if (!UIUtil.confirmLevelAnim(AnimLevel.MID_END) || view == null) {
            return;
        }
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        WeakHashMap<View, Float> weakHashMap = lastDismissByTarget;
        Float f3 = weakHashMap.get(view);
        if (f3 == null || Math.abs(f3.floatValue() - fCoerceIn) >= 0.008f) {
            weakHashMap.put(view, Float.valueOf(fCoerceIn));
            if (fCoerceIn <= 0.01f) {
                clearOverlayGradientBlur(view);
                return;
            }
            float fRoundToInt = RangesKt___RangesKt.coerceIn(fCoerceIn, 0.0f, 1.0f) * f2 > 0.5f ? MathKt.roundToInt(r7 / 0.5f) * 0.5f : 0.0f;
            WeakHashMap<View, Float> weakHashMap2 = lastQuantizedRadiusByTarget;
            Float f4 = weakHashMap2.get(view);
            if (f4 == null || !Intrinsics.areEqual(f4, fRoundToInt)) {
                weakHashMap2.put(view, Float.valueOf(fRoundToInt));
                RenderEffect renderEffectCreateBlurEffect = fRoundToInt > 0.5f ? RenderEffect.createBlurEffect(fRoundToInt, fRoundToInt, Shader.TileMode.CLAMP) : null;
                if (renderEffectCreateBlurEffect == null) {
                    clearOverlayGradientBlur(view);
                } else {
                    view.setRenderEffect(renderEffectCreateBlurEffect);
                    view.invalidate();
                }
            }
        }
    }

    public final void clearOverlayGradientBlur(View view) {
        if (view == null) {
            return;
        }
        lastDismissByTarget.remove(view);
        lastQuantizedRadiusByTarget.remove(view);
        view.setRenderEffect(null);
        view.invalidate();
    }
}
