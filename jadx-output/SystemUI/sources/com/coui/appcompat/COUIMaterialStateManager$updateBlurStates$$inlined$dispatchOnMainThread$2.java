package com.coui.appcompat;

import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIMaterialStateManager$updateBlurStates$$inlined$dispatchOnMainThread$2 implements Runnable {
    public /* synthetic */ boolean $newState$inlined;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = COUIMaterialStateManager.materialStateListeners.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            OnMaterialStateChangeListener onMaterialStateChangeListener = (OnMaterialStateChangeListener) weakReference.get();
            if (onMaterialStateChangeListener == null) {
                COUIMaterialStateManager.materialStateListeners.remove(weakReference);
            } else {
                onMaterialStateChangeListener.onMaterialStateChange(16, this.$newState$inlined);
            }
        }
    }
}
