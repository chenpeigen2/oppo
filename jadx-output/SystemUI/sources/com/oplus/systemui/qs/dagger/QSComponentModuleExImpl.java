package com.oplus.systemui.qs.dagger;

import android.view.View;
import com.android.systemui.R;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.deprecated.BaseQuickStatusBarHeader;
import com.android.systemui.qs.deprecated.QSPanel;
import com.android.systemui.qs.deprecated.QuickQSPanel;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.tuner.TunerService;
import com.oplus.systemui.qs.OplusQSBottomImpl;
import com.oplus.systemui.qs.OplusQSContainerImpl;
import com.oplus.systemui.qs.OplusQSContainerImplController;
import com.oplus.systemui.qs.OplusQSFooterImpl;
import com.oplus.systemui.qs.OplusQSPanelContainer;
import com.oplus.systemui.qs.OplusQSTileMediaContainer;
import com.oplus.systemui.qs.OplusSysUiCustomImpl;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplus.systemui.qs.fake.view.QsFakeLayout;
import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;
import com.oplus.systemui.statusbar.pipeline.battery.StatBatteryMeterViewController;
import com.oplus.systemui.statusbar.pipeline.battery.ui.view.StatBatteryMeterView;
import com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel.LocationBasedBatteryViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSComponentModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String QS_USING_ORIGIN_BRIGHTNESS = "qs_using_origin_brightness";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String QS_USING_ORIGIN_BRIGHTNESS = "qs_using_origin_brightness";

        public final QSPanel provideQSPanel(View view) {
            return (QSPanel) view.requireViewById(R.id.quick_settings_panel);
        }

        public final OplusQsBaseMediaPanelView provideQsBaseMediaPanelView(View view) {
            return (OplusQsBaseMediaPanelView) view.requireViewById(R.id.oplus_qs_media_panel);
        }

        public final StatBatteryMeterViewController provideStatBatteryMeterViewController(StatBatteryMeterView statBatteryMeterView, LocationBasedBatteryViewModel locationBasedBatteryViewModel, TunerService tunerService) {
            return new StatBatteryMeterViewController(statBatteryMeterView, locationBasedBatteryViewModel, tunerService);
        }

        public final BaseQuickStatusBarHeader providesBaseQuickStatusBarHeader(View view) {
            return (BaseQuickStatusBarHeader) view.requireViewById(R.id.header);
        }

        public final StatBatteryMeterView providesBatteryMeterView(BaseQuickStatusBarHeader baseQuickStatusBarHeader) {
            return (StatBatteryMeterView) baseQuickStatusBarHeader.requireViewById(R.id.batteryRemainingIcon);
        }

        public final OplusQSBottomImpl providesOplusQSBottom(View view) {
            return (OplusQSBottomImpl) view.requireViewById(R.id.qs_bottom);
        }

        public final OplusQSCustomizer providesOplusQSCutomizer(View view) {
            return (OplusQSCustomizer) view.requireViewById(R.id.qs_customize);
        }

        public final OngoingPrivacyChip providesPrivacyChip(BaseQuickStatusBarHeader baseQuickStatusBarHeader) {
            return (OngoingPrivacyChip) baseQuickStatusBarHeader.requireViewById(R.id.privacy_chip);
        }

        public final OplusQSContainerImpl providesQSContainerImpl(View view) {
            return (OplusQSContainerImpl) view.requireViewById(R.id.quick_settings_container);
        }

        public final IQSContainerImplController providesQSContainerImplController(OplusQSContainerImplController oplusQSContainerImplController) {
            return oplusQSContainerImplController;
        }

        public final IQSCustomizerController providesQSCustomizerController(OplusQSCustomizerController oplusQSCustomizerController) {
            return oplusQSCustomizerController;
        }

        public final OplusQSFooterImpl providesQSFooterView(View view) {
            return (OplusQSFooterImpl) view.requireViewById(R.id.qs_footer);
        }

        public final boolean providesQSUsingSysUiOrigin(OplusSysUiCustomImpl oplusSysUiCustomImpl) {
            oplusSysUiCustomImpl.getClass();
            return false;
        }

        public final QsFakeLayout providesQsFakeLayout(View view) {
            return (QsFakeLayout) view.requireViewById(R.id.qs_fake_status_layout);
        }

        public final OplusQSPanelContainer providesQsPanelContainer(View view) {
            return (OplusQSPanelContainer) view.requireViewById(R.id.expanded_qs_scroll_view);
        }

        public final QuickQSPanel providesQuickQSPanel(OplusQSPanelContainer oplusQSPanelContainer) {
            return (QuickQSPanel) oplusQSPanelContainer.requireViewById(R.id.quick_qs_panel);
        }

        public final StatusIconContainer providesStatusIconContainer(BaseQuickStatusBarHeader baseQuickStatusBarHeader) {
            return (StatusIconContainer) baseQuickStatusBarHeader.requireViewById(R.id.statusIcons);
        }

        public OplusQSTileMediaContainer providesTileMediaContainer(View view) {
            return (OplusQSTileMediaContainer) view.requireViewById(R.id.oplus_qs_tile_media_container);
        }
    }

    static QSPanel provideQSPanel(View view) {
        return Companion.provideQSPanel(view);
    }
}
