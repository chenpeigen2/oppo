package com.android.systemui.tuner;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.os.Bundle;
import android.os.Process;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceFragment;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.TunerService;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ShortcutPicker extends PreferenceFragment implements TunerService.Tunable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public String mKey;
    public SelectablePreference mNonePreference;
    public final ArrayList mSelectablePreferences = new ArrayList();
    public TunerService mTunerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppPreference extends SelectablePreference {
        public final /* synthetic */ int $r8$classId;
        public boolean mBinding;
        public Object mInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AppPreference(Context context, int i) {
            super(context);
            this.$r8$classId = i;
        }

        @Override // androidx.preference.Preference
        public final void notifyChanged() {
            switch (this.$r8$classId) {
                case 0:
                    if (!this.mBinding) {
                        super.notifyChanged();
                        break;
                    }
                    break;
                default:
                    if (!this.mBinding) {
                        super.notifyChanged();
                        break;
                    }
                    break;
            }
        }

        @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
        public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
            switch (this.$r8$classId) {
                case 0:
                    this.mBinding = true;
                    if (getIcon() == null) {
                        setIcon(((LauncherActivityInfo) this.mInfo).getBadgedIcon(getContext().getResources().getConfiguration().densityDpi));
                    }
                    this.mBinding = false;
                    super.onBindViewHolder(preferenceViewHolder);
                    break;
                default:
                    this.mBinding = true;
                    if (getIcon() == null) {
                        setIcon(((ShortcutParser.Shortcut) this.mInfo).icon.loadDrawable(getContext()));
                    }
                    this.mBinding = false;
                    super.onBindViewHolder(preferenceViewHolder);
                    break;
            }
        }

        @Override // com.android.systemui.tuner.SelectablePreference, androidx.preference.Preference
        public final String toString() {
            switch (this.$r8$classId) {
                case 0:
                    return ((LauncherActivityInfo) this.mInfo).getComponentName().flattenToString();
                default:
                    return ((ShortcutParser.Shortcut) this.mInfo).toString();
            }
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if ("sysui_keyguard_left".equals(this.mKey)) {
            getActivity().setTitle(R.string.lockscreen_shortcut_left);
        } else {
            getActivity().setTitle(R.string.lockscreen_shortcut_right);
        }
    }

    @Override // androidx.preference.PreferenceFragment
    public final void onCreatePreferences(Bundle bundle, String str) {
        Context context = getPreferenceManager().getContext();
        PreferenceScreen preferenceScreenCreatePreferenceScreen = getPreferenceManager().createPreferenceScreen(context);
        preferenceScreenCreatePreferenceScreen.setOrderingAsAdded(true);
        PreferenceCategory preferenceCategory = new PreferenceCategory(context);
        preferenceCategory.setTitle(R.string.tuner_other_apps);
        SelectablePreference selectablePreference = new SelectablePreference(context);
        this.mNonePreference = selectablePreference;
        this.mSelectablePreferences.add(selectablePreference);
        this.mNonePreference.setTitle(R.string.lockscreen_none);
        this.mNonePreference.setIcon(R.drawable.ic_remove_circle);
        preferenceScreenCreatePreferenceScreen.addPreference(this.mNonePreference);
        List<LauncherActivityInfo> activityList = ((LauncherApps) getContext().getSystemService(LauncherApps.class)).getActivityList(null, Process.myUserHandle());
        preferenceScreenCreatePreferenceScreen.addPreference(preferenceCategory);
        ShortcutPicker$$ExternalSyntheticLambda0 shortcutPicker$$ExternalSyntheticLambda0 = new ShortcutPicker$$ExternalSyntheticLambda0(0);
        shortcutPicker$$ExternalSyntheticLambda0.f$0 = this;
        shortcutPicker$$ExternalSyntheticLambda0.f$1 = context;
        shortcutPicker$$ExternalSyntheticLambda0.f$2 = preferenceScreenCreatePreferenceScreen;
        shortcutPicker$$ExternalSyntheticLambda0.f$3 = preferenceCategory;
        VarHandle.storeStoreFence();
        activityList.forEach(shortcutPicker$$ExternalSyntheticLambda0);
        preferenceScreenCreatePreferenceScreen.removePreference(preferenceCategory);
        for (int i = 0; i < preferenceCategory.getPreferenceCount(); i++) {
            Preference preference = preferenceCategory.getPreference(0);
            preferenceCategory.removePreference(preference);
            preference.setOrder(Integer.MAX_VALUE);
            preferenceScreenCreatePreferenceScreen.addPreference(preference);
        }
        setPreferenceScreen(preferenceScreenCreatePreferenceScreen);
        this.mKey = getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        TunerService tunerService = (TunerService) Dependency.sDependency.getDependencyInner(TunerService.class);
        this.mTunerService = tunerService;
        tunerService.addTunable(this, this.mKey);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.mTunerService.removeTunable(this);
    }

    @Override // androidx.preference.PreferenceFragment, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
    public final boolean onPreferenceTreeClick(Preference preference) {
        this.mTunerService.setValue(this.mKey, preference.toString());
        getActivity().onBackPressed();
        return true;
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayList = this.mSelectablePreferences;
        ShortcutPicker$$ExternalSyntheticLambda1 shortcutPicker$$ExternalSyntheticLambda1 = new ShortcutPicker$$ExternalSyntheticLambda1();
        shortcutPicker$$ExternalSyntheticLambda1.f$0 = str2;
        VarHandle.storeStoreFence();
        arrayList.forEach(shortcutPicker$$ExternalSyntheticLambda1);
    }
}
