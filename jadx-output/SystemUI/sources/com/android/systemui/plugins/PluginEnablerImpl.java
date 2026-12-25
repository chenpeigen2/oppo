package com.android.systemui.plugins;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.shared.plugins.PluginEnabler;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PluginEnablerImpl implements PluginEnabler {
    private static final String CRASH_DISABLED_PLUGINS_PREF_FILE = "auto_disabled_plugins_prefs";
    private static final String TAG = "PluginEnablerImpl";
    private final SharedPreferences autoDisabledPrefs;
    private final Context hostContext;
    private final PackageManager packageManager;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public PluginEnablerImpl(Context context, PackageManager packageManager) {
        this.hostContext = context;
        this.packageManager = packageManager;
        this.autoDisabledPrefs = context.getSharedPreferences(CRASH_DISABLED_PLUGINS_PREF_FILE, 0);
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public PluginEnabler.DisableReason getDisableReason(ComponentName componentName) {
        return isEnabled(componentName) ? PluginEnabler.DisableReason.ENABLED : PluginEnabler.DisableReason.Companion.fromValue(this.autoDisabledPrefs.getInt(componentName.flattenToString(), PluginEnabler.DisableReason.DISABLED_UNKNOWN.getValue()));
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public boolean isEnabled(ComponentName componentName) {
        try {
            return this.packageManager.getComponentEnabledSetting(componentName) != 2;
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Package Manager Exception", e);
            return false;
        }
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public void setDisabled(ComponentName componentName, PluginEnabler.DisableReason disableReason) {
        boolean z = disableReason == PluginEnabler.DisableReason.ENABLED;
        this.packageManager.setComponentEnabledSetting(componentName, z ? 1 : 2, 1);
        SharedPreferences.Editor editorEdit = this.autoDisabledPrefs.edit();
        String strFlattenToString = componentName.flattenToString();
        if (z) {
            editorEdit.remove(strFlattenToString);
        } else {
            editorEdit.putInt(strFlattenToString, disableReason.getValue());
        }
        editorEdit.apply();
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public void setEnabled(ComponentName componentName) {
        setDisabled(componentName, PluginEnabler.DisableReason.ENABLED);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ PluginEnablerImpl(Context context, PackageManager packageManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? context.getPackageManager() : packageManager);
    }
}
