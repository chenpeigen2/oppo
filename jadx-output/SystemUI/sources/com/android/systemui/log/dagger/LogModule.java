package com.android.systemui.log.dagger;

import android.os.Build;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.echo.LogcatEchoTrackerDebug;
import com.android.systemui.log.echo.LogcatEchoTrackerProd;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockMessageBuffers;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import dagger.Lazy;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LogModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LogBuffer provideBiometricLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BiometricLog", 200, false, null, 28);
        }

        public final LogBuffer provideBouncerLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BouncerLog", 100, false, null, 28);
        }

        public final TableLogBuffer provideBouncerLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("BouncerTableLog", 250);
        }

        public final LogBuffer provideBroadcastDispatcherLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BroadcastDispatcherLog", 500, false, null, 24);
        }

        public final LogBuffer provideCarrierTextManagerLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CarrierTextManagerLog", 400, false, null, 28);
        }

        public final LogBuffer provideCollapsedSbFragmentLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CollapsedSbFragmentLog", 100, false, null, 28);
        }

        public final LogBuffer provideCommunalLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CommunalLog", 250, false, null, 28);
        }

        public final TableLogBuffer provideCommunalTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("CommunalTableLog", 250);
        }

        public final LogBuffer provideCommunalTouchLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CommunalTouchLog", 250, false, null, 28);
        }

        public final LogBuffer provideDeviceEntryBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DeviceEntryLog", 30, false, null, 28);
        }

        public final LogBuffer provideDeviceEntryIconLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DeviceEntryIconLog", 100, false, null, 28);
        }

        public final LogBuffer provideDeviceStateAutoRotationLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DeviceStateAutoRotationLog", 100, false, null, 28);
        }

        public final LogBuffer provideDisableFlagsRepositoryLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DisableFlagsRepository", 40, false, null, 24);
        }

        public final LogBuffer provideDisplayMetricsRepoLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DisplayMetricsRepo", 50, false, null, 28);
        }

        public final LogBuffer provideDozeLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DozeLog", 150, false, null, 28);
        }

        public final LogBuffer provideDreamLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DreamLog", 250, false, null, 28);
        }

        public final LogBuffer provideFaceAuthLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "DeviceEntryFaceAuthRepositoryLog", 300, false, null, 28);
        }

        public final LogBuffer provideFocusedDisplayRepoLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "FocusedDisplayRepo", 50, false, null, 28);
        }

        public final LogBuffer provideInputDeviceTutorialLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "InputDeviceTutorialLog", 50, false, null, 28);
        }

        public final LogBuffer provideKeyboardLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyboardLog", 50, false, null, 28);
        }

        public final LogBuffer provideKeyguardBlueprintLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardBlueprintLog", 100, false, null, 28);
        }

        public final LogBuffer provideKeyguardClockLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardClockLog", 100, false, null, 28);
        }

        public final ClockMessageBuffers provideKeyguardClockMessageBuffers(LogBuffer logBuffer, LogBuffer logBuffer2, LogBuffer logBuffer3) {
            return new ClockMessageBuffers(logBuffer, logBuffer2, logBuffer3);
        }

        public final LogBuffer provideKeyguardLargeClockLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardLargeClockLog", 100, false, null, 28);
        }

        public final LogBuffer provideKeyguardLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardLog", 500, false, null, 28);
        }

        public final LogBuffer provideKeyguardMediaControllerLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardMediaControllerLog", 50, false, null, 24);
        }

        public final LogBuffer provideKeyguardQuickAffordancesLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardQuickAffordancesLog", 100, false, null, 28);
        }

        public final LogBuffer provideKeyguardSmallClockLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardSmallClockLog", 100, false, null, 28);
        }

        public final LogBuffer provideKeyguardTransitionAnimationLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardTransitionAnimationLog", 250, false, null, 28);
        }

        public final LogBuffer provideKeyguardUpdateMonitorLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "KeyguardUpdateMonitorLog", 400, false, null, 28);
        }

        public final LogBuffer provideLSShadeTransitionControllerBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "LSShadeTransitionLog", 50, false, null, 28);
        }

        public final LogcatEchoTracker provideLogcatEchoTracker(Lazy lazy) {
            if (!Build.isDebuggable()) {
                return new LogcatEchoTrackerProd();
            }
            LogcatEchoTrackerDebug logcatEchoTrackerDebug = (LogcatEchoTrackerDebug) lazy.get();
            logcatEchoTrackerDebug.start();
            return logcatEchoTrackerDebug;
        }

        public final LogBuffer provideMediaBrowserBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaBrowser", 100, false, null, 28);
        }

        public final LogBuffer provideMediaCarouselControllerBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaCarouselCtlrLog", 150, false, null, 28);
        }

        public final LogBuffer provideMediaMuteAwaitLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaMuteAwaitLog", 20, false, null, 28);
        }

        public final LogBuffer provideMediaViewLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaView", 100, false, null, 28);
        }

        public final TableLogBuffer provideMonitorTableLogBuffer(TableLogBufferFactory tableLogBufferFactory) {
            return tableLogBufferFactory.create("MonitorLog", 250);
        }

        public final LogBuffer provideNavBarButtonClickLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "NavBarButtonClick", 50, false, null, 28);
        }

        public final LogBuffer provideNavbarOrientationTrackingLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "NavbarOrientationTrackingLog", 50, false, null, 28);
        }

        public final LogBuffer provideNearbyMediaDevicesLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "NearbyMediaDevicesLog", 20, false, null, 28);
        }

        public final LogBuffer providePackageChangeRepoLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "PackageChangeRepo", 50, false, null, 28);
        }

        public final LogBuffer providePostureDetectionLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "PostureDetectionLog", 500, false, null, 28);
        }

        public final LogBuffer providePowerMenuLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "PowerMenuLog", 100, false, null, 28);
        }

        public final LogBuffer providePrivacyLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "PrivacyLog", 100, false, null, 28);
        }

        public final LogBuffer provideQBluetoothTileDialogLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BluetoothTileDialogLog", 50, false, null, 28);
        }

        public final LogBuffer provideQSConfigLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "QSConfigLog", 100, true, null, 24);
        }

        public final LogBuffer provideQSFragmentDisableLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "QSFragmentDisableFlagsLog", 10, false, null, 24);
        }

        public final LogBuffer provideQuickSettingsLogBuffer(LogBufferFactory logBufferFactory, QSPipelineFlagsRepository qSPipelineFlagsRepository) {
            return qSPipelineFlagsRepository.getTilesEnabled() ? LogBufferFactory.create$default(logBufferFactory, "QSLog", 450, false, null, 24) : LogBufferFactory.create$default(logBufferFactory, "QSLog", 700, false, null, 24);
        }

        public final Map<TileSpec, LogBuffer> provideQuickSettingsTilesLogBufferCache() {
            return new HashMap();
        }

        public final LogBuffer provideSceneFrameworkLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SceneFramework", 100, true, null, 16);
        }

        public final LogBuffer provideScreenDecorationsLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ScreenDecorationsLog", 200, false, null, 28);
        }

        public final LogBuffer provideScrimLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ScrimLog", 100, false, null, 28);
        }

        public final LogBuffer provideShadeLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ShadeLog", 500, false, null, 24);
        }

        public final LogBuffer provideShadeTouchLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ShadeTouchLog", 500, false, null, 24);
        }

        public final LogBuffer provideShadeWindowLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ShadeWindowLog", 600, false, null, 24);
        }

        public final LogBuffer provideSimLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SimLog", 500, false, null, 28);
        }

        public final LogBuffer provideStatusBarNetworkControllerBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "StatusBarNetworkControllerLog", 20, false, null, 28);
        }

        public final LogBuffer provideSwipeUpLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SwipeUpLog", 30, false, null, 28);
        }

        public final LogBuffer provideToastLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ToastLog", 50, false, null, 28);
        }

        public final LogBuffer provideUdfpsLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "UdfpsLog", 1000, false, null, 28);
        }

        public final LogBuffer provideVolumeLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "VolumeLog", 200, false, null, 28);
        }

        public final LogBuffer provideWakeLockLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "WakeLockLog", 500, false, null, 24);
        }

        public final LogBuffer provideWindowBackgroundBlurLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "WindowBackgroundBlur", 250, false, null, 28);
        }

        public final LogBuffer providerBluetoothLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "BluetoothLog", 50, false, null, 28);
        }

        public final LogBuffer providesCameraLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "CameraLog", 50, false, null, 28);
        }

        public final LogBuffer providesLongPressTouchLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "LongPressViewLog", 200, false, null, 28);
        }

        public final LogBuffer providesMediaDeviceLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaDeviceLog", 50, false, null, 28);
        }

        public final LogBuffer providesMediaLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaLog", 100, false, null, 28);
        }

        public final LogBuffer providesMediaTimeoutListenerLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MediaTimeout", 100, false, null, 28);
        }

        public final LogBuffer providesMultiDisplayStatusBarLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "MultiDisplayStatusBarLog", 50, false, null, 28);
        }

        public final LogBuffer providesRearDisplayLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "RearDisplayLog", 50, false, null, 28);
        }

        public final LogBuffer providesScreenRecordingLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ScreenRecordingLog", 100, false, null, 28);
        }

        public final LogBuffer providesWiredAudioDeviceRepositoryLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "WiredAudioDeviceRepositoryLog", 50, false, null, 28);
        }
    }
}
