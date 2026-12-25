package com.android.systemui.tuner;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import com.android.systemui.R;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.ShortcutPicker;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShortcutPicker$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutPicker f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ PreferenceScreen f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ShortcutPicker$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Resources.NotFoundException {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ShortcutPicker shortcutPicker = this.f$0;
                Context context = this.f$1;
                PreferenceScreen preferenceScreen = this.f$2;
                PreferenceCategory preferenceCategory = (PreferenceCategory) this.f$3;
                LauncherActivityInfo launcherActivityInfo = (LauncherActivityInfo) obj;
                int i2 = ShortcutPicker.$r8$clinit;
                try {
                    List<ShortcutParser.Shortcut> shortcuts = new ShortcutParser(shortcutPicker.getContext(), launcherActivityInfo.getComponentName()).getShortcuts();
                    ShortcutPicker.AppPreference appPreference = new ShortcutPicker.AppPreference(context, 0);
                    appPreference.mInfo = launcherActivityInfo;
                    appPreference.setTitle(context.getString(R.string.tuner_launch_app, launcherActivityInfo.getLabel()));
                    appPreference.setSummary(context.getString(R.string.tuner_app, launcherActivityInfo.getLabel()));
                    VarHandle.storeStoreFence();
                    shortcutPicker.mSelectablePreferences.add(appPreference);
                    if (shortcuts.size() != 0) {
                        preferenceScreen.addPreference(appPreference);
                        ShortcutPicker$$ExternalSyntheticLambda0 shortcutPicker$$ExternalSyntheticLambda0 = new ShortcutPicker$$ExternalSyntheticLambda0(i);
                        shortcutPicker$$ExternalSyntheticLambda0.f$0 = shortcutPicker;
                        shortcutPicker$$ExternalSyntheticLambda0.f$1 = context;
                        shortcutPicker$$ExternalSyntheticLambda0.f$3 = launcherActivityInfo;
                        shortcutPicker$$ExternalSyntheticLambda0.f$2 = preferenceScreen;
                        VarHandle.storeStoreFence();
                        shortcuts.forEach(shortcutPicker$$ExternalSyntheticLambda0);
                    } else {
                        preferenceCategory.addPreference(appPreference);
                    }
                    break;
                } catch (PackageManager.NameNotFoundException unused) {
                    return;
                }
            default:
                ShortcutPicker shortcutPicker2 = this.f$0;
                Context context2 = this.f$1;
                LauncherActivityInfo launcherActivityInfo2 = (LauncherActivityInfo) this.f$3;
                PreferenceScreen preferenceScreen2 = this.f$2;
                ShortcutParser.Shortcut shortcut = (ShortcutParser.Shortcut) obj;
                int i3 = ShortcutPicker.$r8$clinit;
                shortcutPicker2.getClass();
                CharSequence label = launcherActivityInfo2.getLabel();
                ShortcutPicker.AppPreference appPreference2 = new ShortcutPicker.AppPreference(context2, i);
                appPreference2.mInfo = shortcut;
                appPreference2.setTitle(shortcut.label);
                appPreference2.setSummary(context2.getString(R.string.tuner_app, label));
                VarHandle.storeStoreFence();
                shortcutPicker2.mSelectablePreferences.add(appPreference2);
                preferenceScreen2.addPreference(appPreference2);
                break;
        }
    }
}
