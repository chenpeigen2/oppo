package com.android.systemui.recordissue;

import android.content.SharedPreferences;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceState {
    public static final Companion Companion = new Companion();
    private static final String KEY_APPS = "key_apps";
    private static final String KEY_ATTACH_TO_BUGREPORT = "key_attachToBugReport";
    private static final String KEY_CUSTOM_BUFFER_SIZE_KB = "key_bufferSizeKb";
    private static final String KEY_LONG_TRACE = "key_longTrace";
    private static final String KEY_LONG_TRACE_DURATION_MINUTES = "key_maxLongTraceDurationInMinutes";
    private static final String KEY_LONG_TRACE_SIZE_MB = "key_maxLongTraceSizeMb";
    private static final String KEY_TAGS = "key_tags";
    private static final String KEY_WINSCOPE = "key_winscope";
    private final SharedPreferences prefs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CustomTraceState(SharedPreferences sharedPreferences) {
        this.prefs = sharedPreferences;
    }

    private final Set<String> getEnabledTags() {
        Set<String> stringSet = this.prefs.getStringSet(KEY_TAGS, PresetTraceConfigs.getDefaultConfig().getTags());
        return stringSet == null ? PresetTraceConfigs.getDefaultConfig().getTags() : stringSet;
    }

    private final PresetTraceConfigs.TraceOptions getOptions() {
        return new PresetTraceConfigs.TraceOptions(this.prefs.getInt(KEY_CUSTOM_BUFFER_SIZE_KB, PresetTraceConfigs.getDefaultConfig().getBufferSizeKb()), this.prefs.getBoolean(KEY_WINSCOPE, PresetTraceConfigs.getDefaultConfig().getWinscope()), this.prefs.getBoolean(KEY_APPS, PresetTraceConfigs.getDefaultConfig().getApps()), this.prefs.getBoolean(KEY_LONG_TRACE, PresetTraceConfigs.getDefaultConfig().getLongTrace()), this.prefs.getBoolean(KEY_ATTACH_TO_BUGREPORT, PresetTraceConfigs.getDefaultConfig().getAttachToBugreport()), this.prefs.getInt(KEY_LONG_TRACE_SIZE_MB, PresetTraceConfigs.getDefaultConfig().getMaxLongTraceSizeMb()), this.prefs.getInt(KEY_LONG_TRACE_DURATION_MINUTES, PresetTraceConfigs.getDefaultConfig().getMaxLongTraceDurationMinutes()));
    }

    private final void setEnabledTags(Set<String> set) {
        this.prefs.edit().putStringSet(KEY_TAGS, set).apply();
    }

    private final void setOptions(PresetTraceConfigs.TraceOptions traceOptions) {
        this.prefs.edit().putInt(KEY_CUSTOM_BUFFER_SIZE_KB, traceOptions.bufferSizeKb).putBoolean(KEY_WINSCOPE, traceOptions.winscope).putBoolean(KEY_APPS, traceOptions.apps).putBoolean(KEY_LONG_TRACE, traceOptions.longTrace).putBoolean(KEY_ATTACH_TO_BUGREPORT, traceOptions.attachToBugreport).putInt(KEY_LONG_TRACE_SIZE_MB, traceOptions.maxLongTraceSizeMb).putInt(KEY_LONG_TRACE_DURATION_MINUTES, traceOptions.maxLongTraceDurationMinutes).apply();
    }

    public final TraceConfig getTraceConfig() {
        return new TraceConfig(getOptions(), getEnabledTags());
    }

    public final void setTraceConfig(TraceConfig traceConfig) {
        setEnabledTags(traceConfig.getTags());
        setOptions(traceConfig.getOptions());
    }
}
