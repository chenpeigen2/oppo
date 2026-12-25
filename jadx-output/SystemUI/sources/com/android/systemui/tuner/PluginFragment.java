package com.android.systemui.tuner;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.view.View;
import androidx.preference.PreferenceFragment;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreference;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.plugins.PluginEnablerImpl;
import com.android.systemui.shared.plugins.PackageConfig;
import com.android.systemui.shared.plugins.PluginActionManager;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginPrefs;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PluginFragment extends PreferenceFragment {
    public static final /* synthetic */ int $r8$clinit = 0;
    public PluginEnablerImpl mPluginEnabler;
    public PluginPrefs mPluginPrefs;
    public final AnonymousClass1 mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.tuner.PluginFragment.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            PluginFragment pluginFragment = PluginFragment.this;
            int i = PluginFragment.$r8$clinit;
            pluginFragment.loadPrefs();
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PluginPreference extends SwitchPreference {
        public boolean mHasSettings;
        public PackageInfo mInfo;
        public PluginEnablerImpl mPluginEnabler;

        @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
        public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
            super.onBindViewHolder(preferenceViewHolder);
            preferenceViewHolder.findViewById(R.id.settings).setVisibility(this.mHasSettings ? 0 : 8);
            preferenceViewHolder.findViewById(R.id.divider).setVisibility(this.mHasSettings ? 0 : 8);
            View viewFindViewById = preferenceViewHolder.findViewById(R.id.settings);
            PluginFragment$PluginPreference$$ExternalSyntheticLambda0 pluginFragment$PluginPreference$$ExternalSyntheticLambda0 = new PluginFragment$PluginPreference$$ExternalSyntheticLambda0();
            pluginFragment$PluginPreference$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(pluginFragment$PluginPreference$$ExternalSyntheticLambda0);
            View view = preferenceViewHolder.itemView;
            PluginFragment$PluginPreference$$ExternalSyntheticLambda1 pluginFragment$PluginPreference$$ExternalSyntheticLambda1 = new PluginFragment$PluginPreference$$ExternalSyntheticLambda1();
            pluginFragment$PluginPreference$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            view.setOnLongClickListener(pluginFragment$PluginPreference$$ExternalSyntheticLambda1);
        }

        @Override // androidx.preference.Preference
        public final void persistBoolean(boolean z) {
            PackageInfo packageInfo;
            int i = 0;
            boolean z2 = false;
            while (true) {
                packageInfo = this.mInfo;
                if (i >= packageInfo.services.length) {
                    break;
                }
                PackageInfo packageInfo2 = this.mInfo;
                ComponentName componentName = new ComponentName(packageInfo2.packageName, packageInfo2.services[i].name);
                if (this.mPluginEnabler.isEnabled(componentName) != z) {
                    PluginEnablerImpl pluginEnablerImpl = this.mPluginEnabler;
                    if (z) {
                        pluginEnablerImpl.setEnabled(componentName);
                    } else {
                        pluginEnablerImpl.setDisabled(componentName, PluginEnabler.DisableReason.DISABLED_MANUALLY);
                    }
                    z2 = true;
                }
                i++;
            }
            if (z2) {
                String str = packageInfo.packageName;
                getContext().sendBroadcast(new Intent("com.android.systemui.action.PLUGIN_CHANGED", str != null ? Uri.fromParts("package", str, null) : null));
            }
        }
    }

    public final void loadPrefs() {
        PackageConfig packageConfig = (PackageConfig) Dependency.sDependency.getDependencyInner(PackageConfig.class);
        PreferenceScreen preferenceScreenCreatePreferenceScreen = getPreferenceManager().createPreferenceScreen(getContext());
        preferenceScreenCreatePreferenceScreen.setOrderingAsAdded(false);
        Context context = getPreferenceManager().getContext();
        this.mPluginPrefs = new PluginPrefs(getContext());
        PackageManager packageManager = getContext().getPackageManager();
        Set<String> pluginList = this.mPluginPrefs.getPluginList();
        ArrayMap arrayMap = new ArrayMap();
        for (String str : pluginList) {
            String strReplace = str.replace("com.android.systemui.action.PLUGIN_", "");
            StringBuilder sb = new StringBuilder();
            for (String str2 : strReplace.split("_")) {
                if (sb.length() != 0) {
                    sb.append(' ');
                }
                sb.append(str2.substring(0, 1));
                sb.append(str2.substring(1).toLowerCase());
            }
            String string = sb.toString();
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent(str), 512).iterator();
            while (it.hasNext()) {
                String str3 = it.next().serviceInfo.packageName;
                if (!arrayMap.containsKey(str3)) {
                    arrayMap.put(str3, new ArraySet());
                }
                ((ArraySet) arrayMap.get(str3)).add(string);
            }
        }
        List<PackageInfo> packagesHoldingPermissions = packageManager.getPackagesHoldingPermissions(new String[]{PluginActionManager.PLUGIN_PERMISSION}, 516);
        PluginFragment$$ExternalSyntheticLambda0 pluginFragment$$ExternalSyntheticLambda0 = new PluginFragment$$ExternalSyntheticLambda0();
        pluginFragment$$ExternalSyntheticLambda0.f$0 = this;
        pluginFragment$$ExternalSyntheticLambda0.f$1 = arrayMap;
        pluginFragment$$ExternalSyntheticLambda0.f$2 = packageConfig;
        pluginFragment$$ExternalSyntheticLambda0.f$3 = context;
        pluginFragment$$ExternalSyntheticLambda0.f$4 = preferenceScreenCreatePreferenceScreen;
        VarHandle.storeStoreFence();
        packagesHoldingPermissions.forEach(pluginFragment$$ExternalSyntheticLambda0);
        setPreferenceScreen(preferenceScreenCreatePreferenceScreen);
    }

    @Override // androidx.preference.PreferenceFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        getContext().registerReceiver(this.mReceiver, intentFilter);
        getContext().registerReceiver(this.mReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
    }

    @Override // androidx.preference.PreferenceFragment
    public final void onCreatePreferences(Bundle bundle, String str) {
        this.mPluginEnabler = new PluginEnablerImpl(getContext(), getContext().getPackageManager());
        loadPrefs();
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        getContext().unregisterReceiver(this.mReceiver);
    }
}
