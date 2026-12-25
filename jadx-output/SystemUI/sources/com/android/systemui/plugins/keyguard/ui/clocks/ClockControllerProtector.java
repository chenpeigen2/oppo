package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.res.Configuration;
import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClockControllerProtector implements ClockController, PluginWrapper<ClockController> {
    private static final String CLASS = "ClockController";
    private static final String TAG = "ClockControllerProtector";
    private boolean mHasError = false;
    private ClockController mInstance;
    private ProtectedPluginListener mListener;

    private ClockControllerProtector(ClockController clockController, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockController;
        this.mListener = protectedPluginListener;
    }

    public static ClockControllerProtector protect(ClockController clockController, ProtectedPluginListener protectedPluginListener) {
        return clockController instanceof ClockControllerProtector ? (ClockControllerProtector) clockController : new ClockControllerProtector(clockController, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void dump(PrintWriter printWriter) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.dump(printWriter);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: dump", e);
            this.mHasError = this.mListener.onFail(CLASS, "dump", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: dump", e2);
            this.mHasError = this.mListener.onFail(CLASS, "dump", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public int getClockOffsetY() {
        if (this.mHasError) {
            return 0;
        }
        try {
            return this.mInstance.getClockOffsetY();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getClockOffsetY", e);
            this.mHasError = this.mListener.onFail(CLASS, "getClockOffsetY", e);
            return 0;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getClockOffsetY", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getClockOffsetY", e2);
            return 0;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockConfig getConfig() throws Exception {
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

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEventListeners getEventListeners() throws Exception {
        try {
            return this.mInstance.getEventListeners();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getEventListeners", e);
            this.mHasError = this.mListener.onFail(CLASS, "getEventListeners", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getEventListeners", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getEventListeners", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockEvents getEvents() throws Exception {
        try {
            return ClockEventsProtector.protect(this.mInstance.getEvents(), this.mListener);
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

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockFaceController getLargeClock() throws Exception {
        try {
            return ClockFaceControllerProtector.protect(this.mInstance.getLargeClock(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getLargeClock", e);
            this.mHasError = this.mListener.onFail(CLASS, "getLargeClock", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getLargeClock", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getLargeClock", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public ClockFaceController getSmallClock() throws Exception {
        try {
            return ClockFaceControllerProtector.protect(this.mInstance.getSmallClock(), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getSmallClock", e);
            this.mHasError = this.mListener.onFail(CLASS, "getSmallClock", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getSmallClock", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getSmallClock", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void initialize(boolean z, float f, float f2) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.initialize(z, f, f2);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: initialize", e);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: initialize", e2);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e2);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void release() {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.release();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: release", e);
            this.mHasError = this.mListener.onFail(CLASS, "release", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: release", e2);
            this.mHasError = this.mListener.onFail(CLASS, "release", e2);
        }
    }

    public String toString() {
        return String.format("ClockControllerProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public void updateContext(Configuration configuration) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.updateContext(configuration);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: updateContext", e);
            this.mHasError = this.mListener.onFail(CLASS, "updateContext", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: updateContext", e2);
            this.mHasError = this.mListener.onFail(CLASS, "updateContext", e2);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockController getPlugin() {
        return this.mInstance;
    }
}
