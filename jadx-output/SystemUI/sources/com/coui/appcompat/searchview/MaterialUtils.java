package com.coui.appcompat.searchview;

import android.content.Context;
import com.coui.appcompat.COUIMaterialStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class MaterialUtils {
    public static boolean isBlurEnable(Context context) {
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        if (cOUIMaterialStateManager.isLowAnimationLevel() || !COUIMaterialStateManager.materialVersionCheck() || !cOUIMaterialStateManager.checkThemeEnable(context)) {
            return false;
        }
        cOUIMaterialStateManager.getClass();
        return COUIMaterialStateManager.MATERIAL_BLUR_ENABLE;
    }

    public static boolean isMaterialForceEnable(boolean z) {
        COUIMaterialStateManager.INSTANCE.getClass();
        return COUIMaterialStateManager.materialVersionCheck() && z;
    }

    public static boolean isStrokeEnable(Context context) {
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        if (cOUIMaterialStateManager.isLowAnimationLevel() || !COUIMaterialStateManager.materialVersionCheck() || !cOUIMaterialStateManager.checkThemeEnable(context)) {
            return false;
        }
        cOUIMaterialStateManager.getClass();
        return COUIMaterialStateManager.MATERIAL_STROKE_ENABLE;
    }
}
