package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class LockscreenElementProviderProtector implements LockscreenElementProvider, PluginWrapper<LockscreenElementProvider> {
    private static final String CLASS = "LockscreenElementProvider";
    private static final String TAG = "LockscreenElementProviderProtector";
    private boolean mHasError = false;
    private LockscreenElementProvider mInstance;
    private ProtectedPluginListener mListener;

    private LockscreenElementProviderProtector(LockscreenElementProvider lockscreenElementProvider, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = lockscreenElementProvider;
        this.mListener = protectedPluginListener;
    }

    public static LockscreenElementProviderProtector protect(LockscreenElementProvider lockscreenElementProvider, ProtectedPluginListener protectedPluginListener) {
        return lockscreenElementProvider instanceof LockscreenElementProviderProtector ? (LockscreenElementProviderProtector) lockscreenElementProvider : new LockscreenElementProviderProtector(lockscreenElementProvider, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<BaseLockscreenElement> getElements() {
        if (this.mHasError) {
            return new ArrayList();
        }
        try {
            List<BaseLockscreenElement> elements = this.mInstance.getElements();
            ArrayList arrayList = new ArrayList();
            Iterator<BaseLockscreenElement> it = elements.iterator();
            while (it.hasNext()) {
                arrayList.add(BaseLockscreenElementProtector.protect(it.next(), this.mListener));
            }
            return arrayList;
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getElements", e);
            this.mHasError = this.mListener.onFail(CLASS, "getElements", e);
            return new ArrayList();
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getElements", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getElements", e2);
            return new ArrayList();
        }
    }

    public String toString() {
        return String.format("LockscreenElementProviderProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public LockscreenElementProvider getPlugin() {
        return this.mInstance;
    }
}
