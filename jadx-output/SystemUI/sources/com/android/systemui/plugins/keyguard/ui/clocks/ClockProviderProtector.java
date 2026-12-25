package com.android.systemui.plugins.keyguard.ui.clocks;

import android.content.Context;
import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ClockProviderProtector implements ClockProvider, PluginWrapper<ClockProvider> {
    private static final String CLASS = "ClockProvider";
    private static final String TAG = "ClockProviderProtector";
    private boolean mHasError = false;
    private ClockProvider mInstance;
    private ProtectedPluginListener mListener;

    private ClockProviderProtector(ClockProvider clockProvider, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = clockProvider;
        this.mListener = protectedPluginListener;
    }

    public static ClockProviderProtector protect(ClockProvider clockProvider, ProtectedPluginListener protectedPluginListener) {
        return clockProvider instanceof ClockProviderProtector ? (ClockProviderProtector) clockProvider : new ClockProviderProtector(clockProvider, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public ClockController createClock(Context context, ClockSettings clockSettings) {
        if (this.mHasError) {
            return null;
        }
        try {
            return ClockControllerProtector.protect(this.mInstance.createClock(context, clockSettings), this.mListener);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: createClock", e);
            this.mHasError = this.mListener.onFail(CLASS, "createClock", e);
            return null;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: createClock", e2);
            this.mHasError = this.mListener.onFail(CLASS, "createClock", e2);
            return null;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public ClockPickerConfig getClockPickerConfig(ClockSettings clockSettings) {
        if (this.mHasError) {
            return new ClockPickerConfig("", "", "", null);
        }
        try {
            return this.mInstance.getClockPickerConfig(clockSettings);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getClockPickerConfig", e);
            this.mHasError = this.mListener.onFail(CLASS, "getClockPickerConfig", e);
            return new ClockPickerConfig("", "", "", null);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getClockPickerConfig", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getClockPickerConfig", e2);
            return new ClockPickerConfig("", "", "", null);
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public List<ClockMetadata> getClocks() {
        if (this.mHasError) {
            return new ArrayList();
        }
        try {
            return this.mInstance.getClocks();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getClocks", e);
            this.mHasError = this.mListener.onFail(CLASS, "getClocks", e);
            return new ArrayList();
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getClocks", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getClocks", e2);
            return new ArrayList();
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider
    public void initialize(ClockMessageBuffers clockMessageBuffers) {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.initialize(clockMessageBuffers);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: initialize", e);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e);
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: initialize", e2);
            this.mHasError = this.mListener.onFail(CLASS, "initialize", e2);
        }
    }

    public String toString() {
        return String.format("ClockProviderProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.systemui.plugins.PluginWrapper
    public ClockProvider getPlugin() {
        return this.mInstance;
    }
}
