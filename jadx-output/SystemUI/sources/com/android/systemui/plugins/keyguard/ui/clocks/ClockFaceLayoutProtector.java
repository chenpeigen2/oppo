package com.android.systemui.plugins.keyguard.ui.clocks;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElementProtector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClockFaceLayoutProtector implements ClockFaceLayout, PluginWrapper<ClockFaceLayout> {
    private static final String CLASS = "ClockFaceLayout";
    private static final String TAG = "ClockFaceLayoutProtector";
    private boolean mHasError = false;
    private ClockFaceLayout mInstance;
    private ProtectedPluginListener mListener;

    private ClockFaceLayoutProtector(ClockFaceLayout clockFaceLayout, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockFaceLayout;
        this.mListener = protectedPluginListener;
    }

    public static ClockFaceLayoutProtector protect(ClockFaceLayout clockFaceLayout, ProtectedPluginListener protectedPluginListener) {
        return clockFaceLayout instanceof ClockFaceLayoutProtector ? (ClockFaceLayoutProtector) clockFaceLayout : new ClockFaceLayoutProtector(clockFaceLayout, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public void applyAodBurnIn(AodClockBurnInModel aodClockBurnInModel) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.applyAodBurnIn(aodClockBurnInModel);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: applyAodBurnIn", e);
            this.mHasError = this.mListener.onFail(CLASS, "applyAodBurnIn", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: applyAodBurnIn", e2);
            this.mHasError = this.mListener.onFail(CLASS, "applyAodBurnIn", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyConstraints(ConstraintSet constraintSet) {
        if (this.mHasError) {
            return constraintSet;
        }
        try {
            return this.mInstance.applyConstraints(constraintSet);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: applyConstraints", e);
            this.mHasError = this.mListener.onFail(CLASS, "applyConstraints", e);
            return constraintSet;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: applyConstraints", e2);
            this.mHasError = this.mListener.onFail(CLASS, "applyConstraints", e2);
            return constraintSet;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyExternalDisplayPresentationConstraints(ConstraintSet constraintSet) {
        if (this.mHasError) {
            return constraintSet;
        }
        try {
            return this.mInstance.applyExternalDisplayPresentationConstraints(constraintSet);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: applyExternalDisplayPresentationConstraints", e);
            this.mHasError = this.mListener.onFail(CLASS, "applyExternalDisplayPresentationConstraints", e);
            return constraintSet;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: applyExternalDisplayPresentationConstraints", e2);
            this.mHasError = this.mListener.onFail(CLASS, "applyExternalDisplayPresentationConstraints", e2);
            return constraintSet;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public ConstraintSet applyPreviewConstraints(ClockPreviewConfig clockPreviewConfig, ConstraintSet constraintSet) {
        if (this.mHasError) {
            return constraintSet;
        }
        try {
            return this.mInstance.applyPreviewConstraints(clockPreviewConfig, constraintSet);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: applyPreviewConstraints", e);
            this.mHasError = this.mListener.onFail(CLASS, "applyPreviewConstraints", e);
            return constraintSet;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: applyPreviewConstraints", e2);
            this.mHasError = this.mListener.onFail(CLASS, "applyPreviewConstraints", e2);
            return constraintSet;
        }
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

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public List<View> getViews() {
        if (this.mHasError) {
            return new ArrayList();
        }
        try {
            return this.mInstance.getViews();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getViews", e);
            this.mHasError = this.mListener.onFail(CLASS, "getViews", e);
            return new ArrayList();
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getViews", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getViews", e2);
            return new ArrayList();
        }
    }

    public String toString() {
        return String.format("ClockFaceLayoutProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockFaceLayout getPlugin() {
        return this.mInstance;
    }
}
