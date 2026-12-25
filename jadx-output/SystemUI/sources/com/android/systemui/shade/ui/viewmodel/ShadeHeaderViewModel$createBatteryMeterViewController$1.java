package com.android.systemui.shade.ui.viewmodel;

import android.view.View;
import com.android.systemui.battery.BatteryMeterView;
import com.android.systemui.battery.BatteryMeterViewController;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class ShadeHeaderViewModel$createBatteryMeterViewController$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BatteryMeterViewController.Factory factory = (BatteryMeterViewController.Factory) this.receiver;
        factory.getClass();
        return new BatteryMeterViewController((BatteryMeterView) ((View) obj), (StatusBarLocation) obj2, factory.mUserTracker, factory.mConfigurationController, factory.mTunerService, factory.mMainHandler, factory.mContentResolver, factory.mFeatureFlags, factory.mBatteryController);
    }
}
