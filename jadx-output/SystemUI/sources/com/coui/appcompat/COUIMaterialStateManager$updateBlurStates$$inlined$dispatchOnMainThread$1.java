package com.coui.appcompat;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIMaterialStateManager$updateBlurStates$$inlined$dispatchOnMainThread$1 implements Runnable {
    public /* synthetic */ boolean $newState$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $spotlightEnable$inlined;

    public /* synthetic */ COUIMaterialStateManager$updateBlurStates$$inlined$dispatchOnMainThread$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Iterator it = COUIMaterialStateManager.materialStateListeners.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    OnMaterialStateChangeListener onMaterialStateChangeListener = (OnMaterialStateChangeListener) weakReference.get();
                    if (onMaterialStateChangeListener == null) {
                        COUIMaterialStateManager.materialStateListeners.remove(weakReference);
                    } else {
                        onMaterialStateChangeListener.onMaterialStateChange(2, this.$newState$inlined);
                        if (this.$spotlightEnable$inlined) {
                            onMaterialStateChangeListener.onMaterialStateChange(4, this.$newState$inlined);
                        }
                    }
                }
                break;
            default:
                Iterator it2 = COUIMaterialStateManager.materialStateListeners.iterator();
                while (it2.hasNext()) {
                    WeakReference weakReference2 = (WeakReference) it2.next();
                    OnMaterialStateChangeListener onMaterialStateChangeListener2 = (OnMaterialStateChangeListener) weakReference2.get();
                    if (onMaterialStateChangeListener2 == null) {
                        COUIMaterialStateManager.materialStateListeners.remove(weakReference2);
                    } else {
                        onMaterialStateChangeListener2.onMaterialStateChange(1, this.$newState$inlined);
                        if (this.$spotlightEnable$inlined) {
                            onMaterialStateChangeListener2.onMaterialStateChange(8, this.$newState$inlined);
                        }
                    }
                }
                break;
        }
    }
}
