package com.oplus.systemui.common.manager;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.util.ConcurrentUtils;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.breeno.NotificationBreenoReceiver;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.privacy.PrivacyItemController;
import com.android.systemui.statusbar.notification.helper.StudyCenterHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.LocationController;
import com.oplus.systemui.FoldExpandedRotationLockController;
import com.oplus.systemui.common.OplusSwitchCameraPreviewStartable;
import com.oplus.systemui.common.config.SystemUIProxyConfig;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.common.observer.ICDFSmartConnectionSwitchObserver;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.keyguard.data.personalise.observer.DarkerSingleColorObserver;
import com.oplus.systemui.keyguard.data.quickaffordance.ExportAffordanceRusManager;
import com.oplus.systemui.keyguard.familymode.SystemFamilyModeObserver;
import com.oplus.systemui.keyguard.frontcamera.receiver.FrontCameraAnimReceiver;
import com.oplus.systemui.keyguard.observer.UnderWaterCameraStatusObserver;
import com.oplus.systemui.keyguard.underagemode.UnderageModeObserver;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.NotificationIconBadgePackages;
import com.oplus.systemui.qs.observer.PhoneAntiTheftLocationObserver;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.qs.receiver.TimeReceiver;
import com.oplus.systemui.qs.utils.AppQsTileBlackList;
import com.oplus.systemui.receiver.RomUpdateReceiver;
import com.oplus.systemui.statusbar.notification.power.AutoSaveModeLevelObserver;
import com.oplus.systemui.statusbar.notification.power.AutoSaveModeSwitchObserver;
import com.oplus.systemui.statusbar.notification.power.FluidCloudStateObserver;
import com.oplus.systemui.statusbar.observer.FilterNotificationTrackObserver;
import com.oplus.systemui.statusbar.observer.GlobalBannerSwitchObserver;
import com.oplus.systemui.statusbar.observer.NotificationTrackControllerObserver;
import com.oplus.systemui.statusbar.observer.StatusBarExpandableObserver;
import com.oplus.systemui.statusbar.observer.SuperPowerListSettingsObserver;
import com.oplus.systemui.statusbar.observer.SuperPowerWhiteListObserver;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.securepayment.SecurePaymentRepository;
import com.oplus.systemui.statusbar.phone.policy.OplusPolicyObserver;
import com.oplus.systemui.statusbar.receiver.FixedStatusBarReceiver;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.subdisplay.privacy.OplusSubPrivacyController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.DevelopmentSettingsObserver;
import com.oplusos.systemui.common.observer.HapticSettingObserver;
import com.oplusos.systemui.common.observer.HighTempSafetyObserver;
import com.oplusos.systemui.common.observer.SmartTouchSettingsObserver;
import com.oplusos.systemui.common.observer.TalkbackObserver;
import com.oplusos.systemui.common.observer.WirelessReverseEnabledObserver;
import com.oplusos.systemui.common.receiver.ThemeReceiver;
import com.oplusos.systemui.common.settingsvalue.SettingsValueProxyManager;
import com.oplusos.systemui.common.statistic.DailyStatisticProxyManager;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSystemUiManagerExImpl extends OplusSystemUiManagerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusSystemUiManagerExImpl";
    private final AppOpsController appOpsController;
    private final OplusSwitchCameraPreviewStartable cameraPreviewStartable;
    private final ConfigurationController configurationController;
    private final Context context;
    private final OplusFlavorManager flavorManager;
    private final LocationController locationController;
    private final OplusPolicyObserver oplusPolicyObserver;
    private final PrivacyItemController privacyItemController;
    private final SecurePaymentRepository securePaymentRepository;
    private final Handler serverHandler;
    private final Lazy serverMessenger$delegate;
    private final SystemUIProxyConfig systemUIProxyConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.manager.OplusSystemUiManagerExImpl$initComponentAfterStartingServices$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusSystemUiManagerExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() throws XmlPullParserException, IOException {
            ExportAffordanceRusManager.INSTANCE.update(this.this$0.context);
        }
    }

    /* renamed from: $r8$lambda$GWy3TKkBd-xdq-HM9ACqOoGtlbc, reason: not valid java name */
    public static Messenger m10172$r8$lambda$GWy3TKkBdxdqHM9ACqOoGtlbc(OplusSystemUiManagerExImpl oplusSystemUiManagerExImpl) {
        return new Messenger(oplusSystemUiManagerExImpl.serverHandler);
    }

    public OplusSystemUiManagerExImpl(Context context, SecurePaymentRepository securePaymentRepository, PrivacyItemController privacyItemController, AppOpsController appOpsController, LocationController locationController, ConfigurationController configurationController, OplusPolicyObserver oplusPolicyObserver, OplusFlavorManager oplusFlavorManager, SystemUIProxyConfig systemUIProxyConfig, OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable) {
        this.context = context;
        this.securePaymentRepository = securePaymentRepository;
        this.privacyItemController = privacyItemController;
        this.appOpsController = appOpsController;
        this.locationController = locationController;
        this.configurationController = configurationController;
        this.oplusPolicyObserver = oplusPolicyObserver;
        this.flavorManager = oplusFlavorManager;
        this.systemUIProxyConfig = systemUIProxyConfig;
        this.cameraPreviewStartable = oplusSwitchCameraPreviewStartable;
        OplusSystemUiManagerExImpl$serverHandler$1 oplusSystemUiManagerExImpl$serverHandler$1 = new OplusSystemUiManagerExImpl$serverHandler$1();
        oplusSystemUiManagerExImpl$serverHandler$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.serverHandler = new Handler(oplusSystemUiManagerExImpl$serverHandler$1);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        OplusSystemUiManagerExImpl$$ExternalSyntheticLambda0 oplusSystemUiManagerExImpl$$ExternalSyntheticLambda0 = new OplusSystemUiManagerExImpl$$ExternalSyntheticLambda0();
        oplusSystemUiManagerExImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.serverMessenger$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) oplusSystemUiManagerExImpl$$ExternalSyntheticLambda0);
    }

    private final Messenger getServerMessenger() {
        return (Messenger) this.serverMessenger$delegate.getValue();
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public IBinder getBinder() {
        return getServerMessenger().getBinder();
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public final void initComponentAfterStartingServices() throws Resources.NotFoundException {
        SystemDialogReceiver companion = SystemDialogReceiver.Companion.getInstance();
        Context context = this.context;
        UserHandle userHandle = UserHandle.ALL;
        companion.register(context, userHandle, (Handler) null);
        FrontCameraAnimReceiver frontCameraAnimReceiver = FrontCameraAnimReceiver.getInstance();
        Context context2 = this.context;
        KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
        frontCameraAnimReceiver.register(context2, userHandle, companion2.getWorkHandler());
        ThemeReceiver.Companion.getInstance().register(this.context, userHandle, (Handler) null);
        TimeReceiver.INSTANCE.register(this.context, userHandle, (Handler) null);
        FixedStatusBarReceiver.Companion.getInstance().register(this.context, userHandle, (Handler) null);
        RomUpdateReceiver companion3 = RomUpdateReceiver.Companion.getInstance();
        if (companion3 != null) {
            companion3.register(this.context, userHandle, (Handler) null);
        }
        Context context3 = this.context;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusSystemUiManagerExImpl-->registerBreeno imp");
        }
        NotificationBreenoReceiver companion4 = NotificationBreenoReceiver.Companion.getInstance();
        if (companion4 != null) {
            companion4.register(context3, userHandle);
        }
        Handler workHandler = companion2.getWorkHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass1);
        SettingsValueProxyManager.Companion.getInstance().registerMultiUserListener(this.context);
        MultiUserManager.Companion.getInstance().init(this.context);
        AppQsTileBlackList.init(this.context);
        DailyStatisticProxyManager.Companion.getInstance().registerDailyStatisticListener(this.context);
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public final void initComponentBeforeStartingServices() {
        DeviceStateController deviceStateController = DeviceStateController.getInstance();
        Context context = this.context;
        deviceStateController.getClass();
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            ((DeviceStateManager) context.getSystemService("device_state")).registerCallback(ConcurrentUtils.DIRECT_EXECUTOR, deviceStateController.mDeviceStateCallback);
        } else {
            Log.i("DeviceStateController", "not foldable screen");
        }
        FoldExpandedRotationLockController.Companion.getInstance(this.context);
        SettingsValueProxyManager.Companion.getInstance().checkValidity(this.context);
        SystemFoldModeObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        ChildrenModeObserver.getInstance().registerForUserSwitch(this.context, false);
        DevelopmentSettingsObserver.Companion.getInstance().register(this.context, -1, false);
        SuperPowerSaveSettingsObserver.Companion.getInstance().registerForUserSwitch(this.context, 0, false);
        if (KeyguardFeatureOption.INSTANCE.getSSupportSmartTouch()) {
            SmartTouchSettingsObserver.Companion.getInstance().register(this.context, -1, false);
        }
        HapticSettingObserver.getInstance().registerForUserSwitch(this.context, -1, false);
        AutoSaveModeLevelObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        AutoSaveModeSwitchObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        ICDFSmartConnectionSwitchObserver companion = ICDFSmartConnectionSwitchObserver.Companion.getInstance();
        if (companion != null) {
            companion.registerObserver(this.context);
        }
        HighTempSafetyObserver.getInstance().registerForUserSwitch(this.context, 0, false);
        SuperPowerListSettingsObserver.getInstance().registerForUserSwitch(this.context, false);
        SuperPowerWhiteListObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        StatusBarExpandableObserver.getInstance().registerForUserSwitch(this.context, false);
        SystemFamilyModeObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        UnderageModeObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        UnderWaterCameraStatusObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        FilterNotificationTrackObserver.Companion.getInstance().registerForUserSwitch(this.context, -1, false);
        if (!FeatureOption.isExpRegion()) {
            NotificationIconBadgePackages.Companion.getInstance().registerForUserSwitch(this.context, false);
        }
        NotificationTrackControllerObserver.Companion.getInstance().registerForUserSwitch(this.context, -1, false);
        FluidCloudStateObserver.Companion.getInstance().registerForUserSwitch(this.context, -1, false);
        GlobalBannerSwitchObserver.INSTANCE.registerForUserSwitch(this.context, false);
        StudyCenterHelper.Companion.getInstance().registerObserver(this.context);
        TalkbackObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        WirelessReverseEnabledObserver.Companion.getInstance().register(this.context, false);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isShowPhoneAntiTheftLocation() && OsBinderCacheUtils.getCurrentUserId() == 0) {
            PhoneAntiTheftLocationObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        }
        DarkerSingleColorObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        this.oplusPolicyObserver.init();
        this.configurationController.addCallback(SystemTypefaceHelper.Companion.getInstance(this.context));
        Context context2 = this.context;
        context2.getClass();
        initSubPrivacyListening(context2, this.privacyItemController, this.appOpsController, this.locationController, this.configurationController);
        this.flavorManager.init(this.context);
    }

    public final void initSubPrivacyListening(Context context, PrivacyItemController privacyItemController, AppOpsController appOpsController, LocationController locationController, ConfigurationController configurationController) {
        if (!OplusSubDisplayUtils.Companion.getInstance(context).getSupportSubDisplay()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "OplusSystemUiManagerExImpl-->supportSubDisplay is false no init needed");
                return;
            }
            return;
        }
        OplusSubPrivacyController.Companion companion = OplusSubPrivacyController.Companion;
        companion.getInstance().init(context, privacyItemController, appOpsController, locationController, configurationController);
        OplusSubPrivacyController companion2 = companion.getInstance();
        PrivacyItemController privacyItemController2 = companion2.privacyController;
        if (privacyItemController2 == null) {
            privacyItemController2 = null;
        }
        privacyItemController2.addCallback(companion2);
        ConfigurationController configurationController2 = companion2.configurationController;
        (configurationController2 != null ? configurationController2 : null).addCallback(companion2);
        DeviceStateController.getInstance().addCallback(companion2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "OplusSubPrivacyController-->addCallback");
        }
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public final boolean isCalledPreviewStatusFalse() {
        return this.cameraPreviewStartable.getHasCalledPreviewStatusFalse();
    }

    @Override // com.android.systemui.common.manager.OplusSystemUiManagerEx
    public final void onCommonComponentInit() {
        this.systemUIProxyConfig.initConfig();
    }
}
