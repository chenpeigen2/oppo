package com.coui.appcompat.causticshadow;

import android.view.View;
import com.coui.appcompat.COUIEffectVersionUtil;
import com.oplus.view.material.OplusMaterialUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class COUICausticShadowEffect {
    public static final COUICausticShadowEffect INSTANCE = new COUICausticShadowEffect();

    public static final void setOutlineCausticShadowColor$coui_support_effect_release(View view, int i) {
        if (!COUIEffectVersionUtil.checkOPlusViewSubSDK(40, 12) || view == null) {
            return;
        }
        OplusMaterialUtil.setOutlineCausticShadowColor(view, i);
    }

    public static final void setOutlineCausticShadowLayout$coui_support_effect_release(View view, int i, int i2, int i3, int i4) {
        if (!COUIEffectVersionUtil.checkOPlusViewSubSDK(40, 12) || view == null) {
            return;
        }
        OplusMaterialUtil.setOutlineCausticShadowLayout(view, i, i2, i3, i4);
    }

    public static final void setOutlineCausticShadowParams$coui_support_effect_release(View view, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!COUIEffectVersionUtil.checkOPlusViewSubSDK(40, 12) || view == null) {
            return;
        }
        OplusMaterialUtil.setOutlineCausticShadowParams(view, f, f2, f3, f4, f5, f6);
    }
}
