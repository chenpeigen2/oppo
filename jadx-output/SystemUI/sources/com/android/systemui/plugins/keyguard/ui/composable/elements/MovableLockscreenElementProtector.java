package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.MovableElementContentScope;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MovableLockscreenElementProtector implements MovableLockscreenElement, PluginWrapper<MovableLockscreenElement> {
    private static final String CLASS = "MovableLockscreenElement";
    private static final String TAG = "MovableLockscreenElementProtector";
    private boolean mHasError = false;
    private MovableLockscreenElement mInstance;
    private ProtectedPluginListener mListener;

    private MovableLockscreenElementProtector(MovableLockscreenElement movableLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = movableLockscreenElement;
        this.mListener = protectedPluginListener;
    }

    public static MovableLockscreenElementProtector protect(MovableLockscreenElement movableLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        return movableLockscreenElement instanceof MovableLockscreenElementProtector ? (MovableLockscreenElementProtector) movableLockscreenElement : new MovableLockscreenElementProtector(movableLockscreenElement, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
    public void LockscreenElement(LockscreenScope<? extends MovableElementContentScope> lockscreenScope, Composer composer, int i) throws Exception {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.LockscreenElement(lockscreenScope, composer, i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e);
            this.mHasError = this.mListener.onFail(CLASS, "LockscreenElement", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e2);
            this.mHasError = this.mListener.onFail(CLASS, "LockscreenElement", e2);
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
    public MovableElementKey getKey() throws Exception {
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
        return String.format("MovableLockscreenElementProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public MovableLockscreenElement getPlugin() {
        return this.mInstance;
    }
}
