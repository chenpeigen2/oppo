package com.android.systemui.shade.ui.viewmodel;

import android.app.ActivityManager;
import android.content.Intent;
import android.graphics.Rect;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.IntRect;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.battery.BatteryMeterViewController;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.privacy.AbstractOngoingPrivacyChip;
import com.android.systemui.privacy.PrivacyItem;
import com.android.systemui.scene.domain.interactor.DualShadeEducationInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.domain.model.DualShadeEducationModel;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.TransitionKeys;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.PrivacyChipInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.ui.composable.ChipHighlightModel;
import com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark;
import com.android.systemui.statusbar.phone.domain.interactor.ShadeDarkIconInteractor;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierTextInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl;
import com.android.systemui.statusbar.systemstatusicons.domain.interactor.EmptySystemStatusIconBlockListInteractor;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.oplus.channel.client.data.Action;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeaderViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(ShadeHeaderViewModel.class, "isShadeAreaDark", "isShadeAreaDark()Lcom/android/systemui/statusbar/phone/domain/interactor/IsAreaDark;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, ShadeHeaderViewModel.class, "isSingleCarrier", "isSingleCarrier()Z", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "mobileSubIds", "getMobileSubIds()Ljava/util/List;", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, DeviceBasedSatelliteViewModelImpl.COL_CARRIER_TEXT, "getCarrierText()Ljava/lang/CharSequence;", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "privacyItems", "getPrivacyItems()Ljava/util/List;", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "isMicCameraIndicationEnabled", "isMicCameraIndicationEnabled()Z", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "isLocationIndicationEnabled", "isLocationIndicationEnabled()Z", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "longerDateText", "getLongerDateText()Ljava/lang/String;", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "shorterDateText", "getShorterDateText()Ljava/lang/String;", 0), new PropertyReference1Impl(ShadeHeaderViewModel.class, "useDesktopStatusBar", "getUseDesktopStatusBar()Z", 0)};
    private final ActivityStarter activityStarter;
    private final BatteryMeterViewController.Factory batteryMeterViewControllerFactory;
    private final BatteryViewModel.AlwaysShowPercent.Factory batteryViewModelFactory;
    private final ReadOnlyProperty carrierText$delegate;
    private final CarrierTextInteractor carrierTextInteractor;
    private final ClockInteractor clockInteractor;
    private final Function2 createBatteryMeterViewController;
    public final boolean disableEducationTooltips;
    private final DualShadeEducationInteractor dualShadeEducationInteractor;
    private final ReadOnlyProperty isLocationIndicationEnabled$delegate;
    private final ReadOnlyProperty isMicCameraIndicationEnabled$delegate;
    private final State isPrivacyChipEnabled$delegate;
    private final State isPrivacyChipVisible$delegate;
    private final ReadOnlyProperty isShadeAreaDark$delegate;
    private final ReadOnlyProperty isSingleCarrier$delegate;
    private final KairosNetwork kairosNetwork;
    private final ReadOnlyProperty longerDateText$delegate;
    private final Lazy mobileIconsViewModel;
    private final Lazy mobileIconsViewModelKairos;
    private final ReadOnlyProperty mobileSubIds$delegate;
    private final PrivacyChipInteractor privacyChipInteractor;
    private final ReadOnlyProperty privacyItems$delegate;
    private final SceneInteractor sceneInteractor;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ReadOnlyProperty shorterDateText$delegate;
    private final State statusBarHeightPx$delegate;
    private final StatusBarIconController statusBarIconController;
    private final EmptySystemStatusIconBlockListInteractor systemStatusIconsBlockListInteractor;
    private final SystemStatusIconsViewModel.Factory systemStatusIconsViewModelFactory;
    private final ReadOnlyProperty useDesktopStatusBar$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShadeHeaderViewModel create(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel$isShadeAreaDark$2, reason: invalid class name */
    public final class AnonymousClass2 implements IsAreaDark {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // com.android.systemui.statusbar.phone.domain.interactor.IsAreaDark
        public final boolean isDarkTheme(Rect rect) {
            return true;
        }
    }

    public ShadeHeaderViewModel(ActivityStarter activityStarter, SceneInteractor sceneInteractor, ShadeInteractor shadeInteractor, CarrierTextInteractor carrierTextInteractor, ShadeModeInteractor shadeModeInteractor, ShadeDarkIconInteractor shadeDarkIconInteractor, MobileIconsInteractor mobileIconsInteractor, Lazy lazy, EmptySystemStatusIconBlockListInteractor emptySystemStatusIconBlockListInteractor, PrivacyChipInteractor privacyChipInteractor, ClockInteractor clockInteractor, BatteryMeterViewController.Factory factory, StatusBarIconController statusBarIconController, BatteryViewModel.AlwaysShowPercent.Factory factory2, SystemStatusIconsViewModel.Factory factory3, KairosNetwork kairosNetwork, Lazy lazy2, DualShadeEducationInteractor dualShadeEducationInteractor, DesktopInteractor desktopInteractor, SystemBarUtilsState systemBarUtilsState, boolean z) {
        super(3, null, false);
        this.activityStarter = activityStarter;
        this.sceneInteractor = sceneInteractor;
        this.shadeInteractor = shadeInteractor;
        this.carrierTextInteractor = carrierTextInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.mobileIconsViewModel = lazy;
        this.systemStatusIconsBlockListInteractor = emptySystemStatusIconBlockListInteractor;
        this.privacyChipInteractor = privacyChipInteractor;
        this.clockInteractor = clockInteractor;
        this.batteryMeterViewControllerFactory = factory;
        this.statusBarIconController = statusBarIconController;
        this.batteryViewModelFactory = factory2;
        this.systemStatusIconsViewModelFactory = factory3;
        this.kairosNetwork = kairosNetwork;
        this.mobileIconsViewModelKairos = lazy2;
        this.dualShadeEducationInteractor = dualShadeEducationInteractor;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(shadeDarkIconInteractor.isShadeAreaDark(), (Flow) AnonymousClass2.INSTANCE);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isShadeAreaDark$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.createBatteryMeterViewController = new ShadeHeaderViewModel$createBatteryMeterViewController$1(2, factory, BatteryMeterViewController.Factory.class, Action.LIFE_CIRCLE_VALUE_CREATE, "create(Landroid/view/View;Lcom/android/systemui/statusbar/phone/StatusBarLocation;)Lcom/android/systemui/battery/BatteryMeterViewController;", 0);
        this.isSingleCarrier$delegate = hydratedStateOf(mobileIconsInteractor.isSingleCarrier(), (Flow) mobileIconsInteractor.isSingleCarrier().getValue()).provideDelegate(this, kPropertyArr[1]);
        Flow filteredSubscriptions = mobileIconsInteractor.getFilteredSubscriptions();
        ShadeHeaderViewModel$special$$inlined$map$1 shadeHeaderViewModel$special$$inlined$map$1 = new ShadeHeaderViewModel$special$$inlined$map$1();
        shadeHeaderViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = filteredSubscriptions;
        VarHandle.storeStoreFence();
        this.mobileSubIds$delegate = hydratedStateOf((Flow) shadeHeaderViewModel$special$$inlined$map$1, (ShadeHeaderViewModel$special$$inlined$map$1) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[2]);
        this.carrierText$delegate = hydratedStateOf(carrierTextInteractor.getCarrierText()).provideDelegate(this, kPropertyArr[3]);
        this.privacyItems$delegate = hydratedStateOf(privacyChipInteractor.getPrivacyItems()).provideDelegate(this, kPropertyArr[4]);
        this.isMicCameraIndicationEnabled$delegate = hydratedStateOf(privacyChipInteractor.isMicCameraIndicationEnabled()).provideDelegate(this, kPropertyArr[5]);
        this.isLocationIndicationEnabled$delegate = hydratedStateOf(privacyChipInteractor.isLocationIndicationEnabled()).provideDelegate(this, kPropertyArr[6]);
        ShadeHeaderViewModel$$ExternalSyntheticLambda0 shadeHeaderViewModel$$ExternalSyntheticLambda0 = new ShadeHeaderViewModel$$ExternalSyntheticLambda0(0);
        shadeHeaderViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isPrivacyChipVisible$delegate = SnapshotStateKt.derivedStateOf(shadeHeaderViewModel$$ExternalSyntheticLambda0);
        ShadeHeaderViewModel$$ExternalSyntheticLambda0 shadeHeaderViewModel$$ExternalSyntheticLambda02 = new ShadeHeaderViewModel$$ExternalSyntheticLambda0(1);
        shadeHeaderViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isPrivacyChipEnabled$delegate = SnapshotStateKt.derivedStateOf(shadeHeaderViewModel$$ExternalSyntheticLambda02);
        this.disableEducationTooltips = !z && ActivityManager.isRunningInUserTestHarness();
        this.longerDateText$delegate = hydratedStateOf(FlowKt.combine(clockInteractor.getLongerDateFormat(), clockInteractor.getCurrentTime(), new ShadeHeaderViewModel$longerDateText$2(3, null)), (Flow) "").provideDelegate(this, kPropertyArr[7]);
        this.shorterDateText$delegate = hydratedStateOf(FlowKt.combine(clockInteractor.getShorterDateFormat(), clockInteractor.getCurrentTime(), new ShadeHeaderViewModel$shorterDateText$2(3, null)), (Flow) "").provideDelegate(this, kPropertyArr[8]);
        this.statusBarHeightPx$delegate = hydratedStateOf(systemBarUtilsState.getStatusBarHeight(), "ShadeHeader#statusBarHeight", 0);
        this.useDesktopStatusBar$delegate = hydratedStateOf(desktopInteractor.getUseDesktopStatusBar(), (Flow) desktopInteractor.getUseDesktopStatusBar().getValue()).provideDelegate(this, kPropertyArr[9]);
    }

    private final boolean getUseDesktopStatusBar() {
        return ((Boolean) this.useDesktopStatusBar$delegate.getValue(this, $$delegatedProperties[9])).booleanValue();
    }

    public final boolean getAnimateNotificationsChipBounce() {
        return !this.disableEducationTooltips && this.dualShadeEducationInteractor.getEducation() == DualShadeEducationModel.ForNotificationsShade;
    }

    public final boolean getAnimateSystemIconChipBounce() {
        return !this.disableEducationTooltips && this.dualShadeEducationInteractor.getEducation() == DualShadeEducationModel.ForQuickSettingsShade;
    }

    public final BatteryViewModel.AlwaysShowPercent.Factory getBatteryViewModelFactory() {
        return this.batteryViewModelFactory;
    }

    public final CharSequence getCarrierText() {
        return (CharSequence) this.carrierText$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final Function2 getCreateBatteryMeterViewController() {
        return this.createBatteryMeterViewController;
    }

    public final ChipHighlightModel getInactiveChipHighlight() {
        return getUseDesktopStatusBar() ? ChipHighlightModel.Transparent.INSTANCE : ChipHighlightModel.Weak.INSTANCE;
    }

    public final KairosNetwork getKairosNetwork() {
        return this.kairosNetwork;
    }

    public final String getLongerDateText() {
        return (String) this.longerDateText$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final Lazy getMobileIconsViewModel() {
        return this.mobileIconsViewModel;
    }

    public final Lazy getMobileIconsViewModelKairos() {
        return this.mobileIconsViewModelKairos;
    }

    public final List<Integer> getMobileSubIds() {
        return (List) this.mobileSubIds$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final List<PrivacyItem> getPrivacyItems() {
        return (List) this.privacyItems$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final String getShorterDateText() {
        return (String) this.shorterDateText$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final int getStatusBarHeightPx() {
        return ((Number) this.statusBarHeightPx$delegate.getValue()).intValue();
    }

    public final StatusBarIconController getStatusBarIconController() {
        return this.statusBarIconController;
    }

    public final EmptySystemStatusIconBlockListInteractor getSystemStatusIconsBlockListInteractor() {
        return this.systemStatusIconsBlockListInteractor;
    }

    public final SystemStatusIconsViewModel.Factory getSystemStatusIconsViewModelFactory() {
        return this.systemStatusIconsViewModelFactory;
    }

    public final boolean isLocationIndicationEnabled() {
        return ((Boolean) this.isLocationIndicationEnabled$delegate.getValue(this, $$delegatedProperties[6])).booleanValue();
    }

    public final boolean isMicCameraIndicationEnabled() {
        return ((Boolean) this.isMicCameraIndicationEnabled$delegate.getValue(this, $$delegatedProperties[5])).booleanValue();
    }

    public final boolean isPrivacyChipVisible() {
        return ((Boolean) this.isPrivacyChipVisible$delegate.getValue()).booleanValue();
    }

    public final IsAreaDark isShadeAreaDark() {
        return (IsAreaDark) this.isShadeAreaDark$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final boolean isSingleCarrier() {
        return ((Boolean) this.isSingleCarrier$delegate.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final void onClockClicked() {
        if (this.shadeModeInteractor.isDualShade() && getUseDesktopStatusBar()) {
            toggleNotificationShade("ShadeHeaderViewModel.onClockChipClicked", false);
        } else {
            this.clockInteractor.launchClockActivity();
        }
    }

    public final void onDualShadeEducationElementBoundsChange(DualShadeEducationElement dualShadeEducationElement, IntRect intRect) {
        this.dualShadeEducationInteractor.onDualShadeEducationElementBoundsChange(dualShadeEducationElement, intRect);
    }

    public final void onNotificationIconChipClicked() {
        if (this.shadeModeInteractor.isDualShade()) {
            toggleNotificationShade("ShadeHeaderViewModel.onNotificationIconChipClicked", !getUseDesktopStatusBar());
        }
    }

    public final void onPrivacyChipClicked(AbstractOngoingPrivacyChip abstractOngoingPrivacyChip) {
        this.privacyChipInteractor.onPrivacyChipClicked(abstractOngoingPrivacyChip);
    }

    public final void onShadeCarrierGroupClicked() {
        this.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIRELESS_SETTINGS"), 0);
    }

    public final void onSystemIconChipClicked() {
        if (!this.shadeModeInteractor.isDualShade()) {
            this.shadeInteractor.collapseEitherShade("ShadeHeaderViewModel.onSystemIconChipClicked", TransitionKeys.INSTANCE.getSlightlyFasterShadeTransition());
            return;
        }
        boolean zContains = ((Set) this.sceneInteractor.getCurrentOverlays().getValue()).contains(Overlays.QuickSettingsShade);
        ShadeInteractor shadeInteractor = this.shadeInteractor;
        if (zContains) {
            BaseShadeInteractor.collapseQuickSettingsShade$default(shadeInteractor, "ShadeHeaderViewModel.onSystemIconChipClicked", TransitionKeys.INSTANCE.getSlightlyFasterShadeTransition(), 4);
        } else {
            shadeInteractor.expandQuickSettingsShade("ShadeHeaderViewModel.onSystemIconChipClicked", null);
        }
    }

    public final void toggleNotificationShade(String str, boolean z) {
        boolean zContains = ((Set) this.sceneInteractor.getCurrentOverlays().getValue()).contains(Overlays.NotificationsShade);
        ShadeInteractor shadeInteractor = this.shadeInteractor;
        if (!zContains) {
            shadeInteractor.expandNotificationsShade(str, null);
            return;
        }
        shadeInteractor.collapseNotificationsShade(str, TransitionKeys.INSTANCE.getSlightlyFasterShadeTransition());
        if (z) {
            this.clockInteractor.launchClockActivity();
        }
    }
}
