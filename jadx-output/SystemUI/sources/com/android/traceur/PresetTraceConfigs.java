package com.android.traceur;

import android.os.Build;
import android.util.ArraySet;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PresetTraceConfigs {
    public static final TraceOptions BATTERY_TRACE_OPTIONS;
    public static final List BATTERY_TRACE_TAGS;
    public static final TraceOptions DEFAULT_TRACE_OPTIONS;
    public static final List DEFAULT_TRACE_TAGS;
    public static final TraceOptions PERFORMANCE_TRACE_OPTIONS;
    public static final List PERFORMANCE_TRACE_TAGS;
    public static final TraceOptions THERMAL_TRACE_OPTIONS;
    public static final List THERMAL_TRACE_TAGS;
    public static final TraceOptions UI_TRACE_OPTIONS;
    public static final List UI_TRACE_TAGS;
    public static final List USER_BUILD_DISABLED_TRACE_TAGS;
    public static Set mBatteryTagList;
    public static Set mDefaultTagList;
    public static Set mPerformanceTagList;
    public static Set mThermalTagList;
    public static Set mUiTagList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TraceOptions {
        public final boolean apps;
        public final boolean attachToBugreport;
        public final int bufferSizeKb;
        public final boolean longTrace;
        public final int maxLongTraceDurationMinutes;
        public final int maxLongTraceSizeMb;
        public final boolean winscope;

        public TraceOptions(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, int i3) {
            this.bufferSizeKb = i;
            this.winscope = z;
            this.apps = z2;
            this.longTrace = z3;
            this.attachToBugreport = z4;
            this.maxLongTraceSizeMb = i2;
            this.maxLongTraceDurationMinutes = i3;
        }
    }

    static {
        List listAsList = Arrays.asList("aidl", "am", "binder_driver", "camera", "dalvik", "disk", "freq", "gfx", "hal", "idle", "input", "memory", "memreclaim", "network", "power", "res", "sched", "ss", "sync", "thermal", "view", "webview", "wm", "workq");
        DEFAULT_TRACE_TAGS = listAsList;
        PERFORMANCE_TRACE_TAGS = listAsList;
        UI_TRACE_TAGS = listAsList;
        THERMAL_TRACE_TAGS = Arrays.asList("aidl", "am", "binder_driver", "camera", "dalvik", "disk", "freq", "gfx", "hal", "idle", "input", "memory", "memreclaim", "network", "power", "res", "sched", "ss", "sync", "thermal", "thermal_tj", "view", "webview", "wm", "workq");
        BATTERY_TRACE_TAGS = Arrays.asList("aidl", "am", "binder_driver", "network", "nnapi", "pm", "power", "ss", "thermal", "wm");
        USER_BUILD_DISABLED_TRACE_TAGS = Arrays.asList("workq", "sync");
        mDefaultTagList = null;
        mPerformanceTagList = null;
        mBatteryTagList = null;
        mThermalTagList = null;
        mUiTagList = null;
        DEFAULT_TRACE_OPTIONS = new TraceOptions(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, false, true, false, true, 10240, 30);
        PERFORMANCE_TRACE_OPTIONS = new TraceOptions(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, false, true, false, true, 10240, 30);
        BATTERY_TRACE_OPTIONS = new TraceOptions(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, false, false, true, true, 10240, 30);
        THERMAL_TRACE_OPTIONS = new TraceOptions(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, false, true, true, true, 10240, 30);
        UI_TRACE_OPTIONS = new TraceOptions(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR, true, true, true, true, 10240, 30);
    }

    public static TraceConfig getBatteryConfig() {
        if (mBatteryTagList == null) {
            ArraySet arraySet = new ArraySet(BATTERY_TRACE_TAGS);
            mBatteryTagList = arraySet;
            updateTagsIfUserBuild(arraySet);
        }
        return new TraceConfig(BATTERY_TRACE_OPTIONS, mBatteryTagList);
    }

    public static TraceConfig getDefaultConfig() {
        if (mDefaultTagList == null) {
            ArraySet arraySet = new ArraySet(DEFAULT_TRACE_TAGS);
            mDefaultTagList = arraySet;
            updateTagsIfUserBuild(arraySet);
        }
        return new TraceConfig(DEFAULT_TRACE_OPTIONS, mDefaultTagList);
    }

    public static TraceConfig getPerformanceConfig() {
        if (mPerformanceTagList == null) {
            ArraySet arraySet = new ArraySet(PERFORMANCE_TRACE_TAGS);
            mPerformanceTagList = arraySet;
            updateTagsIfUserBuild(arraySet);
        }
        return new TraceConfig(PERFORMANCE_TRACE_OPTIONS, mPerformanceTagList);
    }

    public static TraceConfig getThermalConfig() {
        if (mThermalTagList == null) {
            ArraySet arraySet = new ArraySet(THERMAL_TRACE_TAGS);
            mThermalTagList = arraySet;
            updateTagsIfUserBuild(arraySet);
        }
        return new TraceConfig(THERMAL_TRACE_OPTIONS, mThermalTagList);
    }

    public static TraceConfig getUiConfig() {
        if (mUiTagList == null) {
            ArraySet arraySet = new ArraySet(UI_TRACE_TAGS);
            mUiTagList = arraySet;
            updateTagsIfUserBuild(arraySet);
        }
        return new TraceConfig(UI_TRACE_OPTIONS, mUiTagList);
    }

    public static void updateTagsIfUserBuild(Collection collection) {
        if (Build.TYPE.equals("user")) {
            ((ArraySet) collection).removeAll(USER_BUILD_DISABLED_TRACE_TAGS);
        }
    }
}
