package com.android.systemui.tuner;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.AttributeSet;
import androidx.preference.DropDownPreference;
import com.android.systemui.Dependency;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ClockPreference extends DropDownPreference implements TunerService.Tunable {
    public final String mClock;
    public boolean mClockEnabled;
    public boolean mHasSeconds;
    public boolean mHasSetValue;
    public ArraySet mHideList;
    public boolean mReceivedClock;
    public boolean mReceivedSeconds;

    public ClockPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mClock = context.getString(17042141);
        setEntryValues(new CharSequence[]{"seconds", "default", "disabled"});
    }

    @Override // androidx.preference.Preference
    public final void onAttached() {
        registerDependency();
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(this, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY, ClockInteractor.CLOCK_SECONDS_TUNER_KEY);
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).removeTunable(this);
        unregisterDependency();
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
            this.mReceivedClock = true;
            this.mHideList = StatusBarIconController.getIconHideList(getContext(), str2);
            this.mClockEnabled = !r3.contains(this.mClock);
        } else if (ClockInteractor.CLOCK_SECONDS_TUNER_KEY.equals(str)) {
            this.mReceivedSeconds = true;
            this.mHasSeconds = (str2 == null || Integer.parseInt(str2) == 0) ? false : true;
        }
        if (!this.mHasSetValue && this.mReceivedClock && this.mReceivedSeconds) {
            this.mHasSetValue = true;
            boolean z = this.mClockEnabled;
            if (z && this.mHasSeconds) {
                setValue("seconds");
            } else if (z) {
                setValue("default");
            } else {
                setValue("disabled");
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void persistString(String str) {
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).setValue("seconds".equals(str) ? 1 : 0, ClockInteractor.CLOCK_SECONDS_TUNER_KEY);
        boolean zEquals = "disabled".equals(str);
        ArraySet arraySet = this.mHideList;
        String str2 = this.mClock;
        if (zEquals) {
            arraySet.add(str2);
        } else {
            arraySet.remove(str2);
        }
        ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).setValue(ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY, TextUtils.join(",", this.mHideList));
    }
}
