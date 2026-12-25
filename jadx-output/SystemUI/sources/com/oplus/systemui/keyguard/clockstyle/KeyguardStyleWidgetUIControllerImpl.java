package com.oplus.systemui.keyguard.clockstyle;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.SysUiCrashHandlerEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleWidgetUIController;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.oplus.flexibleactivity.FlexibleActivityTransitionHandler;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.IOplusStyleWidget;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.plugin.WidgetPlugin;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.avoidcrash.StyleWidgetRemoveCrashAvoid;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.WidgetActivityStarter;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsObserver;
import com.oplus.systemui.keyguard.data.personalise.observer.PersonalityDataSettingsSecondaryDislayObserver;
import com.oplus.systemui.notification.collection.brickmode.BrickModeHelper;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardStyleWidgetUIControllerImpl implements IKeyguardStyleWidgetUIController, IOplusStyleWidget.Callback {
    private static final String ANIMATION_BLUR_SWITCH_KEY = "animationBlurrySwitch";
    public static final Companion Companion = new Companion();
    private static final String LOAD_REASON_FOR_INSTANT_PLATFORM_UPDATE = "instant_platform_update";
    private static final String TAG = "KeyguardStyleWidgetUIControllerImpl";
    private final KeyguardStyleWidgetUIControllerImpl$animationBlurSwitchObserver$1 animationBlurSwitchObserver;
    private final KeyguardStyleWidgetUIControllerImpl$brickModeCallback$1 brickModeCallback;
    private final Context context;
    private final Lazy keyguardDismissUtil;
    private KeyguardStyleClockControllerImpl keyguardStyleClockController;
    private final Lazy keyguardUpdateMonitor;
    private final KeyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    private final Handler mainHandler;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final kotlin.Lazy smoothTransitionCallback$delegate;
    private final UserFileManagerImpl userFileManagerImpl;
    private final Lazy widgetActivityStarter;
    private final WidgetPlugin widgetPlugin;
    public float lastWidgetAlpha = 1.0f;
    public boolean animBlurStatus = isMaterialBlurEnabled$1();
    public boolean nearmeEngineNetworkStatus = true;
    public final float defaultCornerRadius = 13.0f;
    public final float defaultWeight = 0.99f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl$animationBlurSwitchObserver$1] */
    public KeyguardStyleWidgetUIControllerImpl(Context context, final Handler handler, WidgetPlugin widgetPlugin, Lazy lazy, Lazy lazy2, Lazy lazy3, UserFileManagerImpl userFileManagerImpl, Lazy lazy4) {
        this.context = context;
        this.mainHandler = handler;
        this.widgetPlugin = widgetPlugin;
        this.keyguardUpdateMonitor = lazy;
        this.oplusPanelKeyguardAnimControllerImpl = lazy2;
        this.widgetActivityStarter = lazy3;
        this.userFileManagerImpl = userFileManagerImpl;
        this.keyguardDismissUtil = lazy4;
        KeyguardStyleWidgetUIControllerImpl$brickModeCallback$1 keyguardStyleWidgetUIControllerImpl$brickModeCallback$1 = new KeyguardStyleWidgetUIControllerImpl$brickModeCallback$1();
        keyguardStyleWidgetUIControllerImpl$brickModeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.brickModeCallback = keyguardStyleWidgetUIControllerImpl$brickModeCallback$1;
        this.animationBlurSwitchObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl$animationBlurSwitchObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                boolean zIsMaterialBlurEnabled$1 = this.this$0.isMaterialBlurEnabled$1();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("animationBlurSwitchObserver onChange: animBlurStatus=", "KeyguardStyleWidgetUIControllerImpl-->", "SystemUi--Keyguard", zIsMaterialBlurEnabled$1);
                }
                KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = this.this$0;
                if (zIsMaterialBlurEnabled$1 != keyguardStyleWidgetUIControllerImpl.animBlurStatus) {
                    keyguardStyleWidgetUIControllerImpl.animBlurStatus = zIsMaterialBlurEnabled$1;
                }
            }
        };
        KeyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1 keyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1 = new KeyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1();
        keyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = keyguardStyleWidgetUIControllerImpl$keyguardUpdateMonitorCallback$1;
        KeyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0 keyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0 = new KeyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0();
        keyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.smoothTransitionCallback$delegate = LazyKt__LazyJVMKt.lazy(keyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0);
        widgetPlugin.registerCallback(this);
        SmoothTransitionController.Companion.getInstance(context).registerSmoothTransitionCallback(getSmoothTransitionCallback(), false, true);
    }

    private static /* synthetic */ void getDefaultCornerRadius$annotations() {
    }

    private static /* synthetic */ void getDefaultWeight$annotations() {
    }

    private final KeyguardStyleWidgetUIControllerImpl$smoothTransitionCallback$2$1 getSmoothTransitionCallback() {
        return (KeyguardStyleWidgetUIControllerImpl$smoothTransitionCallback$2$1) this.smoothTransitionCallback$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWidgetsVisibility(String str) {
        boolean z = BrickModeHelper.Companion.getInstance().isBrickMode || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).getIsSecureLockDeviceEnabled();
        Bundle bundle = new Bundle();
        bundle.putBoolean(FlexibleActivityTransitionHandler.ACTIVITY_VISIBLE, !z);
        bundle.putString("reason", str);
        this.widgetPlugin.sendCommand("setWidgetsVisibility", bundle);
    }

    public final boolean getNearmeEngineNetworkStatus() {
        return this.nearmeEngineNetworkStatus;
    }

    public final boolean isMaterialBlurEnabled$1() {
        return Settings.System.getIntForUser(this.context.getContentResolver(), ANIMATION_BLUR_SWITCH_KEY, 0, KeyguardUpdateMonitor.getCurrentUser()) == 1;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleWidgetUIController
    public boolean isTouchInAnyWidget(MotionEvent motionEvent) {
        Bundle bundle = new Bundle();
        bundle.putInt("rawX", (int) motionEvent.getRawX());
        bundle.putInt("rawY", (int) motionEvent.getRawY());
        this.widgetPlugin.sendCommand("isTouchInAnyWidget", bundle);
        boolean z = bundle.getBoolean("result", false);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isTouchInAnyWidget: result=", TAG, z);
        return z;
    }

    public final boolean isWidgetPluginLoaded() {
        Bundle bundleSendCommand = this.widgetPlugin.sendCommand("isPluginLoaded", null);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getBoolean("isPluginLoaded");
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.keyguard.IOplusStyleWidget.Callback, com.oplus.keyguard.IOplusStyleBaseCallback
    public Bundle onCall(String str, Bundle bundle) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCall methodName: ", str, "KeyguardStyleWidgetUIControllerImpl-->", "SystemUi--Keyguard");
        }
        switch (str.hashCode()) {
            case -622796300:
                if (str.equals("onWidgetCardClicked")) {
                    Bundle bundle2 = new Bundle();
                    if (bundle != null) {
                        int i = bundle.getInt("clickViewId");
                        Intent intent = (Intent) bundle.getParcelable("clickIntent", Intent.class);
                        float f = bundle.getFloat(SurfaceAnimValueHolder.PROPERTY_CORNER_RADIUS, this.defaultCornerRadius);
                        float f2 = bundle.getFloat("radiusWeight", this.defaultWeight);
                        boolean z = bundle.getBoolean("clickViewUnlockOnly", false);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sb = new StringBuilder("onWidgetCardClicked viewId=");
                            sb.append(i);
                            sb.append(" startIntent=");
                            sb.append(intent);
                            sb.append(" cornerRadius=");
                            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, f, " radiusWeight=", f2, "KeyguardStyleWidgetUIControllerImpl-->"));
                        }
                        View view = this.widgetPlugin.getView(1);
                        View viewFindViewById = view != null ? view.findViewById(i) : null;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "KeyguardStyleWidgetUIControllerImpl-->".concat("onWidgetCardClicked clickView=" + viewFindViewById + " animBlurStatus=" + this.animBlurStatus));
                        }
                        if (viewFindViewById != null) {
                            if (z) {
                                ((KeyguardDismissUtil) this.keyguardDismissUtil.get()).executeWhenUnlocked(KeyguardStyleWidgetUIControllerImpl$onCall$3$3.INSTANCE, false, false);
                            } else {
                                ((WidgetActivityStarter) this.widgetActivityStarter.get()).onWidgetClicked(viewFindViewById, intent, f, f2, this.animBlurStatus, (OplusPanelKeyguardAnimControllerImpl) this.oplusPanelKeyguardAnimControllerImpl.get());
                            }
                        }
                    }
                    break;
                }
                break;
            case 813135217:
                if (str.equals("saveKeyguardStyleSettings")) {
                    if (bundle != null) {
                        String string = bundle.getString("keyguardStyleKey");
                        String string2 = bundle.getString("keyguardStyleValue");
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("saveKeyguardStyleSettings: key=", string, ", value=", string2, "KeyguardStyleWidgetUIControllerImpl-->"));
                        }
                        if (!Intrinsics.areEqual(string, PersonalityDataSettingsObserver.KEYGUARD_STYLE_PERSONALITY_DATA_KEY)) {
                            if (Intrinsics.areEqual(string, PersonalityDataSettingsSecondaryDislayObserver.KEYGUARD_STYLE_PERSONALITY_DATA_SECONDARY_DISPLAY_KEY)) {
                                PersonalityDataSettingsSecondaryDislayObserver.Companion.savePersonalityDataSecondaryDisplay(this.context, string2, this.userFileManagerImpl, null);
                                break;
                            }
                        } else {
                            PersonalityDataSettingsObserver.Companion.savePersonalityData(this.context, string2, this.userFileManagerImpl, null);
                            break;
                        }
                    }
                }
                break;
            case 851097664:
                if (str.equals("onWidgetsPluginReady")) {
                    setKeyguardStyleWidgetAlpha(this.lastWidgetAlpha);
                    break;
                }
                break;
            case 1461900538:
                if (str.equals("queryUserUnlockState")) {
                    boolean zIsUserUnlocked = ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser());
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("queryUserUnlockState ", "KeyguardStyleWidgetUIControllerImpl-->", "SystemUi--Keyguard", zIsUserUnlocked);
                    }
                    sendUserUnlockState(zIsUserUnlocked);
                    break;
                }
                break;
            case 1693038965:
                if (str.equals("notifyNearMeEngineNetWorkStatus")) {
                    if (bundle != null) {
                        boolean z2 = bundle.getBoolean("nearMeEngineNetWorkAvailable");
                        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("notifyNearMeEngineNetWorkStatus isNetWorkAvailable = ", TAG, z2);
                        if (z2 != this.nearmeEngineNetworkStatus) {
                            this.nearmeEngineNetworkStatus = z2;
                            break;
                        }
                    }
                }
                break;
        }
        return null;
    }

    public final void onInit(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        this.keyguardStyleClockController = keyguardStyleClockControllerImpl;
        if (StyleWidgetRemoveCrashAvoid.Companion.isStyleWidgetDisable(this.context)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleWidgetUIControllerImpl-->widget is disable, register InstantEnginePackageReplaceReceiver");
            }
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            this.context.registerReceiver(new KeyguardStyleWidgetUIControllerImpl$registerInstantEnginePackageReplaceReceiver$2(this), intentFilter, 4);
        }
    }

    public final void onKeyguardStyleClockAttached() {
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.keyguardUpdateMonitorCallback);
        BrickModeHelper.Companion.getInstance().addCallback(this.brickModeCallback);
        setWidgetsVisibility("init");
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor(ANIMATION_BLUR_SWITCH_KEY), this.animationBlurSwitchObserver);
    }

    public final void onKeyguardStyleClockDetached() {
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).removeCallback(this.keyguardUpdateMonitorCallback);
        BrickModeHelper.Companion.getInstance().removeCallback(this.brickModeCallback);
        ObserverDispatcher.getInstance().unregisterObserver(this.animationBlurSwitchObserver);
    }

    public final void onKeyguardStylePluginLoaded() {
        WidgetPlugin widgetPlugin = this.widgetPlugin;
        Bundle bundle = new Bundle();
        bundle.putInt("wallpaperId", this.context.getApplicationContext().hashCode());
        widgetPlugin.sendCommand("setWallpaperId", bundle);
        SysUiCrashHandlerEx sysUiCrashHandler = ((OplusSystemUiCrashAvoidDependencyEx) DependencyEx.sDependency.getDependency(OplusSystemUiCrashAvoidDependencyEx.class)).getSysUiCrashHandler();
        WidgetPlugin widgetPlugin2 = this.widgetPlugin;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("resetDefaultEnv", sysUiCrashHandler.getMResetFlag());
        widgetPlugin2.sendCommand("resetInstantEngineFlag", bundle2);
        if (sysUiCrashHandler.getMResetFlag()) {
            sysUiCrashHandler.setMResetFlag(false);
        }
    }

    public final void sendUserUnlockState(boolean z) {
        WidgetPlugin widgetPlugin = this.widgetPlugin;
        Bundle bundle = new Bundle();
        bundle.putBoolean("userUnlocked", z);
        widgetPlugin.sendCommand("sendUserUnlockState", bundle);
    }

    public final void setKeyguardStyleWidgetAlpha(float f) {
        this.lastWidgetAlpha = f;
        View view = this.widgetPlugin.getView(1);
        if (!Intrinsics.areEqual(f, view != null ? Float.valueOf(view.getAlpha()) : null) && ((f == 0.0f || f == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard"))) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("setKeyguardStyleWidgetAlpha alpha:", f, "KeyguardStyleWidgetUIControllerImpl-->", "SystemUi--Keyguard");
        }
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void uploadWidgetInfo(int i) {
        this.widgetPlugin.sendCommand("uploadWidgetInfo", CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "currentTheme"));
    }
}
