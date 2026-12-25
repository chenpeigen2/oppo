package com.coui.appcompat.toolbar;

import android.content.Context;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.contextutil.COUIContextUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToolbarMaterialEffectResolver {
    private static final int BACKGROUND_COLOR = 1304083130;
    public static final ToolbarMaterialEffectResolver INSTANCE = new ToolbarMaterialEffectResolver();

    private ToolbarMaterialEffectResolver() {
    }

    public static final COUIMaterialBlurEffect.BlurEffectType getBlurEffectType(int i) {
        return i != 1 ? i != 2 ? COUIMaterialBlurEffect.BlurEffectType.TYPE_FRAMEWORK_TOP_BAR : COUIMaterialBlurEffect.BlurEffectType.TYPE_FRAMEWORK_TOP_BAR_BLUR : COUIMaterialBlurEffect.BlurEffectType.TYPE_FRAMEWORK_TOP_BAR1;
    }

    public static final COUIMaterialStrokeEffect.StrokeEffectType getCapsuleStrokeEffectType(int i) {
        return i == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_7 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_1;
    }

    public static final COUIMaterialStrokeEffect.StrokeEffectType getCapsuleStrokeEffectTypeInWindow(int i) {
        return i == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_9 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CAPSULE_8;
    }

    public static final COUIMaterialStrokeEffect.StrokeEffectType getCircleStrokeEffectType(int i) {
        return i == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CIRCLE_3 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CIRCLE_1;
    }

    public static final COUIMaterialStrokeEffect.StrokeEffectType getCircleStrokeEffectTypeInWindow(int i) {
        return i == 1 ? COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CIRCLE_5 : COUIMaterialStrokeEffect.StrokeEffectType.TYPE_FRAMEWORK_CIRCLE_4;
    }

    public static final int getToolbarBackgroundColor(Context context, int i) {
        return (i == 0 || i == 2) ? COUIContextUtil.getAttrColor(context, R.attr.couiColorBar) : BACKGROUND_COLOR;
    }
}
