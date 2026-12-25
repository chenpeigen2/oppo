package com.android.systemui.dagger;

import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.IActivityManager;
import android.app.IActivityTaskManager;
import android.app.INotificationManager;
import android.app.IUriGrantsManager;
import android.app.IWallpaperManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.StatsManager;
import android.app.StatusBarManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.ambientcontext.AmbientContextManager;
import android.app.job.JobScheduler;
import android.app.people.IPeopleManager;
import android.app.role.RoleManager;
import android.app.smartspace.SmartspaceManager;
import android.app.supervision.SupervisionManager;
import android.app.trust.TrustManager;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.companion.virtual.VirtualDeviceManager;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.om.OverlayManager;
import android.content.pm.IPackageManager;
import android.content.pm.LauncherApps;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricManager;
import android.hardware.camera2.CameraManager;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.AmbientDisplayConfiguration;
import android.hardware.display.ColorDisplayManager;
import android.hardware.display.DisplayManager;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.input.InputManager;
import android.hardware.location.ContextHubManager;
import android.hardware.usb.IUsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.IAudioService;
import android.media.MediaRouter2Manager;
import android.media.projection.IMediaProjectionManager;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.nearby.NearbyManager;
import android.net.ConnectivityManager;
import android.net.NetworkScoreManager;
import android.net.VpnManager;
import android.net.wifi.WifiManager;
import android.os.IDeviceIdleController;
import android.os.PowerExemptionManager;
import android.os.PowerManager;
import android.os.ServiceManager;
import android.os.SystemUpdateManager;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.permission.PermissionManager;
import android.safetycenter.SafetyCenterManager;
import android.security.authenticationpolicy.AuthenticationPolicyManager;
import android.service.dreams.IDreamManager;
import android.service.vr.IVrManager;
import android.telecom.TelecomManager;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import android.uilatencystats.UiLatencyStatsManager;
import android.view.CrossWindowBlurListeners;
import android.view.IWindowManager;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassificationManager;
import android.window.TaskSnapshotManager;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.core.app.NotificationManagerCompat;
import com.android.internal.app.IBatteryStats;
import com.android.internal.appwidget.IAppWidgetService;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.Prefs;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FrameworkServicesModule {
    public static AccessibilityManager provideAccessibilityManager(Context context) {
        return (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
    }

    public static ActivityManager provideActivityManager(Context context) {
        return (ActivityManager) context.getSystemService(ActivityManager.class);
    }

    public static ActivityTaskManager provideActivityTaskManager() {
        return ActivityTaskManager.getInstance();
    }

    public static AlarmManager provideAlarmManager(Context context) {
        return (AlarmManager) context.getSystemService(AlarmManager.class);
    }

    @Nullable
    public static AmbientContextManager provideAmbientContextManager(Context context) {
        return (AmbientContextManager) context.getSystemService(AmbientContextManager.class);
    }

    public static AppOpsManager provideAppOpsManager(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }

    public static Optional<AppWidgetManager> provideAppWidgetManager(Context context) {
        return Optional.ofNullable(AppWidgetManager.getInstance(context));
    }

    public static AssetManager provideAssetManager(Context context) {
        return context.getAssets();
    }

    public static AudioManager provideAudioManager(Context context) {
        return (AudioManager) context.getSystemService(AudioManager.class);
    }

    @Nullable
    public static AuthenticationPolicyManager provideAuthenticationPolicyManager(Context context) {
        return (AuthenticationPolicyManager) context.getSystemService(AuthenticationPolicyManager.class);
    }

    @Nullable
    public static AutofillManager provideAutofillManager(Context context) {
        return (AutofillManager) context.getSystemService(AutofillManager.class);
    }

    @Nullable
    public static BluetoothAdapter provideBluetoothAdapter(BluetoothManager bluetoothManager) {
        return bluetoothManager.getAdapter();
    }

    public static BluetoothManager provideBluetoothManager(Context context) {
        return (BluetoothManager) context.getSystemService(BluetoothManager.class);
    }

    public static CameraManager provideCameraManager(Context context) {
        return (CameraManager) context.getSystemService(CameraManager.class);
    }

    public static CaptioningManager provideCaptioningManager(Context context) {
        return (CaptioningManager) context.getSystemService(CaptioningManager.class);
    }

    @Nullable
    public static CarrierConfigManager provideCarrierConfigManager(Context context) {
        return (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
    }

    public static UserScopedService provideClipboardManager(Context context) {
        return new UserScopedServiceImpl(context, ClipboardManager.class);
    }

    public static ColorDisplayManager provideColorDisplayManager(Context context) {
        return (ColorDisplayManager) context.getSystemService(ColorDisplayManager.class);
    }

    public static ConnectivityManager provideConnectivityManagager(Context context) {
        return (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
    }

    public static ContentResolver provideContentResolver(Context context) {
        return context.getContentResolver();
    }

    @Nullable
    public static ContextHubManager provideContextHubManager(Context context) {
        return (ContextHubManager) context.getSystemService(ContextHubManager.class);
    }

    public static CrossWindowBlurListeners provideCrossWindowBlurListeners() {
        return CrossWindowBlurListeners.getInstance();
    }

    public static IDeviceIdleController provideDeviceIdleController() {
        return IDeviceIdleController.Stub.asInterface(ServiceManager.getService("deviceidle"));
    }

    public static DevicePolicyManager provideDevicePolicyManager(Context context) {
        return (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
    }

    public static DeviceStateManager provideDeviceStateManager(Context context) {
        return (DeviceStateManager) context.getSystemService(DeviceStateManager.class);
    }

    public static int provideDisplayId(Context context) {
        return context.getDisplayId();
    }

    public static DisplayManager provideDisplayManager(Context context) {
        return (DisplayManager) context.getSystemService(DisplayManager.class);
    }

    @Nullable
    public static FaceManager provideFaceManager(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face")) {
            return (FaceManager) context.getSystemService(FaceManager.class);
        }
        return null;
    }

    public static IActivityManager provideIActivityManager() {
        return ActivityManager.getService();
    }

    public static IActivityTaskManager provideIActivityTaskManager() {
        return ActivityTaskManager.getService();
    }

    public static IAppWidgetService provideIAppWidgetService() {
        return IAppWidgetService.Stub.asInterface(ServiceManager.getService("appwidget"));
    }

    public static IAudioService provideIAudioService() {
        return IAudioService.Stub.asInterface(ServiceManager.getService("audio"));
    }

    public static IBatteryStats provideIBatteryStats() {
        return IBatteryStats.Stub.asInterface(ServiceManager.getService("batterystats"));
    }

    public static IDreamManager provideIDreamManager() {
        return IDreamManager.Stub.asInterface(ServiceManager.getService("dreams"));
    }

    public static IMediaProjectionManager provideIMediaProjectionManager() {
        return IMediaProjectionManager.Stub.asInterface(ServiceManager.getService("media_projection"));
    }

    public static IPackageManager provideIPackageManager() {
        return IPackageManager.Stub.asInterface(ServiceManager.getService("package"));
    }

    @Nullable
    public static IPeopleManager provideIPeopleManager() {
        return IPeopleManager.Stub.asInterface(ServiceManager.getService("people"));
    }

    public static IStatusBarService provideIStatusBarService() {
        return IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
    }

    public static IUriGrantsManager provideIUriGrantsManager() {
        return IUriGrantsManager.Stub.asInterface(ServiceManager.getService("uri_grants"));
    }

    @Nullable
    public static IUsbManager provideIUsbManager() {
        return IUsbManager.Stub.asInterface(ServiceManager.getService("usb"));
    }

    @Nullable
    public static IVrManager provideIVrManager() {
        return IVrManager.Stub.asInterface(ServiceManager.getService("vrmanager"));
    }

    @Nullable
    public static IWallpaperManager provideIWallPaperManager() {
        return IWallpaperManager.Stub.asInterface(ServiceManager.getService(LauncherMessenger.KEY_WALLPAPER));
    }

    public static IWindowManager provideIWindowManager() {
        return WindowManagerGlobal.getWindowManagerService();
    }

    public static InputManager provideInputManager(Context context) {
        return (InputManager) context.getSystemService(InputManager.class);
    }

    public static InputMethodManager provideInputMethodManager(Context context) {
        return (InputMethodManager) context.getSystemService(InputMethodManager.class);
    }

    public static InteractionJankMonitor provideInteractionJankMonitor() {
        InteractionJankMonitor interactionJankMonitor = InteractionJankMonitor.getInstance();
        interactionJankMonitor.configDebugOverlay(-256, 0.75d);
        return interactionJankMonitor;
    }

    public static boolean provideIsTestHarness() {
        return ActivityManager.isRunningInUserTestHarness();
    }

    public static JobScheduler provideJobScheduler(Context context) {
        return (JobScheduler) context.getSystemService(JobScheduler.class);
    }

    public static KeyguardManager provideKeyguardManager(Context context) {
        return (KeyguardManager) context.getSystemService(KeyguardManager.class);
    }

    public static UserScopedService provideKeyguardManagerUserScoped(Context context) {
        return new UserScopedServiceImpl(context, KeyguardManager.class);
    }

    public static LatencyTracker provideLatencyTracker(Context context) {
        return LatencyTracker.getInstance(context);
    }

    public static LauncherApps provideLauncherApps(Context context) {
        return (LauncherApps) context.getSystemService(LauncherApps.class);
    }

    public static LocationManager provideLocationManager(Context context) {
        return (LocationManager) context.getSystemService(LocationManager.class);
    }

    public static WindowManager provideMainWindowManager(WindowManager windowManager) {
        return windowManager;
    }

    public static MediaProjectionManager provideMediaProjectionManager(Context context) {
        return (MediaProjectionManager) context.getSystemService(MediaProjectionManager.class);
    }

    public static MediaRouter2Manager provideMediaRouter2Manager(Context context) {
        return MediaRouter2Manager.getInstance(context);
    }

    public static MediaSessionManager provideMediaSessionManager(Context context) {
        return (MediaSessionManager) context.getSystemService(MediaSessionManager.class);
    }

    public static NearbyManager provideNearbyManager(Context context) {
        return (NearbyManager) context.getSystemService(NearbyManager.class);
    }

    public static NetworkScoreManager provideNetworkScoreManager(Context context) {
        return (NetworkScoreManager) context.getSystemService(NetworkScoreManager.class);
    }

    public static NotificationManager provideNotificationManager(Context context) {
        return (NotificationManager) context.getSystemService(NotificationManager.class);
    }

    public static NotificationManagerCompat provideNotificationManagerCompat(Context context) {
        NotificationManagerCompat notificationManagerCompat = new NotificationManagerCompat();
        notificationManagerCompat.mContext = context;
        notificationManagerCompat.mNotificationManager = (NotificationManager) context.getSystemService("notification");
        VarHandle.storeStoreFence();
        return notificationManagerCompat;
    }

    public static Optional<TelecomManager> provideOptionalTelecomManager(Context context) {
        return Optional.ofNullable((TelecomManager) context.getSystemService(TelecomManager.class));
    }

    public static Optional<Vibrator> provideOptionalVibrator(Context context) {
        return Optional.ofNullable((Vibrator) context.getSystemService(Vibrator.class));
    }

    public static OverlayManager provideOverlayManager(Context context) {
        return (OverlayManager) context.getSystemService(OverlayManager.class);
    }

    public static PackageInstaller providePackageInstaller(PackageManager packageManager) {
        return packageManager.getPackageInstaller();
    }

    public static PackageManager providePackageManager(Context context) {
        return context.getPackageManager();
    }

    public static PackageManagerWrapper providePackageManagerWrapper() {
        return PackageManagerWrapper.getInstance();
    }

    public static PermissionManager providePermissionManager(Context context) {
        PermissionManager permissionManager = (PermissionManager) context.getSystemService(PermissionManager.class);
        if (permissionManager != null) {
            permissionManager.initializeUsageHelper();
        }
        return permissionManager;
    }

    public static PowerExemptionManager providePowerExemptionManager(Context context) {
        return (PowerExemptionManager) context.getSystemService(PowerExemptionManager.class);
    }

    public static PowerManager providePowerManager(Context context) {
        return (PowerManager) context.getSystemService(PowerManager.class);
    }

    public static Resources provideResources(Context context) {
        return context.getResources();
    }

    public static RoleManager provideRoleManager(Context context) {
        return (RoleManager) context.getSystemService(RoleManager.class);
    }

    public static SafetyCenterManager provideSafetyCenterManager(Context context) {
        return (SafetyCenterManager) context.getSystemService(SafetyCenterManager.class);
    }

    public static Optional<SatelliteManager> provideSatelliteManager(Context context) {
        return Optional.ofNullable((SatelliteManager) context.getSystemService(SatelliteManager.class));
    }

    public static UserScopedService provideScopedColorDisplayManager(Context context) {
        return new UserScopedServiceImpl(context, ColorDisplayManager.class);
    }

    public static UserScopedService provideScopedUserManager(Context context) {
        return new UserScopedServiceImpl(context, UserManager.class);
    }

    public static SensorPrivacyManager provideSensorPrivacyManager(Context context) {
        return (SensorPrivacyManager) context.getSystemService(SensorPrivacyManager.class);
    }

    public static ShortcutManager provideShortcutManager(Context context) {
        return (ShortcutManager) context.getSystemService(ShortcutManager.class);
    }

    @Nullable
    public static SmartspaceManager provideSmartspaceManager(Context context) {
        return (SmartspaceManager) context.getSystemService(SmartspaceManager.class);
    }

    public static StatsManager provideStatsManager(Context context) {
        return (StatsManager) context.getSystemService(StatsManager.class);
    }

    public static StatusBarManager provideStatusBarManager(Context context) {
        return (StatusBarManager) context.getSystemService(StatusBarManager.class);
    }

    public static StorageManager provideStorageManager(Context context) {
        return (StorageManager) context.getSystemService(StorageManager.class);
    }

    public static SubscriptionManager provideSubscriptionManager(Context context) {
        return ((SubscriptionManager) context.getSystemService(SubscriptionManager.class)).createForAllUserProfiles();
    }

    @Nullable
    public static SupervisionManager provideSupervisionManager(Context context) {
        return (SupervisionManager) context.getSystemService("supervision");
    }

    public static Optional<SystemUpdateManager> provideSystemUpdateManager(Context context) {
        return Optional.ofNullable((SystemUpdateManager) context.getSystemService(SystemUpdateManager.class));
    }

    public static TaskSnapshotManager provideTaskSnapshotManager() {
        return TaskSnapshotManager.getInstance();
    }

    @Nullable
    public static TelecomManager provideTelecomManager(Context context) {
        return (TelecomManager) context.getSystemService(TelecomManager.class);
    }

    public static TelephonyManager provideTelephonyManager(Context context) {
        return (TelephonyManager) context.getSystemService(TelephonyManager.class);
    }

    public static TextClassificationManager provideTextClassificationManager(Context context) {
        return (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
    }

    public static TrustManager provideTrustManager(Context context) {
        return (TrustManager) context.getSystemService(TrustManager.class);
    }

    public static Optional<UiLatencyStatsManager> provideUiLatencyStatsManager(Context context) {
        return Optional.ofNullable((UiLatencyStatsManager) context.getSystemService(UiLatencyStatsManager.class));
    }

    public static UiModeManager provideUiModeManager(Context context) {
        return (UiModeManager) context.getSystemService(UiModeManager.class);
    }

    public static UsageStatsManager provideUsageStatsManager(Context context) {
        return (UsageStatsManager) context.getSystemService(UsageStatsManager.class);
    }

    public static UserManager provideUserManager(Context context) {
        return (UserManager) context.getSystemService(UserManager.class);
    }

    public static UserScopedService provideUserScopedCaptioningManager(Context context) {
        return new UserScopedServiceImpl(context, CaptioningManager.class);
    }

    public static UserScopedService provideUserScopedUiModeManager(Context context) {
        return new UserScopedServiceImpl(context, UiModeManager.class);
    }

    @Nullable
    public static Vibrator provideVibrator(Context context) {
        return (Vibrator) context.getSystemService(Vibrator.class);
    }

    public static ViewConfiguration provideViewConfiguration(Context context) {
        return ViewConfiguration.get(context);
    }

    @Nullable
    public static VirtualDeviceManager provideVirtualDeviceManager(Context context) {
        return (VirtualDeviceManager) context.getSystemService(VirtualDeviceManager.class);
    }

    public static VpnManager provideVpnManager(Context context) {
        return (VpnManager) context.getSystemService(VpnManager.class);
    }

    public static WallpaperManager provideWallpaperManager(Context context) {
        return (WallpaperManager) context.getSystemService(WallpaperManager.class);
    }

    @Nullable
    public static WifiManager provideWifiManager(Context context) {
        return (WifiManager) context.getSystemService(WifiManager.class);
    }

    public static WindowManager provideWindowManager(Context context, WindowManagerProvider windowManagerProvider) {
        return ((WindowManagerProviderImpl) windowManagerProvider).getWindowManager(context);
    }

    public static WindowManagerProvider provideWindowManagerProvider() {
        return new WindowManagerProviderImpl();
    }

    @Nullable
    public static BiometricManager providesBiometricManager(Context context, @Nullable FaceManager faceManager, @Nullable FingerprintManager fingerprintManager) {
        if (faceManager == null && fingerprintManager == null) {
            return null;
        }
        return (BiometricManager) context.getSystemService(BiometricManager.class);
    }

    @Nullable
    public static FingerprintManager providesFingerprintManager(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        return null;
    }

    public static SensorManager providesSensorManager(Context context) {
        return (SensorManager) context.getSystemService(SensorManager.class);
    }

    public AmbientDisplayConfiguration provideAmbientDisplayConfiguration(Context context) {
        return new AmbientDisplayConfiguration(context);
    }

    public AsyncLayoutInflater provideAsyncLayoutInflater(Context context) {
        return new AsyncLayoutInflater(context);
    }

    public INotificationManager provideINotificationManager() {
        return INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
    }

    public SharedPreferences provideSharePreferences(Context context) {
        return Prefs.get(context);
    }

    public LayoutInflater providerLayoutInflater(Context context) {
        return LayoutInflater.from(context);
    }
}
