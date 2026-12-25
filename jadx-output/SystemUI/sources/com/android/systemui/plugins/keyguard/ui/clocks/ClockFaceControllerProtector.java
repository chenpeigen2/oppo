package com.android.systemui.plugins.keyguard.ui.clocks;

import android.util.Log;
import android.view.View;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClockFaceControllerProtector implements ClockFaceController, PluginWrapper<ClockFaceController> {
    private static final String CLASS = "ClockFaceController";
    private static final String TAG = "ClockFaceControllerProtector";
    private boolean mHasError = false;
    private ClockFaceController mInstance;
    private ProtectedPluginListener mListener;

    private ClockFaceControllerProtector(ClockFaceController clockFaceController, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockFaceController;
        this.mListener = protectedPluginListener;
    }

    public static ClockFaceControllerProtector protect(ClockFaceController clockFaceController, ProtectedPluginListener protectedPluginListener) {
        return clockFaceController instanceof ClockFaceControllerProtector ? (ClockFaceControllerProtector) clockFaceController : new ClockFaceControllerProtector(clockFaceController, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockAnimations getAnimations() throws Exception {
        try {
            return ClockAnimationsProtector.protect(this.mInstance.getAnimations(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getAnimations", e);
            this.mHasError = this.mListener.onFail(CLASS, "getAnimations", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getAnimations", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getAnimations", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockFaceConfig getConfig() throws Exception {
        try {
            return this.mInstance.getConfig();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getConfig", e);
            this.mHasError = this.mListener.onFail(CLASS, "getConfig", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getConfig", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getConfig", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockFaceEvents getEvents() throws Exception {
        try {
            return ClockFaceEventsProtector.protect(this.mInstance.getEvents(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getEvents", e);
            this.mHasError = this.mListener.onFail(CLASS, "getEvents", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getEvents", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getEvents", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ClockFaceLayout getLayout() throws Exception {
        try {
            return ClockFaceLayoutProtector.protect(this.mInstance.getLayout(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getLayout", e);
            this.mHasError = this.mListener.onFail(CLASS, "getLayout", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getLayout", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getLayout", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public ThemeConfig getTheme() throws Exception {
        try {
            return this.mInstance.getTheme();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getTheme", e);
            this.mHasError = this.mListener.onFail(CLASS, "getTheme", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getTheme", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getTheme", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public View getView() throws Exception {
        try {
            return this.mInstance.getView();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getView", e);
            this.mHasError = this.mListener.onFail(CLASS, "getView", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getView", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getView", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController
    public void setTheme(ThemeConfig themeConfig) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.setTheme(themeConfig);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: setTheme", e);
            this.mHasError = this.mListener.onFail(CLASS, "setTheme", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: setTheme", e2);
            this.mHasError = this.mListener.onFail(CLASS, "setTheme", e2);
        }
    }

    public String toString() {
        return String.format("ClockFaceControllerProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockFaceController getPlugin() {
        return this.mInstance;
    }
}
