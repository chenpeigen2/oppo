package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import androidx.preference.PreferenceScreen;
import com.android.systemui.R;
import com.android.systemui.plugins.PluginEnablerImpl;
import com.android.systemui.shared.plugins.PackageConfig;
import com.android.systemui.tuner.PluginFragment;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PluginFragment$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PluginFragment f$0;
    public /* synthetic */ ArrayMap f$1;
    public /* synthetic */ PackageConfig f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ PreferenceScreen f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PluginFragment pluginFragment = this.f$0;
        ArrayMap arrayMap = this.f$1;
        PackageConfig packageConfig = this.f$2;
        Context context = this.f$3;
        PreferenceScreen preferenceScreen = this.f$4;
        PackageInfo packageInfo = (PackageInfo) obj;
        int i = PluginFragment.$r8$clinit;
        if (arrayMap.containsKey(packageInfo.packageName) && !packageConfig.isPackagePrivileged(packageInfo.packageName)) {
            PluginEnablerImpl pluginEnablerImpl = pluginFragment.mPluginEnabler;
            PluginFragment.PluginPreference pluginPreference = new PluginFragment.PluginPreference(context);
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            pluginPreference.mHasSettings = packageManager.resolveActivity(new Intent("com.android.systemui.action.PLUGIN_SETTINGS").setPackage(packageInfo.packageName), 0) != null;
            pluginPreference.mInfo = packageInfo;
            pluginPreference.mPluginEnabler = pluginEnablerImpl;
            pluginPreference.setTitle(packageInfo.applicationInfo.loadLabel(packageManager));
            int i2 = 0;
            while (true) {
                if (i2 >= pluginPreference.mInfo.services.length) {
                    z = true;
                    break;
                }
                PackageInfo packageInfo2 = pluginPreference.mInfo;
                if (!pluginPreference.mPluginEnabler.isEnabled(new ComponentName(packageInfo2.packageName, packageInfo2.services[i2].name))) {
                    break;
                } else {
                    i2++;
                }
            }
            pluginPreference.setChecked(z);
            pluginPreference.setWidgetLayoutResource(R.layout.tuner_widget_settings_switch);
            VarHandle.storeStoreFence();
            StringBuilder sb = new StringBuilder("Plugins: ");
            ArraySet arraySet = (ArraySet) arrayMap.get(packageInfo.packageName);
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arraySet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (sb2.length() != 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
            }
            sb.append(sb2.toString());
            pluginPreference.setSummary(sb.toString());
            preferenceScreen.addPreference(pluginPreference);
        }
    }
}
