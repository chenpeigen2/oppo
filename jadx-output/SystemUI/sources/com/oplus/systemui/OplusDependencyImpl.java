package com.oplus.systemui;

import android.content.Context;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.Log;
import com.android.internal.util.Preconditions;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.LauncherNotifyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.SecondaryHomeServiceEx;
import com.android.systemui.accessibility.AccessibilityDependencyEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clipboardoverlay.ClipboardOverlayControllerEx;
import com.android.systemui.common.clock.OplusClockEx;
import com.android.systemui.common.dialog.OplusDialogControllerEx;
import com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.inputmethod.ImeSwitcherMenuUiExt;
import com.android.systemui.keyboardshortcuts.OplusKeyboardShortcutsDependencyEx;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.media.MediaCarouselControllerEx;
import com.android.systemui.media.MediaSwitchingDialogEx;
import com.android.systemui.media.OplusMediaDeviceManagerEx;
import com.android.systemui.media.OplusMediaProjectionEx;
import com.android.systemui.media.controls.models.OplusMediaDataModel;
import com.android.systemui.media.controls.pipeline.OplusMediaDataFilterEx;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.people.widget.OplusPeopleSpaceWidgetManagerEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.ISysUiCustom;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.shade.OplusNotificationShadeWindowViewEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shutdown.ShutDownDependencyEx;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.OplusStatusBarDependencyEx;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.stack.OplusNotificationSectionsManagerEx;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.OplusCentralSurfacesEx;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarterEx;
import com.android.systemui.statusbar.phone.worklife.OPWLBHelper;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.seedling.ReceiveLauncherNotifyEx;
import com.android.systemui.usb.OplusUsbEx;
import com.android.systemui.util.MessageQueueDumpUtilEx;
import com.android.systemui.volume.OplusVolumeUIEx;
import com.oplus.systemui.common.OplusAppSwitchDispatcher;
import com.oplus.systemui.common.OplusSwitchCameraPreviewStartable;
import com.oplus.systemui.common.clock.OplusClockExImpl;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.lifecycle.OplusRepeatWhenAttachedUnlockExImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.OneShotMaskCoordinator;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.media.OplusMediaDeviceManagerExImpl;
import com.oplus.systemui.media.OplusMediaProjectionExImpl;
import com.oplus.systemui.media.model.OplusMediaDataModelImpl;
import com.oplus.systemui.navigationbar.appsettings.OplusDisableGesturesAppSettingsHandler;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.sensor.OplusCommonSensorExImpl;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.separate.OplusSeparateQSManager;
import com.oplus.systemui.separate.OplusSimpleQSFakeController;
import com.oplus.systemui.shade.OplusNotificationShadeWindowViewExImpl;
import com.oplus.systemui.statusbar.OplusNotificationDependencyEx;
import com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder;
import com.oplus.systemui.statusbar.phone.StatusBarNotificationActivityStarterExImpl;
import com.oplus.systemui.statusbar.phone.workfile.OPWLBHelperImpl;
import com.oplus.systemui.statusbar.seeding.SeedingSecureInitByWizardExImpl;
import com.oplus.systemui.usb.OplusUsbExImpl;
import com.oplus.systemui.utils.OplusUtilsExImpl;
import com.oplus.systemui.volume.eximpl.OplusVolumeUIExImpl;
import com.oplus.systemui.wallpaperblur.WallpaperBlurManager;
import com.oplusos.systemui.qs.base.BaseBinderCacheManager;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusDependencyImpl extends DependencyEx {
    Lazy OplusKeyboardShortcutsEx;
    Lazy mAccessibilityDependencyExImpl;
    Lazy mActivityStarter;
    Lazy mBackgroundDispatcher;
    Lazy mBatteryController;
    Lazy mBinderCacheManger;
    Lazy mBlurUtils;
    Lazy mBroadcastDispatcher;
    Lazy mCentralSurfacesImpl;
    Lazy mClipboardOverlayControllerEx;
    Lazy mClockSecondsViewBinder;
    Lazy mConfigurationController;
    public final ConcurrentHashMap mDependencies;
    Lazy mDisplayMetrics;
    Lazy mImeSwitcherMenuUiExtImpl;
    Lazy mLauncherNotifyEx;
    Lazy mMainDispatcher;
    Lazy mMediaCarouselControllerExImp;
    Lazy mMediaOutputDialogFactory;
    Lazy mMessageQueueDumpUtilExLazy;
    Lazy mNavBarBarDependencyExImpl;
    Lazy mNotificationClickNotifier;
    Lazy mNotificationRemoteInputManager;
    Lazy mNotificationSectionsManagerExLazy;
    Lazy mNotificationVisibilityProviderImp;
    Lazy mOneShotAnimState;
    Lazy mOneShotMaskCoordinator;
    Lazy mOplusAppSwitchDispatcher;
    Lazy mOplusCentralSurfacesEx;
    Lazy mOplusDialogControllerExImpl;
    Lazy mOplusDisableGesturesQuery;
    Lazy mOplusFamilyModeHelper;
    Lazy mOplusFlavorManager;
    Lazy mOplusKeyguardDependencyEx;
    Lazy mOplusKeyguardOrientationManager;
    Lazy mOplusMediaDataFilterEx;
    Lazy mOplusMediaDataManagerEx;
    Provider mOplusMediaSwitchingDialog;
    Lazy mOplusNotificationDependencyEx;
    Lazy mOplusPeopleSpaceWidgetManagerExLazy;
    Lazy mOplusQSActivityStarter;
    Lazy mOplusQSCarrierTextController;
    Lazy mOplusQsDialogBlurBackgroundExImp;
    Lazy mOplusQuickSettingExImpl;
    Lazy mOplusSeparateNotificationAndQSEx;
    Lazy mOplusSeparateNotificationAndQSState;
    Lazy mOplusSeparateQSManager;
    Lazy mOplusSimpleQSFakeController;
    Lazy mOplusStatusBarDependencyEx;
    Lazy mOplusSystemUiCrashAvoidDependencyExImpl;
    Lazy mOplusSystemUiManagerExImpl;
    Lazy mPanelAnimationEx;
    Lazy mPictorialMediator;
    Lazy mPlatformBlurManager;
    public final ArrayMap mProviders;
    Lazy mReceiveLauncherNotifyEx;
    Lazy mScreenLifecycle;
    Lazy mScrimControllerEx;
    Lazy mSecondaryHomeService;
    Lazy mSecurityController;
    Lazy mSeedingSecureInitByWizardEx;
    Lazy mShutDownDependencyEx;
    Lazy mStackedNotificationEx;
    Lazy mSwitchCameraPreviewStartable;
    Lazy mSysUiCustom;
    Lazy mUnderageModeHelper;
    Lazy mUserInfoController;
    Lazy mWallpaperBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface LazyDependencyCreator {
        Object createDependency(Context context);
    }

    public OplusDependencyImpl(Context context) {
        super(context);
        this.mDependencies = new ConcurrentHashMap();
        this.mProviders = new ArrayMap();
        new ReentrantReadWriteLock();
    }

    public final Object createDependency(Object obj) {
        Preconditions.checkArgument((obj instanceof DependencyEx.DependencyKey) || (obj instanceof Class));
        LazyDependencyCreator lazyDependencyCreator = (LazyDependencyCreator) this.mProviders.get(obj);
        if (lazyDependencyCreator != null) {
            return lazyDependencyCreator.createDependency(this.mContext);
        }
        StringBuilder sb = new StringBuilder("Unsupported dependency ");
        sb.append(obj);
        int size = this.mProviders.size();
        sb.append(". ");
        sb.append(size);
        sb.append(" providers known.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.android.systemui.DependencyEx
    public final Object createNewInstance(Class cls) {
        return createDependency(cls);
    }

    @Override // com.android.systemui.DependencyEx
    public final Object getDependency() {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.mDependencies;
        DependencyEx.DependencyKey dependencyKey = DependencyEx.BACKGROUND_DISPATCHER;
        Object objCreateDependency = concurrentHashMap.get(dependencyKey);
        return (objCreateDependency != null || (objPutIfAbsent = this.mDependencies.putIfAbsent(dependencyKey, (objCreateDependency = createDependency(dependencyKey)))) == null) ? objCreateDependency : objPutIfAbsent;
    }

    @Override // com.android.systemui.DependencyEx
    public final void start() {
        Log.i("OplusDependencyImpl", "start: ");
        ArrayMap arrayMap = this.mProviders;
        final int i = 0;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda0 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i);
        oplusDependencyImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap.put(OplusKeyguardDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda0);
        ArrayMap arrayMap2 = this.mProviders;
        final int i2 = 2;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda02 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i2);
        oplusDependencyImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap2.put(OplusSystemUiCrashAvoidDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda02);
        final int i3 = 1;
        this.mProviders.put(OplusNotificationShadeWindowViewEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i3) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap3 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda03 = new OplusDependencyImpl$$ExternalSyntheticLambda0(23);
        oplusDependencyImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap3.put(PictorialMediator.class, oplusDependencyImpl$$ExternalSyntheticLambda03);
        ArrayMap arrayMap4 = this.mProviders;
        final int i4 = 3;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda4 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i4);
        oplusDependencyImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap4.put(ScreenLifecycle.class, oplusDependencyImpl$$ExternalSyntheticLambda4);
        final int i5 = 10;
        this.mProviders.put(OplusRepeatWhenAttachedUnlockEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i5) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap5 = this.mProviders;
        int i6 = 20;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda42 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i6);
        oplusDependencyImpl$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap5.put(AccessibilityDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda42);
        ArrayMap arrayMap6 = this.mProviders;
        int i7 = 29;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda43 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i7);
        oplusDependencyImpl$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap6.put(NavigationBarDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda43);
        ArrayMap arrayMap7 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda7 oplusDependencyImpl$$ExternalSyntheticLambda7 = new OplusDependencyImpl$$ExternalSyntheticLambda7(i3);
        oplusDependencyImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap7.put(OplusDisableGesturesAppSettingsHandler.class, oplusDependencyImpl$$ExternalSyntheticLambda7);
        ArrayMap arrayMap8 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda7 oplusDependencyImpl$$ExternalSyntheticLambda72 = new OplusDependencyImpl$$ExternalSyntheticLambda7(i2);
        oplusDependencyImpl$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap8.put(OplusAppSwitchDispatcher.class, oplusDependencyImpl$$ExternalSyntheticLambda72);
        ArrayMap arrayMap9 = this.mProviders;
        final int i8 = 11;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda04 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i8);
        oplusDependencyImpl$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap9.put(ClipboardOverlayControllerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda04);
        this.mProviders.put(OplusClockEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap10 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda05 = new OplusDependencyImpl$$ExternalSyntheticLambda0(28);
        oplusDependencyImpl$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap10.put(OplusSystemUiManagerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda05);
        ArrayMap arrayMap11 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda44 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i);
        oplusDependencyImpl$$ExternalSyntheticLambda44.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap11.put(BatteryController.class, oplusDependencyImpl$$ExternalSyntheticLambda44);
        this.mProviders.put(OPWLBHelper.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i8) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap12 = this.mProviders;
        int i9 = 24;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda45 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i9);
        oplusDependencyImpl$$ExternalSyntheticLambda45.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap12.put(CentralSurfacesImpl.class, oplusDependencyImpl$$ExternalSyntheticLambda45);
        ArrayMap arrayMap13 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda7 oplusDependencyImpl$$ExternalSyntheticLambda73 = new OplusDependencyImpl$$ExternalSyntheticLambda7(i);
        oplusDependencyImpl$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap13.put(NotificationRemoteInputManager.class, oplusDependencyImpl$$ExternalSyntheticLambda73);
        ArrayMap arrayMap14 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda7 oplusDependencyImpl$$ExternalSyntheticLambda74 = new OplusDependencyImpl$$ExternalSyntheticLambda7(i4);
        oplusDependencyImpl$$ExternalSyntheticLambda74.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap14.put(OplusDialogControllerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda74);
        ArrayMap arrayMap15 = this.mProviders;
        final int i10 = 4;
        OplusDependencyImpl$$ExternalSyntheticLambda7 oplusDependencyImpl$$ExternalSyntheticLambda75 = new OplusDependencyImpl$$ExternalSyntheticLambda7(i10);
        oplusDependencyImpl$$ExternalSyntheticLambda75.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap15.put(OplusQsDialogBlurBackgroundEx.class, oplusDependencyImpl$$ExternalSyntheticLambda75);
        ArrayMap arrayMap16 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda06 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i3);
        oplusDependencyImpl$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap16.put(ISysUiCustom.class, oplusDependencyImpl$$ExternalSyntheticLambda06);
        ArrayMap arrayMap17 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda07 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i4);
        oplusDependencyImpl$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap17.put(DisplayMetrics.class, oplusDependencyImpl$$ExternalSyntheticLambda07);
        ArrayMap arrayMap18 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda08 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i10);
        oplusDependencyImpl$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap18.put(SecurityController.class, oplusDependencyImpl$$ExternalSyntheticLambda08);
        ArrayMap arrayMap19 = this.mProviders;
        final int i11 = 5;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda09 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i11);
        oplusDependencyImpl$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap19.put(ActivityStarter.class, oplusDependencyImpl$$ExternalSyntheticLambda09);
        ArrayMap arrayMap20 = this.mProviders;
        final int i12 = 6;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda010 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i12);
        oplusDependencyImpl$$ExternalSyntheticLambda010.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap20.put(DependencyEx.MAIN_DISPATCHER, oplusDependencyImpl$$ExternalSyntheticLambda010);
        ArrayMap arrayMap21 = this.mProviders;
        final int i13 = 7;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda011 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i13);
        oplusDependencyImpl$$ExternalSyntheticLambda011.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap21.put(DependencyEx.BACKGROUND_DISPATCHER, oplusDependencyImpl$$ExternalSyntheticLambda011);
        ArrayMap arrayMap22 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda012 = new OplusDependencyImpl$$ExternalSyntheticLambda0(8);
        oplusDependencyImpl$$ExternalSyntheticLambda012.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap22.put(BroadcastDispatcher.class, oplusDependencyImpl$$ExternalSyntheticLambda012);
        ArrayMap arrayMap23 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda013 = new OplusDependencyImpl$$ExternalSyntheticLambda0(9);
        oplusDependencyImpl$$ExternalSyntheticLambda013.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap23.put(OplusStatusBarDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda013);
        ArrayMap arrayMap24 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda014 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i5);
        oplusDependencyImpl$$ExternalSyntheticLambda014.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap24.put(ReceiveLauncherNotifyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda014);
        ArrayMap arrayMap25 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda015 = new OplusDependencyImpl$$ExternalSyntheticLambda0(12);
        oplusDependencyImpl$$ExternalSyntheticLambda015.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap25.put(SeedingSecureInitByWizardExImpl.class, oplusDependencyImpl$$ExternalSyntheticLambda015);
        ArrayMap arrayMap26 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda016 = new OplusDependencyImpl$$ExternalSyntheticLambda0(13);
        oplusDependencyImpl$$ExternalSyntheticLambda016.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap26.put(ShutDownDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda016);
        ArrayMap arrayMap27 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda017 = new OplusDependencyImpl$$ExternalSyntheticLambda0(14);
        oplusDependencyImpl$$ExternalSyntheticLambda017.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap27.put(OplusQuickSettingsEx.class, oplusDependencyImpl$$ExternalSyntheticLambda017);
        ArrayMap arrayMap28 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda018 = new OplusDependencyImpl$$ExternalSyntheticLambda0(15);
        oplusDependencyImpl$$ExternalSyntheticLambda018.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap28.put(OplusSeparateNotificationAndQSState.class, oplusDependencyImpl$$ExternalSyntheticLambda018);
        ArrayMap arrayMap29 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda019 = new OplusDependencyImpl$$ExternalSyntheticLambda0(16);
        oplusDependencyImpl$$ExternalSyntheticLambda019.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap29.put(OplusSeparateQSManager.class, oplusDependencyImpl$$ExternalSyntheticLambda019);
        ArrayMap arrayMap30 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda020 = new OplusDependencyImpl$$ExternalSyntheticLambda0(17);
        oplusDependencyImpl$$ExternalSyntheticLambda020.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap30.put(OplusSeparateNotificationAndQSEx.class, oplusDependencyImpl$$ExternalSyntheticLambda020);
        ArrayMap arrayMap31 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda021 = new OplusDependencyImpl$$ExternalSyntheticLambda0(18);
        oplusDependencyImpl$$ExternalSyntheticLambda021.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap31.put(UserInfoController.class, oplusDependencyImpl$$ExternalSyntheticLambda021);
        ArrayMap arrayMap32 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda022 = new OplusDependencyImpl$$ExternalSyntheticLambda0(19);
        oplusDependencyImpl$$ExternalSyntheticLambda022.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap32.put(OplusQSCarrierTextController.class, oplusDependencyImpl$$ExternalSyntheticLambda022);
        ArrayMap arrayMap33 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda023 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i6);
        oplusDependencyImpl$$ExternalSyntheticLambda023.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap33.put(MediaOutputDialogManager.class, oplusDependencyImpl$$ExternalSyntheticLambda023);
        ArrayMap arrayMap34 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda024 = new OplusDependencyImpl$$ExternalSyntheticLambda0(21);
        oplusDependencyImpl$$ExternalSyntheticLambda024.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap34.put(OplusFamilyModeHelper.class, oplusDependencyImpl$$ExternalSyntheticLambda024);
        ArrayMap arrayMap35 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda025 = new OplusDependencyImpl$$ExternalSyntheticLambda0(22);
        oplusDependencyImpl$$ExternalSyntheticLambda025.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap35.put(UnderageModeHelper.class, oplusDependencyImpl$$ExternalSyntheticLambda025);
        this.mProviders.put(OplusMediaProjectionEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i2) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        this.mProviders.put(OplusMediaDeviceManagerEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i4) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        this.mProviders.put(OplusMediaDataModel.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i10) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap36 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda026 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i9);
        oplusDependencyImpl$$ExternalSyntheticLambda026.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap36.put(OplusMediaDataManagerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda026);
        ArrayMap arrayMap37 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda027 = new OplusDependencyImpl$$ExternalSyntheticLambda0(25);
        oplusDependencyImpl$$ExternalSyntheticLambda027.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap37.put(OplusMediaDataFilterEx.class, oplusDependencyImpl$$ExternalSyntheticLambda027);
        ArrayMap arrayMap38 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda028 = new OplusDependencyImpl$$ExternalSyntheticLambda0(26);
        oplusDependencyImpl$$ExternalSyntheticLambda028.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap38.put(MediaSwitchingDialogEx.class, oplusDependencyImpl$$ExternalSyntheticLambda028);
        ((OplusNotificationDependencyEx) this.mOplusNotificationDependencyEx.get()).startOplus(this.mProviders);
        ArrayMap arrayMap39 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda029 = new OplusDependencyImpl$$ExternalSyntheticLambda0(27);
        oplusDependencyImpl$$ExternalSyntheticLambda029.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap39.put(OplusCentralSurfacesEx.class, oplusDependencyImpl$$ExternalSyntheticLambda029);
        ArrayMap arrayMap40 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda0 oplusDependencyImpl$$ExternalSyntheticLambda030 = new OplusDependencyImpl$$ExternalSyntheticLambda0(i7);
        oplusDependencyImpl$$ExternalSyntheticLambda030.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap40.put(OplusNotificationSectionsManagerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda030);
        ArrayMap arrayMap41 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda46 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i3);
        oplusDependencyImpl$$ExternalSyntheticLambda46.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap41.put(OplusFlavorManager.class, oplusDependencyImpl$$ExternalSyntheticLambda46);
        this.mProviders.put(OplusVolumeUIEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i11) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap42 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda47 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i2);
        oplusDependencyImpl$$ExternalSyntheticLambda47.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap42.put(SecondaryHomeServiceEx.class, oplusDependencyImpl$$ExternalSyntheticLambda47);
        ArrayMap arrayMap43 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda48 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i10);
        oplusDependencyImpl$$ExternalSyntheticLambda48.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap43.put(OplusKeyboardShortcutsDependencyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda48);
        this.mProviders.put(OplusUsbEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i12) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        this.mProviders.put(OplusCommonSensorEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i13) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        final int i14 = 8;
        this.mProviders.put(OplusUtilsEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i14) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        final int i15 = 9;
        this.mProviders.put(StatusBarNotificationActivityStarterEx.class, new LazyDependencyCreator() { // from class: com.oplus.systemui.OplusDependencyImpl$$ExternalSyntheticLambda2
            @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
            public final Object createDependency(Context context) {
                switch (i15) {
                    case 0:
                        return new OplusClockExImpl(context);
                    case 1:
                        return new OplusNotificationShadeWindowViewExImpl(context);
                    case 2:
                        return new OplusMediaProjectionExImpl();
                    case 3:
                        return new OplusMediaDeviceManagerExImpl(context);
                    case 4:
                        return new OplusMediaDataModelImpl(context);
                    case 5:
                        return new OplusVolumeUIExImpl(context);
                    case 6:
                        return new OplusUsbExImpl(context);
                    case 7:
                        return new OplusCommonSensorExImpl(context);
                    case 8:
                        return new OplusUtilsExImpl(context);
                    case 9:
                        return new StatusBarNotificationActivityStarterExImpl(context);
                    case 10:
                        return new OplusRepeatWhenAttachedUnlockExImpl(context);
                    default:
                        return new OPWLBHelperImpl(context);
                }
            }
        });
        ArrayMap arrayMap44 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda49 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i11);
        oplusDependencyImpl$$ExternalSyntheticLambda49.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap44.put(LauncherNotifyEx.class, oplusDependencyImpl$$ExternalSyntheticLambda49);
        ArrayMap arrayMap45 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda410 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i12);
        oplusDependencyImpl$$ExternalSyntheticLambda410.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap45.put(MessageQueueDumpUtilEx.class, oplusDependencyImpl$$ExternalSyntheticLambda410);
        ArrayMap arrayMap46 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda411 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i13);
        oplusDependencyImpl$$ExternalSyntheticLambda411.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap46.put(PanelAnimationEx.class, oplusDependencyImpl$$ExternalSyntheticLambda411);
        ArrayMap arrayMap47 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda412 = new OplusDependencyImpl$$ExternalSyntheticLambda4(8);
        oplusDependencyImpl$$ExternalSyntheticLambda412.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap47.put(ScrimControllerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda412);
        ArrayMap arrayMap48 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda413 = new OplusDependencyImpl$$ExternalSyntheticLambda4(9);
        oplusDependencyImpl$$ExternalSyntheticLambda413.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap48.put(BlurUtils.class, oplusDependencyImpl$$ExternalSyntheticLambda413);
        ArrayMap arrayMap49 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda414 = new OplusDependencyImpl$$ExternalSyntheticLambda4(i5);
        oplusDependencyImpl$$ExternalSyntheticLambda414.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap49.put(PlatformBlurManager.class, oplusDependencyImpl$$ExternalSyntheticLambda414);
        ArrayMap arrayMap50 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda415 = new OplusDependencyImpl$$ExternalSyntheticLambda4(11);
        oplusDependencyImpl$$ExternalSyntheticLambda415.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap50.put(OplusPeopleSpaceWidgetManagerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda415);
        ArrayMap arrayMap51 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda416 = new OplusDependencyImpl$$ExternalSyntheticLambda4(12);
        oplusDependencyImpl$$ExternalSyntheticLambda416.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap51.put(StackedNotificationEx.class, oplusDependencyImpl$$ExternalSyntheticLambda416);
        ArrayMap arrayMap52 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda417 = new OplusDependencyImpl$$ExternalSyntheticLambda4(13);
        oplusDependencyImpl$$ExternalSyntheticLambda417.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap52.put(BaseBinderCacheManager.class, oplusDependencyImpl$$ExternalSyntheticLambda417);
        ArrayMap arrayMap53 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda418 = new OplusDependencyImpl$$ExternalSyntheticLambda4(14);
        oplusDependencyImpl$$ExternalSyntheticLambda418.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap53.put(MediaCarouselControllerEx.class, oplusDependencyImpl$$ExternalSyntheticLambda418);
        ArrayMap arrayMap54 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda419 = new OplusDependencyImpl$$ExternalSyntheticLambda4(15);
        oplusDependencyImpl$$ExternalSyntheticLambda419.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap54.put(NotificationClickNotifier.class, oplusDependencyImpl$$ExternalSyntheticLambda419);
        ArrayMap arrayMap55 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda420 = new OplusDependencyImpl$$ExternalSyntheticLambda4(16);
        oplusDependencyImpl$$ExternalSyntheticLambda420.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap55.put(NotificationVisibilityProviderImpl.class, oplusDependencyImpl$$ExternalSyntheticLambda420);
        ArrayMap arrayMap56 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda421 = new OplusDependencyImpl$$ExternalSyntheticLambda4(17);
        oplusDependencyImpl$$ExternalSyntheticLambda421.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap56.put(OplusSimpleQSFakeController.class, oplusDependencyImpl$$ExternalSyntheticLambda421);
        ArrayMap arrayMap57 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda422 = new OplusDependencyImpl$$ExternalSyntheticLambda4(18);
        oplusDependencyImpl$$ExternalSyntheticLambda422.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap57.put(ClockSecondsViewBinder.class, oplusDependencyImpl$$ExternalSyntheticLambda422);
        ArrayMap arrayMap58 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda423 = new OplusDependencyImpl$$ExternalSyntheticLambda4(19);
        oplusDependencyImpl$$ExternalSyntheticLambda423.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap58.put(OplusQSActivityStarter.class, oplusDependencyImpl$$ExternalSyntheticLambda423);
        ArrayMap arrayMap59 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda424 = new OplusDependencyImpl$$ExternalSyntheticLambda4(21);
        oplusDependencyImpl$$ExternalSyntheticLambda424.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap59.put(OplusKeyguardOrientationManager.class, oplusDependencyImpl$$ExternalSyntheticLambda424);
        ArrayMap arrayMap60 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda425 = new OplusDependencyImpl$$ExternalSyntheticLambda4(22);
        oplusDependencyImpl$$ExternalSyntheticLambda425.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap60.put(ConfigurationController.class, oplusDependencyImpl$$ExternalSyntheticLambda425);
        ArrayMap arrayMap61 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda426 = new OplusDependencyImpl$$ExternalSyntheticLambda4(23);
        oplusDependencyImpl$$ExternalSyntheticLambda426.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap61.put(ImeSwitcherMenuUiExt.class, oplusDependencyImpl$$ExternalSyntheticLambda426);
        ArrayMap arrayMap62 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda427 = new OplusDependencyImpl$$ExternalSyntheticLambda4(25);
        oplusDependencyImpl$$ExternalSyntheticLambda427.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap62.put(OneShotAnimState.class, oplusDependencyImpl$$ExternalSyntheticLambda427);
        ArrayMap arrayMap63 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda428 = new OplusDependencyImpl$$ExternalSyntheticLambda4(26);
        oplusDependencyImpl$$ExternalSyntheticLambda428.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap63.put(OneShotMaskCoordinator.class, oplusDependencyImpl$$ExternalSyntheticLambda428);
        ArrayMap arrayMap64 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda429 = new OplusDependencyImpl$$ExternalSyntheticLambda4(27);
        oplusDependencyImpl$$ExternalSyntheticLambda429.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap64.put(WallpaperBlurManager.class, oplusDependencyImpl$$ExternalSyntheticLambda429);
        ArrayMap arrayMap65 = this.mProviders;
        OplusDependencyImpl$$ExternalSyntheticLambda4 oplusDependencyImpl$$ExternalSyntheticLambda430 = new OplusDependencyImpl$$ExternalSyntheticLambda4(28);
        oplusDependencyImpl$$ExternalSyntheticLambda430.f$0 = this;
        VarHandle.storeStoreFence();
        arrayMap65.put(OplusSwitchCameraPreviewStartable.class, oplusDependencyImpl$$ExternalSyntheticLambda430);
        DependencyEx.setInstance(this);
        Log.i("OplusDependencyImpl", "start: end");
    }

    @Override // com.android.systemui.DependencyEx
    public final Object getDependency(Class cls) {
        Object objPutIfAbsent;
        Object objCreateDependency = this.mDependencies.get(cls);
        return (objCreateDependency != null || (objPutIfAbsent = this.mDependencies.putIfAbsent(cls, (objCreateDependency = createDependency(cls)))) == null) ? objCreateDependency : objPutIfAbsent;
    }
}
