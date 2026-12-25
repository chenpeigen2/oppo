package com.coui.appcompat;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class COUIMaterialStateManager$addOnMaterialStateChangedListener$$inlined$dispatchOnMainThread$1 implements Runnable {
    public /* synthetic */ OnMaterialStateChangeListener $listener$inlined;

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArrayList copyOnWriteArrayList = COUIMaterialStateManager.materialStateListeners;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Object obj = ((WeakReference) it.next()).get();
                OnMaterialStateChangeListener onMaterialStateChangeListener = this.$listener$inlined;
                if (obj == onMaterialStateChangeListener) {
                    int i = COUIMaterialStateManager.registeredFlags;
                    if ((i & 15) == 0) {
                        onMaterialStateChangeListener.onMaterialStateChange(1, COUIMaterialStateManager.MATERIAL_STROKE_ENABLE);
                        this.$listener$inlined.onMaterialStateChange(2, COUIMaterialStateManager.MATERIAL_BLUR_ENABLE);
                        OnMaterialStateChangeListener onMaterialStateChangeListener2 = this.$listener$inlined;
                        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
                        onMaterialStateChangeListener2.onMaterialStateChange(4, cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release());
                        this.$listener$inlined.onMaterialStateChange(8, cOUIMaterialStateManager.getMATERIAL_CAUSTIC_SHADOW_ENABLE$coui_support_effect_release());
                    } else {
                        if ((i & 1) == 1) {
                            onMaterialStateChangeListener.onMaterialStateChange(1, COUIMaterialStateManager.MATERIAL_STROKE_ENABLE);
                            this.$listener$inlined.onMaterialStateChange(8, COUIMaterialStateManager.INSTANCE.getMATERIAL_CAUSTIC_SHADOW_ENABLE$coui_support_effect_release());
                        }
                        if ((COUIMaterialStateManager.registeredFlags & 2) == 2) {
                            this.$listener$inlined.onMaterialStateChange(2, COUIMaterialStateManager.MATERIAL_BLUR_ENABLE);
                            this.$listener$inlined.onMaterialStateChange(4, COUIMaterialStateManager.INSTANCE.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release());
                        }
                    }
                    int i2 = COUIMaterialStateManager.registeredFlags;
                    if (i2 == 0 || (i2 & 16) == 16) {
                        this.$listener$inlined.onMaterialStateChange(16, COUIMaterialStateManager.WINDOW_BACKGROUND_BLUR_ENABLE);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
