package com.oplus.systemui.separate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.tuner.TunerService;
import com.oplus.systemui.qs.OplusQuickStatusBarHeaderController;
import com.oplus.systemui.qs.privacy.HeaderPrivacyIconsControllerFactory;
import com.oplus.systemui.statusbar.phone.policy.OplusPolicyObserver;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class QSHeaderFactory {
    private final LocationBasedBatteryViewModel batteryViewModel;
    private final Context context;
    private final FeatureFlags featureFlags;
    private final HeaderPrivacyIconsControllerFactory headerPrivacyIconsControllerFactory;
    private final PerDisplayRepository mPerDisplaySubcomponentRepo;
    private final OplusMobileIconsInteractor oplusMobileIconsInteractor;
    private final OplusPolicyObserver oplusPolicyObserver;
    private final ShadeCarrierGroupController.Builder qsCarrierGroupControllerBuilder;
    private final OplusSeparateNotificationAndQSState separateNotificationAndQSState;
    private final ShadeExpansionStateManager shadeExpansionStateManager;
    private final StatusBarIconController statusBarIconController;
    private final TintedIconManager.Factory tintedIconManagerFactory;
    private final TunerService tunerService;

    public QSHeaderFactory(Context context, HeaderPrivacyIconsControllerFactory headerPrivacyIconsControllerFactory, StatusBarIconController statusBarIconController, ShadeCarrierGroupController.Builder builder, FeatureFlags featureFlags, PerDisplayRepository perDisplayRepository, ShadeExpansionStateManager shadeExpansionStateManager, TintedIconManager.Factory factory, LocationBasedBatteryViewModel locationBasedBatteryViewModel, TunerService tunerService, OplusPolicyObserver oplusPolicyObserver, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, OplusMobileIconsInteractor oplusMobileIconsInteractor) {
        this.context = context;
        this.headerPrivacyIconsControllerFactory = headerPrivacyIconsControllerFactory;
        this.statusBarIconController = statusBarIconController;
        this.qsCarrierGroupControllerBuilder = builder;
        this.featureFlags = featureFlags;
        this.mPerDisplaySubcomponentRepo = perDisplayRepository;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.tintedIconManagerFactory = factory;
        this.batteryViewModel = locationBasedBatteryViewModel;
        this.tunerService = tunerService;
        this.oplusPolicyObserver = oplusPolicyObserver;
        this.separateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.oplusMobileIconsInteractor = oplusMobileIconsInteractor;
    }

    public final OplusQuickStatusBarHeaderController create(BaseQuickStatusBarHeader baseQuickStatusBarHeader) {
        if (baseQuickStatusBarHeader == null) {
            baseQuickStatusBarHeader = (BaseQuickStatusBarHeader) LayoutInflater.from(this.context).inflate(R.layout.quick_status_bar_expanded_header, (ViewGroup) null, false);
        }
        BaseQuickStatusBarHeader baseQuickStatusBarHeader2 = baseQuickStatusBarHeader;
        return new OplusQuickStatusBarHeaderController(baseQuickStatusBarHeader2, this.headerPrivacyIconsControllerFactory, (OngoingPrivacyChip) baseQuickStatusBarHeader2.requireViewById(R.id.privacy_chip), this.statusBarIconController, this.qsCarrierGroupControllerBuilder, this.featureFlags, new StatBatteryMeterViewController((StatBatteryMeterView) baseQuickStatusBarHeader2.requireViewById(R.id.batteryRemainingIcon), this.batteryViewModel, this.tunerService), this.mPerDisplaySubcomponentRepo, this.shadeExpansionStateManager, this.tintedIconManagerFactory, this.separateNotificationAndQSState, this.oplusMobileIconsInteractor);
    }
}
