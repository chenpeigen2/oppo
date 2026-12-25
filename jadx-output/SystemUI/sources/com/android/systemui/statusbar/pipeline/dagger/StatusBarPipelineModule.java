package com.android.systemui.statusbar.pipeline.dagger;

import android.net.wifi.WifiManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierTextInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsState;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsStateImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsStateKairos;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.DisabledWifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StatusBarPipelineModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final CarrierTextInteractor carrierTextInteractor(Provider provider) {
            return (CarrierTextInteractor) provider.get();
        }

        public final MobileConnectionsRepository mobileConnectionsRepository(Provider provider, Provider provider2) {
            Object obj = provider.get();
            obj.getClass();
            return (MobileConnectionsRepository) obj;
        }

        public final MobileIconsInteractor mobileIconsInteractor(Provider provider, Provider provider2) {
            Object obj = provider.get();
            obj.getClass();
            return (MobileIconsInteractor) obj;
        }

        public final MobileIconsState.Factory mobileIconsStateFactory(MobileIconsStateKairos.Factory factory, MobileIconsStateImpl.Factory factory2) {
            return factory2;
        }

        public final TableLogBuffer provideBatteryTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("BatteryTableLog", 100);
        }

        public final LogBuffer provideDeviceBasedSatelliteInputLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DeviceBasedSatelliteInputLog", 200, false, null, 28);
        }

        public final TableLogBuffer provideDeviceBasedSatelliteTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("DeviceBasedSatelliteTableLog", 200);
        }

        public final LogBuffer provideMobileInputLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MobileInputLog", 300, false, null, 28);
        }

        public final TableLogBuffer provideMobileSummaryLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("MobileSummaryLog", 200);
        }

        public final LogBuffer provideMobileViewLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MobileViewLog", 100, false, null, 28);
        }

        public final RealWifiRepository provideRealWifiRepository(WifiManager wifiManager, DisabledWifiRepository disabledWifiRepository, WifiRepositoryImpl.Factory factory) {
            return wifiManager == null ? disabledWifiRepository : factory.create(wifiManager);
        }

        public final LogBuffer provideSharedConnectivityTableLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SharedConnectivityInputLog", 60, false, null, 28);
        }

        public final TableLogBuffer provideStackedMobileIconTableLog(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("StackedMobileIconTableLog", 100);
        }

        public final LogBuffer provideVerboseDeviceBasedSatelliteInputLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "VerboseDeviceBasedSatelliteInputLog", 200, false, null, 28);
        }

        public final LogBuffer provideVerboseMobileViewLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "VerboseMobileViewLog", 200, false, null, 28);
        }

        public final LogBuffer provideWifiLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "WifiInputLog", 200, false, null, 28);
        }

        public final TableLogBuffer provideWifiTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("WifiTableLog", 100);
        }

        public final StackedMobileIconViewModel.Factory stackedMobileIconViewModelFactory(StackedMobileIconViewModelKairos.Factory factory, StackedMobileIconViewModelImpl.Factory factory2) {
            return factory2;
        }
    }
}
