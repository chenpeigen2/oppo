package com.android.systemui.tuner;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.AttributeSet;
import androidx.preference.DropDownPreference;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BatteryPreference extends DropDownPreference implements TunerService.Tunable {
    public final String mBattery;
    public boolean mBatteryEnabled;
    public boolean mHasPercentage;
    public boolean mHasSetValue;
    public ArraySet mHideList;

    public BatteryPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBattery = context.getString(17042135);
        setEntryValues(new CharSequence[]{"percent", "default", "disabled"});
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        registerDependency();
        this.mHasPercentage = Settings.System.getInt(getContext().getContentResolver(), "status_bar_show_battery_percent", 0) != 0;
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
            this.mBatteryEnabled = !r2.contains(this.mBattery);
        }
        if (this.mHasSetValue) {
            return;
        }
        this.mHasSetValue = true;
        boolean z = this.mBatteryEnabled;
        if (z && this.mHasPercentage) {
            setValue("percent");
        } else if (z) {
            setValue("default");
        } else {
            setValue("disabled");
        }
    }

    @Override // androidx.preference.Preference
    public final void persistString(String str) {
        boolean zEquals = "percent".equals(str);
        MetricsLogger.action(getContext(), 237, zEquals);
        Settings.System.putInt(getContext().getContentResolver(), "status_bar_show_battery_percent", zEquals ? 1 : 0);
        boolean zEquals2 = "disabled".equals(str);
        ArraySet arraySet = this.mHideList;
        String str2 = this.mBattery;
        if (zEquals2) {
            arraySet.add(str2);
        } else {
            arraySet.remove(str2);
        }
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).setValue(ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY, TextUtils.join(",", this.mHideList));
    }
}
