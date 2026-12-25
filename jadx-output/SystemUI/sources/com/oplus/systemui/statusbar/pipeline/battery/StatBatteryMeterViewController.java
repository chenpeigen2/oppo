package com.oplus.systemui.statusbar.pipeline.battery;

import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatBatteryMeterViewController extends ViewController {
    private final LocationBasedBatteryViewModel batteryViewModel;
    public boolean ignoreTunerUpdates;
    public boolean isSubscribedForTunerUpdates;
    private final String slotBattery;
    private final TunerService.Tunable tunable;
    private final TunerService tunerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController$onViewAttached$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(((SystemTypefaceHelper) this.receiver).mapStatusCommonTextFontWeight(((Number) obj).intValue()));
        }
    }

    public StatBatteryMeterViewController(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, TunerService tunerService) {
        super(statBatteryMeterView);
        this.batteryViewModel = locationBasedBatteryViewModel;
        this.tunerService = tunerService;
        this.slotBattery = getResources().getString(17042135);
        StatBatteryMeterViewController$tunable$1 statBatteryMeterViewController$tunable$1 = new StatBatteryMeterViewController$tunable$1();
        statBatteryMeterViewController$tunable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tunable = statBatteryMeterViewController$tunable$1;
    }

    public final void ignoreTunerUpdates() {
        this.ignoreTunerUpdates = true;
        if (this.isSubscribedForTunerUpdates) {
            this.tunerService.removeTunable(this.tunable);
            this.isSubscribedForTunerUpdates = false;
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        ((StatBatteryMeterView) this.mView).bindViewModel(this.batteryViewModel);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        if (!this.isSubscribedForTunerUpdates && !this.ignoreTunerUpdates) {
            this.tunerService.addTunable(this.tunable, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
            this.isSubscribedForTunerUpdates = true;
        }
        SystemTypefaceHelper.Companion companion = SystemTypefaceHelper.Companion;
        companion.getInstance(getContext()).addCallback((SystemTypefaceHelper.SystemUIFontCallback) this.mView, new AnonymousClass1(1, companion.getInstance(getContext()), SystemTypefaceHelper.class, "mapStatusCommonTextFontWeight", "mapStatusCommonTextFontWeight(I)I", 0));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        if (this.isSubscribedForTunerUpdates) {
            this.tunerService.removeTunable(this.tunable);
            this.isSubscribedForTunerUpdates = false;
        }
        SystemTypefaceHelper.Companion.getInstance(getContext()).removeCallback((SystemTypefaceHelper.SystemUIFontCallback) this.mView);
    }
}
