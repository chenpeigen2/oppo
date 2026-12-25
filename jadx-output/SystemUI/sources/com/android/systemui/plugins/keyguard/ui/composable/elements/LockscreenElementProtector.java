package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class LockscreenElementProtector implements LockscreenElement, PluginWrapper<LockscreenElement> {
    private static final String CLASS = "LockscreenElement";
    private static final String TAG = "LockscreenElementProtector";
    private boolean mHasError = false;
    private LockscreenElement mInstance;
    private ProtectedPluginListener mListener;

    private LockscreenElementProtector(LockscreenElement lockscreenElement, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = lockscreenElement;
        this.mListener = protectedPluginListener;
    }

    public static LockscreenElementProtector protect(LockscreenElement lockscreenElement, ProtectedPluginListener protectedPluginListener) {
        return lockscreenElement instanceof LockscreenElementProtector ? (LockscreenElementProtector) lockscreenElement : new LockscreenElementProtector(lockscreenElement, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
    public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) throws Exception {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.LockscreenElement(lockscreenScope, composer, i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e);
            this.mHasError = this.mListener.onFail(CLASS, CLASS, e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e2);
            this.mHasError = this.mListener.onFail(CLASS, CLASS, e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    public Context getContext() throws Exception {
        try {
            return this.mInstance.getContext();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getContext", e);
            this.mHasError = this.mListener.onFail(CLASS, "getContext", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getContext", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getContext", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    public ElementKey getKey() throws Exception {
        try {
            return this.mInstance.getKey();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getKey", e);
            this.mHasError = this.mListener.onFail(CLASS, "getKey", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getKey", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getKey", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    public BaseLockscreenElement.ElementSource getSource() throws Exception {
        try {
            return this.mInstance.getSource();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getSource", e);
            this.mHasError = this.mListener.onFail(CLASS, "getSource", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getSource", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getSource", e2);
            throw e2;
        }
    }

    public String toString() {
        return String.format("LockscreenElementProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public LockscreenElement getPlugin() {
        return this.mInstance;
    }
}
