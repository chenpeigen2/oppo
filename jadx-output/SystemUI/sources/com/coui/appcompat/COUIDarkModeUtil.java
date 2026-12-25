package com.coui.appcompat;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.coui.appcompat.effect.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class COUIDarkModeUtil {
    public static final COUIDarkModeUtil INSTANCE = new COUIDarkModeUtil();

    public static final boolean isCOUIDarkThemeOrNightMode(Context context) {
        boolean z = false;
        if (context == null || context.getTheme() == null) {
            if (COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release()) {
                Log.e(COUIMaterialEffect.TAG, "isCOUIDarkThemeOrNightMode: context/theme null -> false");
            }
            return false;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUIEffectDarkMode);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        boolean z4 = (context.getResources().getConfiguration().uiMode & 48) == 32;
        if (z2) {
            z = true;
        } else if (!z3) {
            z = z4;
        }
        if (COUIMaterialEffect.INSTANCE.getDEBUG$coui_support_effect_release()) {
            StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("isCOUIDarkThemeOrNightMode: ", " (", z2 ? "isCOUIDarkTheme" : z3 ? "isCOUILightTheme" : "uiModeNight", z, ") dark=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(" light=", " night=", sbM, z2, z3);
            sbM.append(z4);
            sbM.append(" ctx=");
            sbM.append(context.getClass().getSimpleName());
            Log.d(COUIMaterialEffect.TAG, sbM.toString());
        }
        return z;
    }
}
