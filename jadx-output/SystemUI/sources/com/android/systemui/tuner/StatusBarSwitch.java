package com.android.systemui.tuner;

import android.app.ActivityManager;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.AttributeSet;
import androidx.preference.SwitchPreference;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class StatusBarSwitch extends SwitchPreference implements TunerService.Tunable {
    public Set mHideList;

    public StatusBarSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setList(Set<String> set) {
        Settings.Secure.putStringForUser(getContext().getContentResolver(), ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY, TextUtils.join(",", set), ActivityManager.getCurrentUser());
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        registerDependency();
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(this, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).removeTunable(this);
        unregisterDependency();
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
            this.mHideList = StatusBarIconController.getIconHideList(getContext(), str2);
            setChecked(!r2.contains(getKey()));
        }
    }

    @Override // androidx.preference.Preference
    public final void persistBoolean(boolean z) {
        Set set = this.mHideList;
        if (z) {
            if (((ArraySet) set).remove(getKey())) {
                MetricsLogger.action(getContext(), 233, getKey());
                setList(this.mHideList);
                return;
            }
            return;
        }
        if (((ArraySet) set).contains(getKey())) {
            return;
        }
        MetricsLogger.action(getContext(), 234, getKey());
        ((ArraySet) this.mHideList).add(getKey());
        setList(this.mHideList);
    }
}
