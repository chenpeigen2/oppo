package com.coui.appcompat;

import android.content.Context;
import android.graphics.RenderEffect;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.COUIMaterialBlurEffect;
import com.coui.appcompat.COUIMaterialStrokeEffect;
import com.coui.appcompat.causticshadow.COUICausticShadowEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialMetaBallParams;
import com.oplus.view.material.OplusMaterialUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUIMaterialEffect {
    private static final String MATERIAL_WARRING_MSG = "Material version check failed!";
    public static final COUIMaterialEffect INSTANCE = new COUIMaterialEffect();
    public static final String TAG = "COUIMaterialEffect";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);

    public static final void clearBlurEffect(View view) {
        if (COUIEffectVersionUtil.isMaterialVersion()) {
            COUIMaterialBlurEffect.Companion.clearBlurEffect$coui_support_effect_release(view);
        } else if (DEBUG) {
            Log.w(TAG, MATERIAL_WARRING_MSG);
        }
    }

    public static final void clearCausticShadow(View view) {
        COUICausticShadowEffect.setOutlineCausticShadowColor$coui_support_effect_release(view, 0);
    }

    public static final COUIMaterialBlurEffect.BlurEffectParams getBlurParamsByType(Context context, COUIMaterialBlurEffect.BlurEffectType blurEffectType) {
        return COUIMaterialBlurEffect.Companion.getBlurParamsByType$coui_support_effect_release(context, blurEffectType);
    }

    public static final COUIMaterialStrokeEffect.Companion.StrokeEffectParamsHolder getStrokeEffectParamsHolder(Context context, COUIMaterialStrokeEffect.StrokeEffectType strokeEffectType) {
        return COUIMaterialStrokeEffect.Companion.getStrokeEffectParamsHolder$coui_support_effect_release(context, strokeEffectType);
    }

    public static final COUIMaterialStrokeEffect.Companion.StrokeEffectParams getStrokeParamsByType(Context context, COUIMaterialStrokeEffect.StrokeEffectType strokeEffectType) {
        return COUIMaterialStrokeEffect.Companion.getStrokeParamsByType$coui_support_effect_release(context, strokeEffectType);
    }

    public static final void setBackgroundRenderEffect(RenderEffect renderEffect, View view) {
        String message;
        String message2;
        boolean z = DEBUG;
        if (view == null || !COUIEffectVersionUtil.checkOPlusViewSubSDK(33, 34) || COUIMaterialStateManager.INSTANCE.isLowAnimationLevel()) {
            return;
        }
        try {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffect, view);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }

    public static final void setBaseParams(View view, OplusMaterialBaseParams oplusMaterialBaseParams) {
        String message;
        String message2;
        boolean zIsMaterialVersion = COUIEffectVersionUtil.isMaterialVersion();
        boolean z = DEBUG;
        if (!zIsMaterialVersion) {
            if (z) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setBaseParams(view, oplusMaterialBaseParams);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }

    public static final void setCornerParams(View view, OplusMaterialCornerParams oplusMaterialCornerParams) {
        String message;
        String message2;
        boolean zIsMaterialVersion = COUIEffectVersionUtil.isMaterialVersion();
        boolean z = DEBUG;
        if (!zIsMaterialVersion) {
            if (z) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setCornerParams(view, oplusMaterialCornerParams);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }

    public static final void setMetaBallChain(ArraySet<View> arraySet) {
        String message;
        String message2;
        boolean zIsMaterialVersion = COUIEffectVersionUtil.isMaterialVersion();
        boolean z = DEBUG;
        if (!zIsMaterialVersion) {
            if (z) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setMetaBallChain(arraySet);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }

    public static final void setMetaBallParams(View view, OplusMaterialMetaBallParams oplusMaterialMetaBallParams) {
        String message;
        String message2;
        boolean zIsMaterialVersion = COUIEffectVersionUtil.isMaterialVersion();
        boolean z = DEBUG;
        if (!zIsMaterialVersion) {
            if (z) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setMetaBallParams(view, oplusMaterialMetaBallParams);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }

    public static final void setOutlineCausticShadowColor(View view, int i) {
        COUICausticShadowEffect.setOutlineCausticShadowColor$coui_support_effect_release(view, i);
    }

    public static final void setOutlineCausticShadowLayout(View view, int i, int i2, int i3, int i4) {
        COUICausticShadowEffect.setOutlineCausticShadowLayout$coui_support_effect_release(view, i, i2, i3, i4);
    }

    public static final void setOutlineCausticShadowParams(View view, float f) {
        COUICausticShadowEffect.setOutlineCausticShadowParams$coui_support_effect_release(view, f, 0.6f, 0.6f, 18.0f, 0.45f, 0.6f);
    }

    public static final void setViewBlurEffect(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
        if (COUIEffectVersionUtil.isMaterialVersion()) {
            COUIMaterialBlurEffect.Companion.setViewBlurEffect$coui_support_effect_release(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
        } else if (DEBUG) {
            Log.w(TAG, MATERIAL_WARRING_MSG);
        }
    }

    public static final void setViewStrokeEffect(View view, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams2, COUIMaterialStrokeEffect.Companion.StrokeEffectParamsHolder strokeEffectParamsHolder, float f) {
        if (COUIEffectVersionUtil.isMaterialVersion()) {
            COUIMaterialStrokeEffect.Companion.setViewStrokeEffect$coui_support_effect_release(view, strokeEffectParams, strokeEffectParams2, strokeEffectParamsHolder, f);
        } else if (DEBUG) {
            Log.w(TAG, MATERIAL_WARRING_MSG);
        }
    }

    public final View clearBlurEffectExt(View view) {
        clearBlurEffect(view);
        return view;
    }

    public final View clearCausticShadowExt(View view) {
        clearCausticShadow(view);
        return view;
    }

    public final boolean getDEBUG$coui_support_effect_release() {
        return DEBUG;
    }

    public final View setBaseParamsExt(View view, OplusMaterialBaseParams oplusMaterialBaseParams) {
        setBaseParams(view, oplusMaterialBaseParams);
        return view;
    }

    public final View setCornerParamsExt(View view, OplusMaterialCornerParams oplusMaterialCornerParams) {
        setCornerParams(view, oplusMaterialCornerParams);
        return view;
    }

    public final View setMetaBallParamsExt(View view, OplusMaterialMetaBallParams oplusMaterialMetaBallParams) {
        setMetaBallParams(view, oplusMaterialMetaBallParams);
        return view;
    }

    public final View setOutlineCausticShadowColorExt(View view, int i) {
        setOutlineCausticShadowColor(view, i);
        return view;
    }

    public final View setOutlineCausticShadowLayoutExt(View view, int i, int i2, int i3, int i4) {
        setOutlineCausticShadowLayout(view, i, i2, i3, i4);
        return view;
    }

    public final View setOutlineCausticShadowParamsExt(View view, float f) {
        setOutlineCausticShadowParams(view, f);
        return view;
    }

    public final View setViewBlurEffectExt(View view, COUIMaterialBlurEffect.BlurEffectType blurEffectType) {
        setViewBlurEffect(view, blurEffectType);
        return view;
    }

    public final View setViewStrokeEffectExt(View view, COUIMaterialStrokeEffect.StrokeEffectType strokeEffectType) {
        setViewStrokeEffect(view, strokeEffectType);
        return view;
    }

    public final View setOutlineCausticShadowParamsExt(View view, float f, float f2, float f3, float f4, float f5, float f6) {
        setOutlineCausticShadowParams(view, f, f2, f3, f4, f5, f6);
        return view;
    }

    public final View setViewBlurEffectExt(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams2, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams3, float f) {
        setViewBlurEffect(view, baseBlurEffectParams, baseBlurEffectParams2, baseBlurEffectParams3, f);
        return view;
    }

    public final View setViewStrokeEffectExt(View view, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams) {
        setViewStrokeEffect(view, strokeEffectParams);
        return view;
    }

    public final View setViewBlurEffectExt(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        setViewBlurEffect(view, baseBlurEffectParams);
        return view;
    }

    public final View setViewStrokeEffectExt(View view, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams2, COUIMaterialStrokeEffect.Companion.StrokeEffectParamsHolder strokeEffectParamsHolder, float f) {
        setViewStrokeEffect(view, strokeEffectParams, strokeEffectParams2, strokeEffectParamsHolder, f);
        return view;
    }

    public static final COUIMaterialStrokeEffect.Companion.StrokeEffectParamsHolder getStrokeEffectParamsHolder(Context context, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams) {
        return COUIMaterialStrokeEffect.Companion.getStrokeEffectParamsHolder$coui_support_effect_release(context, strokeEffectParams);
    }

    public static final void setOutlineCausticShadowParams(View view, float f, float f2, float f3, float f4, float f5, float f6) {
        COUICausticShadowEffect.setOutlineCausticShadowParams$coui_support_effect_release(view, f, f2, f3, f4, f5, f6);
    }

    public static final void setViewBlurEffect(View view, COUIMaterialBlurEffect.BlurEffectType blurEffectType) {
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            if (DEBUG) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        COUIMaterialBlurEffect.Companion.setViewBlurEffect$coui_support_effect_release(view, blurEffectType);
    }

    public static final void setViewStrokeEffect(View view, COUIMaterialStrokeEffect.Companion.StrokeEffectParams strokeEffectParams) {
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            if (DEBUG) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        COUIMaterialStrokeEffect.Companion.setViewStrokeEffect$coui_support_effect_release(view, strokeEffectParams);
    }

    public static final void setViewBlurEffect(View view, COUIMaterialBlurEffect.BaseBlurEffectParams baseBlurEffectParams) {
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            if (DEBUG) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        COUIMaterialBlurEffect.Companion.setViewBlurEffect$coui_support_effect_release(view, baseBlurEffectParams);
    }

    public static final void setViewStrokeEffect(View view, COUIMaterialStrokeEffect.StrokeEffectType strokeEffectType) {
        if (!COUIEffectVersionUtil.isMaterialVersion()) {
            if (DEBUG) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        COUIMaterialStrokeEffect.Companion.setViewStrokeEffect$coui_support_effect_release(view, strokeEffectType);
    }

    public static final void setMetaBallChain(View view, ArraySet<View> arraySet) {
        String message;
        String message2;
        boolean zIsMaterialVersion = COUIEffectVersionUtil.isMaterialVersion();
        boolean z = DEBUG;
        if (!zIsMaterialVersion) {
            if (z) {
                Log.w(TAG, MATERIAL_WARRING_MSG);
                return;
            }
            return;
        }
        try {
            OplusMaterialUtil.setMetaBallChain(view, arraySet);
        } catch (NoClassDefFoundError e) {
            if (!z || (message2 = e.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message2);
        } catch (NoSuchMethodError e2) {
            if (!z || (message = e2.getMessage()) == null) {
                return;
            }
            Log.e(TAG, message);
        }
    }
}
