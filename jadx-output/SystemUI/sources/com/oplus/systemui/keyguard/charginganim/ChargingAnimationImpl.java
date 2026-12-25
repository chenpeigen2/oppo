package com.oplus.systemui.keyguard.charginganim;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.OplusActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.SurfaceControlViewHost;
import android.view.WindowManagerGlobal;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.android.systemui.common.charge.OplusBatteryStatus;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.preventmode.IOplusPreventModeCallback;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coe.syseffect.COESysEffect;
import com.oplus.charge.util.ChargeLogUtil;
import com.oplus.charge.util.ChargeUtil;
import com.oplus.charge.viewmodel.IChargeAnimStateChangedListener;
import com.oplus.charge.viewmodel.OplusChargeAnimController;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.keyguard.ChargeUtils;
import com.oplus.systemui.keyguard.tips.LockIconTipsController;
import com.oplus.systemui.keyguard.tips.LockIconTipsController$chargeTipCallback$1;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.AppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChargingAnimationImpl implements IOplusPreventModeCallback, OplusBatteryController.IBatteryStateChanged, DeviceStateController.StateChangedListener, IChargeAnimStateChangedListener {
    public static ChargingAnimationImpl sInstance;
    public final Handler mBgHandler;
    public final ArrayList mCallbacks;
    public int mChargeProtectionStatus;
    public Configuration mConfiguration;
    public final AnonymousClass7 mConfigurationListener;
    public final Context mContext;
    public Context mDensityContext;
    public final COESysEffect mEeffectView;
    public final AnonymousClass4 mHandler;
    public final boolean mHasInit;
    public boolean mIsHomeCardVisible;
    public boolean mIsOpen;
    public boolean mIsScreenOn;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public String mLastTipKey;
    public final ChargingAnimationImpl$$ExternalSyntheticLambda1 mLauncherExitObserver;
    public int mLevel;
    public final AnonymousClass5 mNightChargingProtectionObserver;
    public final OplusChargeAnimController mOplusChargeAnimController;
    public boolean mPendingShowAnim;
    public boolean mPendingShowTips;
    public final AnonymousClass5 mRegularChargeProtectionObserver;
    public final AnonymousClass5 mSettingsObserver;
    public int mSmartChargeState;
    public boolean mStateChanged;
    public final AnonymousClass1 mStateListener;
    public Context mSubDisplayContext;
    public final AnonymousClass8 mSubDisplayListener;
    public final boolean mSupportSubDisplay;
    public String mTip;
    public String mTipKey;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final OplusKeyguardVerifyManagerEx mVerifyManager;
    public final AnonymousClass2 mWakefulnessObserver;
    public static final Uri SMART_CHARGE_STATE_URI = Settings.System.getUriFor("smart_charge_switch_state");
    public static final Uri REGULAR_CHARGE_PROTECTION_MODE_STATUS_URI = Settings.System.getUriFor("regular_charge_protection_status");
    public boolean mPreventModeShow = false;
    public boolean mAnimHasShowWhenKeyguardFirstShow = false;
    public boolean mIsChargingProtectionState = false;
    public int mChargeAnimState = 4;
    public boolean mIsBootComplete = false;
    public final CopyOnWriteArrayList mChargeTipCallbacks = new CopyOnWriteArrayList();
    public final OplusAddBatteryStatus mOplusAddBatteryStatus = new OplusAddBatteryStatus();
    public SurfaceControlViewHost mSurfaceControlViewHost = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onStateChanged,newState = ", "ChargingAnimationImpl");
            ChargingAnimationImpl chargingAnimationImpl = this.this$0;
            KeyguardStateController keyguardStateController = chargingAnimationImpl.mKeyguardStateController;
            if (keyguardStateController != null && !keyguardStateController.isVisible()) {
                if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().isOneShotUnlockAnimKeyguard()) {
                    KgdLogUtil.i("ChargingAnimationImpl", "StatusBar onStateChanged skip TRIM_MEMORY, OneShot UNLOCK_ANIM_KEYGUARD");
                } else {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("ChargingAnimationImpl", "StatusBar onStateChanged TRIM_MEMORY_UI_HIDDEN.");
                    }
                    WindowManagerGlobal.getInstance().trimMemory(20);
                }
            }
            if (chargingAnimationImpl.mKeyguardStateController != null) {
                KgdLogUtil.i("ChargingAnimationImpl", "onStateChanged,isShowing = " + ((KeyguardStateControllerImpl) chargingAnimationImpl.mKeyguardStateController).mShowing + " , isVisible : " + chargingAnimationImpl.mKeyguardStateController.isVisible());
                OplusChargeAnimController oplusChargeAnimController = chargingAnimationImpl.mOplusChargeAnimController;
                boolean z = ((KeyguardStateControllerImpl) chargingAnimationImpl.mKeyguardStateController).mShowing;
                oplusChargeAnimController.getClass();
                ChargeUtil.setKeyguardShowing(z);
            }
            OplusKeyguardVerifyManagerEx oplusKeyguardVerifyManagerEx = chargingAnimationImpl.mVerifyManager;
            if (oplusKeyguardVerifyManagerEx != null && !oplusKeyguardVerifyManagerEx.needVerifyPwdWhenSysRebooted()) {
                chargingAnimationImpl.mAnimHasShowWhenKeyguardFirstShow = true;
                KgdLogUtil.w("ChargingAnimationImpl", "has unlock ever");
            } else if (!chargingAnimationImpl.mAnimHasShowWhenKeyguardFirstShow && i == 1 && chargingAnimationImpl.mOplusAddBatteryStatus.isRealCharging() && chargingAnimationImpl.isBootCompleted()) {
                ChargingAnimationImpl.m10240$$Nest$mcreateChargeAnim(chargingAnimationImpl);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$10, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass10 implements Runnable {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (Settings.Secure.getInt(this.this$0.mContext.getContentResolver(), "oplus_keyguard_charge_anim_show", 0) != 0) {
                Settings.Secure.putInt(this.this$0.mContext.getContentResolver(), "oplus_keyguard_charge_anim_show", 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$11, reason: invalid class name */
    public final class AnonymousClass11 implements Runnable {
        public /* synthetic */ ChargingAnimationImpl this$0;
        public /* synthetic */ int val$state;

        @Override // java.lang.Runnable
        public final void run() {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.val$state, "ChargingAnimationImpl", new StringBuilder("recordAnimShowingState state="));
            Settings.Secure.putInt(this.this$0.mContext.getContentResolver(), "oplus_keyguard_charge_anim_show", this.val$state);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            KgdLogUtil.i("ChargingAnimationImpl", "onFinishedGoingToSleep");
            ChargingAnimationImpl chargingAnimationImpl = this.this$0;
            chargingAnimationImpl.mIsScreenOn = false;
            chargingAnimationImpl.mPendingShowAnim = false;
            chargingAnimationImpl.mPendingShowTips = false;
            chargingAnimationImpl.mAnimHasShowWhenKeyguardFirstShow = true;
            chargingAnimationImpl.updateAnimeState(4, ChargeUtils.UPDATE_ANIM_SCREEN_OFF);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onFinishedWakingUp() {
            /*
                r9 = this;
                com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl r9 = r9.this$0
                r0 = 1
                r9.mIsScreenOn = r0
                com.android.systemui.common.charge.OplusAddBatteryStatus r1 = r9.mOplusAddBatteryStatus
                com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$4 r2 = r9.mHandler
                boolean r3 = r9.isBootCompleted()
                java.lang.String r4 = "onWakeUpForCharge-isBootComplete="
                java.lang.String r5 = ", mPendingShowAnim="
                java.lang.StringBuilder r4 = androidx.slice.widget.RowView$$ExternalSyntheticOutline0.m(r4, r5, r3)
                boolean r5 = r9.mPendingShowAnim
                r4.append(r5)
                java.lang.String r5 = ", mPendingShowTips="
                r4.append(r5)
                boolean r5 = r9.mPendingShowTips
                r4.append(r5)
                java.lang.String r5 = ", reason=onFinishedWakingUp"
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                java.lang.String r5 = "ChargingAnimationImpl"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r4)
                boolean r4 = r9.mPendingShowAnim
                if (r4 == 0) goto L67
                r4 = 0
                if (r3 != 0) goto L5d
                com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
                r6.getClass()
                boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
                if (r6 == 0) goto L55
                android.content.Context r6 = r9.mContext
                if (r6 == 0) goto L55
                java.lang.String r7 = "oplus_system_folding_mode"
                r8 = -1
                int r6 = com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy.getGlobalIntValue(r6, r7, r8)
                if (r6 == r8) goto L55
                r6 = r0
                goto L56
            L55:
                r6 = r4
            L56:
                java.lang.String r7 = "isFoldStateFromSettings , isFoldDeviceState :"
                com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m5137m(r7, r5, r6)
                if (r6 != 0) goto L67
            L5d:
                r2.removeMessages(r4)
                r6 = 1000(0x3e8, double:4.94E-321)
                r2.sendEmptyMessageDelayed(r4, r6)
                r9.mPendingShowAnim = r4
            L67:
                if (r3 == 0) goto Lb9
                boolean r2 = r9.mPendingShowTips
                if (r2 == 0) goto L78
                r9.removeTipsMessage()
                java.lang.String r1 = r9.mTipKey
                java.lang.String r2 = r9.mTip
                r9.dispatchChargeTipChange(r1, r2, r0)
                return
            L78:
                android.content.Context r2 = r9.mContext
                boolean r3 = r9.mIsChargingProtectionState
                kotlin.Pair r2 = com.oplus.systemui.keyguard.ChargeUtils.getChargeInfo(r2, r3, r1)
                java.lang.Object r3 = r2.getFirst()
                java.lang.String r3 = (java.lang.String) r3
                boolean r3 = r9.isReverseForStylus(r3)
                if (r3 == 0) goto L99
                boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
                if (r9 == 0) goto Lb9
                java.lang.String r9 = "onWakeUpForCharge Reverse-charging for stylus, do not show tips"
                com.oplusos.keyguard.utils.KgdLogUtil.d(r5, r9)
                return
            L99:
                boolean r1 = r1.isChargingForKeyguard()
                if (r1 == 0) goto Lb9
                java.lang.Object r1 = r2.getFirst()
                java.lang.String r1 = (java.lang.String) r1
                r9.mTipKey = r1
                java.lang.Object r1 = r2.getSecond()
                java.lang.String r1 = (java.lang.String) r1
                r9.mTip = r1
                r9.removeTipsMessage()
                java.lang.String r1 = r9.mTipKey
                java.lang.String r2 = r9.mTip
                r9.dispatchChargeTipChange(r1, r2, r0)
            Lb9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.AnonymousClass2.onFinishedWakingUp():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardOccludeChange(boolean z, boolean z2) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onKeyguardOccludeChange occluded= ", "ChargingAnimationImpl", z);
            if (z) {
                AnonymousClass4 anonymousClass4 = this.this$0.mHandler;
                ChargingAnimationImpl$$ExternalSyntheticLambda4 chargingAnimationImpl$$ExternalSyntheticLambda4 = new ChargingAnimationImpl$$ExternalSyntheticLambda4(2);
                chargingAnimationImpl$$ExternalSyntheticLambda4.f$0 = this;
                VarHandle.storeStoreFence();
                anonymousClass4.post(chargingAnimationImpl$$ExternalSyntheticLambda4);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            ChargingAnimationImpl chargingAnimationImpl = this.this$0;
            ArrayList arrayList = chargingAnimationImpl.mCallbacks;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = chargingAnimationImpl.mCallbacks;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    WeakReference weakReference = (WeakReference) obj;
                    if (weakReference != null && weakReference.get() != null) {
                        ((IAnimChargeChangedListener) weakReference.get()).onKeyguardVisibleChanged(z);
                    }
                }
            }
            if (z) {
                return;
            }
            chargingAnimationImpl.updateAnimeState(4, "keyguard gone");
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            if (this.this$0.mOplusChargeAnimController != null) {
                Typeface typeface = ChargeUtil.mTypeface;
                ChargeUtil.mCurrentUser = ActivityManager.getCurrentUser();
                ChargeLogUtil.normal("updateUser: " + ChargeUtil.mCurrentUser);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onLocaleListChanged() {
            KgdLogUtil.i("ChargingAnimationImpl", "onLocaleListChanged");
            this.this$0.makeSubDisplayContext();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$8, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass8 implements DisplayManager.DisplayListener {
        public /* synthetic */ ChargingAnimationImpl this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            ChargingAnimationImpl chargingAnimationImpl = this.this$0;
            if (chargingAnimationImpl.mIsOpen) {
                return;
            }
            OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
            if (i == companion.getInstance(chargingAnimationImpl.mContext).getSecondaryDisplayId()) {
                Integer secondaryDisplayState = companion.getInstance(this.this$0.mContext).getSecondaryDisplayState();
                this.this$0.mIsScreenOn = secondaryDisplayState.intValue() == 2;
                boolean zIsBootCompleted = this.this$0.isBootCompleted();
                ChargingAnimationImpl chargingAnimationImpl2 = this.this$0;
                if (chargingAnimationImpl2.mIsScreenOn && chargingAnimationImpl2.mPendingShowAnim && zIsBootCompleted) {
                    chargingAnimationImpl2.mHandler.removeMessages(0);
                    sendEmptyMessageDelayed(0, 1000L);
                    this.this$0.mPendingShowAnim = false;
                }
                ChargingAnimationImpl chargingAnimationImpl3 = this.this$0;
                if (chargingAnimationImpl3.mIsScreenOn && chargingAnimationImpl3.mPendingShowTips && zIsBootCompleted) {
                    chargingAnimationImpl3.removeTipsMessage();
                    ChargingAnimationImpl chargingAnimationImpl4 = this.this$0;
                    chargingAnimationImpl4.dispatchChargeTipChange(chargingAnimationImpl4.mTipKey, chargingAnimationImpl4.mTip, true);
                }
                KgdLogUtil.i("ChargingAnimationImpl", "onDisplayChanged , secondaryDisplayState : " + secondaryDisplayState);
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IAnimChargeChangedListener {
        void animChargeHasChanged(int i, boolean z);

        void onBatteryLevelChange(int i);

        void onKeyguardVisibleChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IChargeTipListener {
    }

    /* renamed from: -$$Nest$mcreateChargeAnim, reason: not valid java name */
    public static void m10240$$Nest$mcreateChargeAnim(ChargingAnimationImpl chargingAnimationImpl) {
        KgdLogUtil.i("ChargingAnimationImpl", "createChargeAnim");
        chargingAnimationImpl.mPendingShowAnim = false;
        chargingAnimationImpl.mAnimHasShowWhenKeyguardFirstShow = true;
        if (chargingAnimationImpl.mOplusChargeAnimController == null || !chargingAnimationImpl.isShouldResume()) {
            chargingAnimationImpl.recordAnimShowingState(0);
            chargingAnimationImpl.mChargeAnimState = 4;
        } else {
            chargingAnimationImpl.updateAnimeState(1, ChargeUtils.UPDATE_ANIM_PLUGGED_IN);
            chargingAnimationImpl.mChargeAnimState = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$4] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl$5] */
    public ChargingAnimationImpl(Context context) {
        Context context2;
        final int i = 0;
        this.mChargeProtectionStatus = 0;
        this.mLastTipKey = "";
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass3;
        this.mHandler = new Handler(Looper.getMainLooper()) { // from class: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.4
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                ChargingAnimationImpl chargingAnimationImpl = ChargingAnimationImpl.this;
                if (i2 == 0) {
                    ChargingAnimationImpl.m10240$$Nest$mcreateChargeAnim(chargingAnimationImpl);
                } else {
                    if (i2 != 1) {
                        return;
                    }
                    chargingAnimationImpl.removeTipsMessage();
                    chargingAnimationImpl.dispatchChargeTipChange(chargingAnimationImpl.mTipKey, chargingAnimationImpl.mTip, true);
                }
            }
        };
        ChargingAnimationImpl$$ExternalSyntheticLambda1 chargingAnimationImpl$$ExternalSyntheticLambda1 = new ChargingAnimationImpl$$ExternalSyntheticLambda1();
        chargingAnimationImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherExitObserver = chargingAnimationImpl$$ExternalSyntheticLambda1;
        ContentObserver contentObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.5
            public final /* synthetic */ ChargingAnimationImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                ChargingAnimationImpl chargingAnimationImpl;
                Context context3;
                ChargingAnimationImpl chargingAnimationImpl2;
                Context context4;
                switch (i) {
                    case 0:
                        super.onChange(z, uri);
                        Uri uri2 = ChargingAnimationImpl.SMART_CHARGE_STATE_URI;
                        if (uri2 != null && uri2.equals(uri) && (context3 = (chargingAnimationImpl = this.this$0).mContext) != null) {
                            chargingAnimationImpl.mSmartChargeState = Settings.System.getIntForUser(context3.getContentResolver(), "smart_charge_switch_state", -1, 0);
                            ChargingAnimationImpl chargingAnimationImpl3 = this.this$0;
                            OplusChargeAnimController oplusChargeAnimController = chargingAnimationImpl3.mOplusChargeAnimController;
                            if (oplusChargeAnimController != null) {
                                oplusChargeAnimController.updateSmartSwitchState(chargingAnimationImpl3.mSmartChargeState == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mSmartChargeState, "ChargingAnimationImpl", new StringBuilder("onChange mSmartChargeState = "));
                            break;
                        }
                        break;
                    case 1:
                        super.onChange(z, uri);
                        Uri uri3 = ChargingAnimationImpl.REGULAR_CHARGE_PROTECTION_MODE_STATUS_URI;
                        if (uri3 != null && uri3.equals(uri) && (context4 = (chargingAnimationImpl2 = this.this$0).mContext) != null) {
                            chargingAnimationImpl2.mChargeProtectionStatus = Settings.System.getIntForUser(context4.getContentResolver(), "regular_charge_protection_status", 0, 0);
                            ChargingAnimationImpl chargingAnimationImpl4 = this.this$0;
                            if (chargingAnimationImpl4.mOplusChargeAnimController != null) {
                                ChargeUtil.setChargeProtectionStatus(chargingAnimationImpl4.mChargeProtectionStatus == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mChargeProtectionStatus, "ChargingAnimationImpl", new StringBuilder("onChange mChargeProtectionStatus = "));
                            break;
                        }
                        break;
                    default:
                        super.onChange(z, uri);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i) {
                    case 2:
                        super.onChange(z);
                        this.this$0.getCurrentChargeProtectionState();
                        ChargingAnimationImpl chargingAnimationImpl = this.this$0;
                        Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(chargingAnimationImpl.mContext, chargingAnimationImpl.mIsChargingProtectionState, chargingAnimationImpl.mOplusAddBatteryStatus);
                        StringBuilder sb = new StringBuilder("mNightChargingProtectionObserver mLastTipKey=");
                        sb.append(this.this$0.mLastTipKey);
                        sb.append(",tipKey=");
                        KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, chargeInfo.getFirst(), "ChargingAnimationImpl");
                        if (this.this$0.isReverseForStylus(chargeInfo.getFirst())) {
                            if (LogUtil.getNormalDebug()) {
                                KgdLogUtil.d("ChargingAnimationImpl", "mNightChargingProtectionObserver Reverse-charging for stylus, do not show tips");
                                break;
                            }
                        } else if (!this.this$0.mLastTipKey.equals(chargeInfo.getFirst())) {
                            this.this$0.dispatchChargeTipChangeIfNeed(chargeInfo.getFirst(), chargeInfo.getSecond());
                            break;
                        }
                        break;
                    default:
                        super.onChange(z);
                        break;
                }
            }
        };
        final int i2 = 1;
        ContentObserver contentObserver2 = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.5
            public final /* synthetic */ ChargingAnimationImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                ChargingAnimationImpl chargingAnimationImpl;
                Context context3;
                ChargingAnimationImpl chargingAnimationImpl2;
                Context context4;
                switch (i2) {
                    case 0:
                        super.onChange(z, uri);
                        Uri uri2 = ChargingAnimationImpl.SMART_CHARGE_STATE_URI;
                        if (uri2 != null && uri2.equals(uri) && (context3 = (chargingAnimationImpl = this.this$0).mContext) != null) {
                            chargingAnimationImpl.mSmartChargeState = Settings.System.getIntForUser(context3.getContentResolver(), "smart_charge_switch_state", -1, 0);
                            ChargingAnimationImpl chargingAnimationImpl3 = this.this$0;
                            OplusChargeAnimController oplusChargeAnimController = chargingAnimationImpl3.mOplusChargeAnimController;
                            if (oplusChargeAnimController != null) {
                                oplusChargeAnimController.updateSmartSwitchState(chargingAnimationImpl3.mSmartChargeState == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mSmartChargeState, "ChargingAnimationImpl", new StringBuilder("onChange mSmartChargeState = "));
                            break;
                        }
                        break;
                    case 1:
                        super.onChange(z, uri);
                        Uri uri3 = ChargingAnimationImpl.REGULAR_CHARGE_PROTECTION_MODE_STATUS_URI;
                        if (uri3 != null && uri3.equals(uri) && (context4 = (chargingAnimationImpl2 = this.this$0).mContext) != null) {
                            chargingAnimationImpl2.mChargeProtectionStatus = Settings.System.getIntForUser(context4.getContentResolver(), "regular_charge_protection_status", 0, 0);
                            ChargingAnimationImpl chargingAnimationImpl4 = this.this$0;
                            if (chargingAnimationImpl4.mOplusChargeAnimController != null) {
                                ChargeUtil.setChargeProtectionStatus(chargingAnimationImpl4.mChargeProtectionStatus == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mChargeProtectionStatus, "ChargingAnimationImpl", new StringBuilder("onChange mChargeProtectionStatus = "));
                            break;
                        }
                        break;
                    default:
                        super.onChange(z, uri);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i2) {
                    case 2:
                        super.onChange(z);
                        this.this$0.getCurrentChargeProtectionState();
                        ChargingAnimationImpl chargingAnimationImpl = this.this$0;
                        Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(chargingAnimationImpl.mContext, chargingAnimationImpl.mIsChargingProtectionState, chargingAnimationImpl.mOplusAddBatteryStatus);
                        StringBuilder sb = new StringBuilder("mNightChargingProtectionObserver mLastTipKey=");
                        sb.append(this.this$0.mLastTipKey);
                        sb.append(",tipKey=");
                        KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, chargeInfo.getFirst(), "ChargingAnimationImpl");
                        if (this.this$0.isReverseForStylus(chargeInfo.getFirst())) {
                            if (LogUtil.getNormalDebug()) {
                                KgdLogUtil.d("ChargingAnimationImpl", "mNightChargingProtectionObserver Reverse-charging for stylus, do not show tips");
                                break;
                            }
                        } else if (!this.this$0.mLastTipKey.equals(chargeInfo.getFirst())) {
                            this.this$0.dispatchChargeTipChangeIfNeed(chargeInfo.getFirst(), chargeInfo.getSecond());
                            break;
                        }
                        break;
                    default:
                        super.onChange(z);
                        break;
                }
            }
        };
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubDisplayListener = anonymousClass8;
        final int i3 = 2;
        this.mNightChargingProtectionObserver = new ContentObserver(this, new Handler()) { // from class: com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.5
            public final /* synthetic */ ChargingAnimationImpl this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                ChargingAnimationImpl chargingAnimationImpl;
                Context context3;
                ChargingAnimationImpl chargingAnimationImpl2;
                Context context4;
                switch (i3) {
                    case 0:
                        super.onChange(z, uri);
                        Uri uri2 = ChargingAnimationImpl.SMART_CHARGE_STATE_URI;
                        if (uri2 != null && uri2.equals(uri) && (context3 = (chargingAnimationImpl = this.this$0).mContext) != null) {
                            chargingAnimationImpl.mSmartChargeState = Settings.System.getIntForUser(context3.getContentResolver(), "smart_charge_switch_state", -1, 0);
                            ChargingAnimationImpl chargingAnimationImpl3 = this.this$0;
                            OplusChargeAnimController oplusChargeAnimController = chargingAnimationImpl3.mOplusChargeAnimController;
                            if (oplusChargeAnimController != null) {
                                oplusChargeAnimController.updateSmartSwitchState(chargingAnimationImpl3.mSmartChargeState == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mSmartChargeState, "ChargingAnimationImpl", new StringBuilder("onChange mSmartChargeState = "));
                            break;
                        }
                        break;
                    case 1:
                        super.onChange(z, uri);
                        Uri uri3 = ChargingAnimationImpl.REGULAR_CHARGE_PROTECTION_MODE_STATUS_URI;
                        if (uri3 != null && uri3.equals(uri) && (context4 = (chargingAnimationImpl2 = this.this$0).mContext) != null) {
                            chargingAnimationImpl2.mChargeProtectionStatus = Settings.System.getIntForUser(context4.getContentResolver(), "regular_charge_protection_status", 0, 0);
                            ChargingAnimationImpl chargingAnimationImpl4 = this.this$0;
                            if (chargingAnimationImpl4.mOplusChargeAnimController != null) {
                                ChargeUtil.setChargeProtectionStatus(chargingAnimationImpl4.mChargeProtectionStatus == 1);
                            }
                            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.this$0.mChargeProtectionStatus, "ChargingAnimationImpl", new StringBuilder("onChange mChargeProtectionStatus = "));
                            break;
                        }
                        break;
                    default:
                        super.onChange(z, uri);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                switch (i3) {
                    case 2:
                        super.onChange(z);
                        this.this$0.getCurrentChargeProtectionState();
                        ChargingAnimationImpl chargingAnimationImpl = this.this$0;
                        Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(chargingAnimationImpl.mContext, chargingAnimationImpl.mIsChargingProtectionState, chargingAnimationImpl.mOplusAddBatteryStatus);
                        StringBuilder sb = new StringBuilder("mNightChargingProtectionObserver mLastTipKey=");
                        sb.append(this.this$0.mLastTipKey);
                        sb.append(",tipKey=");
                        KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, chargeInfo.getFirst(), "ChargingAnimationImpl");
                        if (this.this$0.isReverseForStylus(chargeInfo.getFirst())) {
                            if (LogUtil.getNormalDebug()) {
                                KgdLogUtil.d("ChargingAnimationImpl", "mNightChargingProtectionObserver Reverse-charging for stylus, do not show tips");
                                break;
                            }
                        } else if (!this.this$0.mLastTipKey.equals(chargeInfo.getFirst())) {
                            this.this$0.dispatchChargeTipChangeIfNeed(chargeInfo.getFirst(), chargeInfo.getSecond());
                            break;
                        }
                        break;
                    default:
                        super.onChange(z);
                        break;
                }
            }
        };
        this.mContext = context;
        if (this.mHasInit) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("charging.background");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.mBgHandler = handler;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass10);
        this.mLastTipKey = ChargeUtils.getCurrentLevelTipKey(context);
        this.mSupportSubDisplay = OplusSubDisplayUtils.Companion.getInstance(context).getSupportSubDisplay();
        ChargingAnimationControllerFactory.getInstance().getClass();
        this.mOplusChargeAnimController = OplusChargeAnimController.getInstance(context);
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            this.mOplusChargeAnimController.init(context);
        }
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(anonymousClass2);
        ((StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class)).addCallback(anonymousClass1);
        if (this.mSupportSubDisplay) {
            ((ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class)).addCallback(anonymousClass7);
        }
        this.mOplusChargeAnimController.setSupportSubDisplay(this.mSupportSubDisplay);
        OplusChargeAnimController oplusChargeAnimController = this.mOplusChargeAnimController;
        KeyguardFeatureOption.INSTANCE.getClass();
        oplusChargeAnimController.isHighFramePlatform(Boolean.valueOf(KeyguardFeatureOption.isHighFramePlatform()));
        this.mKeyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        this.mUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mVerifyManager = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager();
        this.mCallbacks = new ArrayList();
        OplusChargeAnimController oplusChargeAnimController2 = this.mOplusChargeAnimController;
        FeatureOption.INSTANCE.getClass();
        boolean zIsTablet = FeatureOption.isTablet();
        oplusChargeAnimController2.getClass();
        ChargeUtil.setTablet(zIsTablet);
        OplusChargeAnimController oplusChargeAnimController3 = this.mOplusChargeAnimController;
        boolean zIsFoldDevice = FeatureOption.isFoldDevice();
        oplusChargeAnimController3.getClass();
        ChargeUtil.setFoldDevice(zIsFoldDevice);
        this.mOplusChargeAnimController.registerListener(this);
        Uri uri = SMART_CHARGE_STATE_URI;
        if (uri != null && context != null && context.getContentResolver() != null) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver, -1);
            int intForUser = Settings.System.getIntForUser(context.getContentResolver(), "smart_charge_switch_state", -1, 0);
            this.mSmartChargeState = intForUser;
            OplusChargeAnimController oplusChargeAnimController4 = this.mOplusChargeAnimController;
            if (oplusChargeAnimController4 != null) {
                oplusChargeAnimController4.updateSmartSwitchState(intForUser == 1);
            }
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.mSmartChargeState, "ChargingAnimationImpl", new StringBuilder("registerObserver mSmartChargeState = "));
        }
        Uri uri2 = REGULAR_CHARGE_PROTECTION_MODE_STATUS_URI;
        if (uri2 != null && context != null && context.getContentResolver() != null) {
            try {
                context.getContentResolver().registerContentObserver(uri2, false, contentObserver2, 0);
            } catch (Exception unused) {
                KgdLogUtil.e("ChargingAnimationImpl", "registerRegularChargeProtectionObserver exception");
            }
            int intForUser2 = Settings.System.getIntForUser(this.mContext.getContentResolver(), "regular_charge_protection_status", 0, 0);
            this.mChargeProtectionStatus = intForUser2;
            if (this.mOplusChargeAnimController != null) {
                ChargeUtil.setChargeProtectionStatus(intForUser2 == 1);
            }
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(this.mChargeProtectionStatus, "ChargingAnimationImpl", new StringBuilder("registerObserver mChargeProtectionStatus = "));
        }
        OplusBatteryController.Companion.getInstance().registerIBatteryStateChanged(this);
        DeviceStateController.getInstance().addCallback(this);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPreventMode().addCallback((IOplusPreventModeCallback) this);
        if (!FeatureOption.isFluidDeviceForCharge()) {
            AppSwitchManager.INSTANCE.addLauncherExitCallback(this.mLauncherExitObserver);
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            boolean zIsOpenOrHalfOpen = DeviceStateController.getInstance().isOpenOrHalfOpen();
            this.mIsOpen = zIsOpenOrHalfOpen;
            this.mOplusChargeAnimController.updateOpenState(zIsOpenOrHalfOpen);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("ChargingAnimationImpl", "init, mIsOpen=" + this.mIsOpen);
            }
        }
        if (this.mSupportSubDisplay && (context2 = this.mContext) != null) {
            ((DisplayManager) context2.getSystemService("display")).registerDisplayListener(this.mSubDisplayListener, this.mHandler);
            makeSubDisplayContext();
            if (!this.mIsOpen) {
                this.mOplusChargeAnimController.updateContext(this.mSubDisplayContext);
            }
        }
        this.mUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        Handler handler2 = this.mBgHandler;
        ChargingAnimationImpl$$ExternalSyntheticLambda4 chargingAnimationImpl$$ExternalSyntheticLambda4 = new ChargingAnimationImpl$$ExternalSyntheticLambda4(i2);
        chargingAnimationImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        handler2.post(chargingAnimationImpl$$ExternalSyntheticLambda4);
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor("charge_protection_current_state"), this.mNightChargingProtectionObserver, 0);
        this.mHasInit = true;
        this.mEeffectView = new COESysEffect(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCurrentChargeProtectionState() {
        Context context = this.mContext;
        if (context != null) {
            this.mIsChargingProtectionState = Settings.System.getInt(context.getContentResolver(), "charge_protection_current_state", 0) == 1;
        }
    }

    public static synchronized ChargingAnimationImpl getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new ChargingAnimationImpl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public final void dispatchAnimStateChange(int i, boolean z) {
        ArrayList arrayList = this.mCallbacks;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = this.mCallbacks;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference != null && weakReference.get() != null) {
                ((IAnimChargeChangedListener) weakReference.get()).animChargeHasChanged(i, z);
            }
        }
    }

    public final void dispatchChargeTipChange(String str, String str2, boolean z) {
        if (this.mContext == null) {
            KgdLogUtil.i("ChargingAnimationImpl", "dispatchChargeTipChange mContext null");
            return;
        }
        String string = this.mContext.getString(R.string.keyguard_battery_level_current, NumberFormat.getPercentInstance().format(this.mLevel / 100.0f));
        StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("dispatchChargeTipChange refreshAnim=", ", tipKey=", str, z, ", tip=");
        sbM.append(str2);
        sbM.append(", mLevel=");
        sbM.append(this.mLevel);
        sbM.append(", disChargingMessage=");
        sbM.append(string);
        KgdLogUtil.i("ChargingAnimationImpl", sbM.toString());
        if (this.mChargeTipCallbacks.size() > 0) {
            Iterator it = this.mChargeTipCallbacks.iterator();
            while (it.hasNext()) {
                LockIconTipsController$chargeTipCallback$1 lockIconTipsController$chargeTipCallback$1 = (LockIconTipsController$chargeTipCallback$1) ((IChargeTipListener) it.next());
                int state = ((SysuiStatusBarStateController) lockIconTipsController$chargeTipCallback$1.this$0.statusBarStateController.get()).getState();
                boolean z2 = ((DefaultKeyguardInSettingsObserver) lockIconTipsController$chargeTipCallback$1.this$0.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard;
                boolean z3 = ((OplusBiometricAuthController) lockIconTipsController$chargeTipCallback$1.this$0.oplusBiometricAuthControllerLazy.get()).isImmersed;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sb = new StringBuilder("chargeTipCallback->, refreshAnim=");
                    sb.append(z);
                    sb.append(", tipKey=");
                    sb.append((Object) str);
                    sb.append(", tip=");
                    DeviceSettingItem$$ExternalSyntheticOutline0.m(str2, ", isDefaultKeyguardInSettings=", ", statusBarStateController.state=", sb, z2);
                    MobileInputLogger$$ExternalSyntheticOutline0.m(state, "LockIconTipsController-->", "SystemUi--Keyguard", sb);
                }
                String str3 = TextUtils.isEmpty(str) ? "CURRENT_LEVEL" : str;
                if (z2 || z3) {
                    if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && state != 2) {
                        lockIconTipsController$chargeTipCallback$1.this$0.handler.removeMessages(100);
                        Message messageObtainMessage = lockIconTipsController$chargeTipCallback$1.this$0.handler.obtainMessage(100);
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("refreshAnim", z);
                        bundle.putString("tipKey", str3);
                        bundle.putString("tip", str2);
                        messageObtainMessage.setData(bundle);
                        long j = z ? 1000L : 0L;
                        LockIconTipsController lockIconTipsController = lockIconTipsController$chargeTipCallback$1.this$0;
                        str2.getClass();
                        lockIconTipsController.currentChargeTip = str2;
                        lockIconTipsController$chargeTipCallback$1.this$0.handler.sendMessageDelayed(messageObtainMessage, j);
                    }
                }
            }
        }
    }

    public final void dispatchChargeTipChangeIfNeed(String str, String str2) {
        if (this.mContext == null) {
            return;
        }
        this.mLastTipKey = str;
        if (this.mIsScreenOn && isBootCompleted()) {
            removeTipsMessage();
            dispatchChargeTipChange(str, str2, false);
        } else {
            this.mPendingShowTips = true;
            this.mTipKey = str;
            this.mTip = str2;
        }
    }

    public final boolean isBootCompleted() {
        if (!this.mIsBootComplete) {
            this.mIsBootComplete = FeatureOption.isBootCompleted();
        }
        return this.mIsBootComplete;
    }

    public final boolean isKeyguardOrLauncherShowing() {
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        if (keyguardStateController != null && keyguardStateController.isVisible()) {
            return true;
        }
        if (!isKeyguardShowing$1()) {
            AppSwitchManager.INSTANCE.getClass();
            if (AppSwitchManager.isInLauncher) {
                return true;
            }
        }
        return !this.mIsOpen && this.mIsHomeCardVisible;
    }

    public final boolean isKeyguardShowing$1() {
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        return keyguardStateController != null && ((KeyguardStateControllerImpl) keyguardStateController).mShowing;
    }

    public final boolean isReverseForStylus(String str) {
        return this.mContext.getString(R.string.keyguard_wireless_reverse_charging).equals(str) && ChargeUtils.witchPenCap(this.mContext);
    }

    public final boolean isShouldResume() {
        StringBuilder sb = new StringBuilder("isShouldResume, isKeyguardOrLauncherShowing = ");
        sb.append(isKeyguardOrLauncherShowing());
        sb.append(", isFluidDevice=");
        ChargeUtils chargeUtils = ChargeUtils.INSTANCE;
        sb.append(FeatureOption.isFluidDeviceForCharge());
        sb.append(", isKeyguardShowing = ");
        sb.append(isKeyguardShowing$1());
        sb.append(", isLauncherShowing = ");
        AppSwitchManager appSwitchManager = AppSwitchManager.INSTANCE;
        appSwitchManager.getClass();
        sb.append(AppSwitchManager.isInLauncher);
        sb.append(", mPreventModeShow : ");
        sb.append(this.mPreventModeShow);
        sb.append(", mIsOpen: ");
        sb.append(this.mIsOpen);
        sb.append(", mIsHomeCardVisible: ");
        sb.append(this.mIsHomeCardVisible);
        sb.append(", mIsScreenOn: ");
        sb.append(this.mIsScreenOn);
        sb.append(", mIsBootComplete: ");
        OplusChargeAnimController$$ExternalSyntheticOutline0.m("ChargingAnimationImpl", sb, this.mIsBootComplete);
        if (!this.mUpdateMonitor.mDeviceProvisioned) {
            KgdLogUtil.w("ChargingAnimationImpl", "mDeviceProvisioned is false");
            return false;
        }
        if (!isKeyguardOrLauncherShowing()) {
            KgdLogUtil.w("ChargingAnimationImpl", "keyguard or launcher is not showing");
            return false;
        }
        if (this.mPreventModeShow) {
            KgdLogUtil.w("ChargingAnimationImpl", "prevent mode showing");
            return false;
        }
        boolean z = this.mSupportSubDisplay;
        if (z && !this.mIsOpen && ChargeUtils.isStickWallpaper(this.mContext)) {
            KgdLogUtil.w("ChargingAnimationImpl", "in sub display and is stick wallpaper");
            return false;
        }
        if (z && !this.mIsOpen) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isVersionSellMode()) {
                KgdLogUtil.w("ChargingAnimationImpl", "in sub display and is sell mode");
                return false;
            }
        }
        if (KeyguardUtils.Companion.isSystemFbeMode(this.mContext)) {
            KgdLogUtil.w("ChargingAnimationImpl", "isSystemFbeMode, return");
            return false;
        }
        if (!FeatureOption.isFluidDeviceForCharge() || !this.mIsScreenOn || !this.mIsBootComplete || isKeyguardShowing$1()) {
            return true;
        }
        appSwitchManager.getClass();
        if (!AppSwitchManager.isInLauncher) {
            return true;
        }
        KgdLogUtil.w("ChargingAnimationImpl", "fluid device no need show charge anim on launcher");
        return false;
    }

    public final void makeSubDisplayContext() {
        Context context;
        if (!this.mSupportSubDisplay || (context = this.mContext) == null) {
            return;
        }
        if (this.mConfiguration == null) {
            this.mConfiguration = context.getResources().getConfiguration();
        }
        if (this.mDensityContext == null) {
            this.mDensityContext = this.mContext.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1).createConfigurationContext(this.mConfiguration);
        }
        if (this.mDensityContext != null) {
            Display secondaryDisplay = OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSecondaryDisplay();
            if (secondaryDisplay != null) {
                this.mSubDisplayContext = this.mDensityContext.createDisplayContext(secondaryDisplay).createWindowContext(2038, null).createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1);
            } else {
                KgdLogUtil.w("ChargingAnimationImpl", "makeSubDisplayContext , subDisplay is null");
            }
        }
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onAdditionalBatteryStateChanged(OplusAddBatteryStatus oplusAddBatteryStatus) {
        ComponentName topActivityComponentName;
        if (this.mOplusChargeAnimController == null) {
            KgdLogUtil.w("ChargingAnimationImpl", "Controller is null , return");
            return;
        }
        if (oplusAddBatteryStatus == null) {
            KgdLogUtil.w("ChargingAnimationImpl", "BatteryStatus is null , return");
            return;
        }
        int level = oplusAddBatteryStatus.getLevel();
        int i = 0;
        if (level <= 0) {
            ChargingAnimationImpl$$ExternalSyntheticLambda2 chargingAnimationImpl$$ExternalSyntheticLambda2 = new ChargingAnimationImpl$$ExternalSyntheticLambda2(i);
            chargingAnimationImpl$$ExternalSyntheticLambda2.f$0 = this;
            chargingAnimationImpl$$ExternalSyntheticLambda2.f$1 = level;
            VarHandle.storeStoreFence();
            this.mBgHandler.post(chargingAnimationImpl$$ExternalSyntheticLambda2);
        }
        Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(this.mContext, this.mIsChargingProtectionState, oplusAddBatteryStatus);
        StringBuilder sb = new StringBuilder("onAdditionalBatteryStateChanged mLastTipKey=");
        sb.append(this.mLastTipKey);
        sb.append(",tipKey=");
        KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, chargeInfo.getFirst(), "ChargingAnimationImpl");
        if (!this.mLastTipKey.equals(chargeInfo.getFirst()) && !isReverseForStylus(chargeInfo.getFirst())) {
            dispatchChargeTipChangeIfNeed(chargeInfo.getFirst(), chargeInfo.getSecond());
        }
        OplusAddBatteryStatus oplusAddBatteryStatus2 = this.mOplusAddBatteryStatus;
        if (oplusAddBatteryStatus2.equal(oplusAddBatteryStatus) && !oplusAddBatteryStatus2.getHighLowLevelChange()) {
            KgdLogUtil.w("ChargingAnimationImpl", "oplusAddBatteryStatus is same as last time , return");
            return;
        }
        boolean zIsRealCharging = oplusAddBatteryStatus2.isRealCharging();
        oplusAddBatteryStatus2.deepClone(oplusAddBatteryStatus);
        KgdLogUtil.i("ChargingAnimationImpl", "onAdditionalBatteryStateChanged:" + oplusAddBatteryStatus2.toString());
        if (oplusAddBatteryStatus2.isPluggin() || oplusAddBatteryStatus2.isRealCharging()) {
            OplusChargeAnimController oplusChargeAnimController = this.mOplusChargeAnimController;
            if (oplusChargeAnimController == null) {
                KgdLogUtil.w("ChargingAnimationImpl", "mOplusChargeAnimController is null");
            } else {
                oplusChargeAnimController.updateOplusChargeInfo(oplusAddBatteryStatus2.isWirelessCharging, this.mLevel, oplusAddBatteryStatus2.getChargerWattage() + "", oplusAddBatteryStatus2.getChargerWattageOrigin(), oplusAddBatteryStatus2.getChargerTechnology(), oplusAddBatteryStatus2.isHeatStateActive, oplusAddBatteryStatus2.getSupportSingleSmartCharge());
            }
        }
        if (!oplusAddBatteryStatus2.isRealCharging()) {
            this.mPendingShowAnim = false;
            updateAnimeState(4, oplusAddBatteryStatus2.isPluggin() ? ChargeUtils.UPDATE_ANIM_CHARGING_DISCONNECT : ChargeUtils.UPDATE_ANIM_PLUGGED_OUT);
            if (!oplusAddBatteryStatus2.isPluggin() && !oplusAddBatteryStatus2.isWirelessChargingReverse) {
                dispatchAnimStateChange(4, false);
                oplusAddBatteryStatus2.chargerTechnology = 0;
                oplusAddBatteryStatus2.chargerWattage = 0;
                oplusAddBatteryStatus2.chargerWattageOrigin = 0;
                oplusAddBatteryStatus2.isWirelessCharging = false;
                oplusAddBatteryStatus2.isWirelessChargingReverse = false;
                oplusAddBatteryStatus2.isHeatStateActive = false;
                oplusAddBatteryStatus2.plugged = 0;
                oplusAddBatteryStatus2.isFull = false;
                oplusAddBatteryStatus2.batteryCharging = false;
                oplusAddBatteryStatus2.notifyCode = 0;
                oplusAddBatteryStatus2.status = 1;
                oplusAddBatteryStatus2.highLowLevelChange = false;
                oplusAddBatteryStatus2.supportSingleSmartCharge = false;
            }
        } else if (!zIsRealCharging) {
            KgdLogUtil.i("ChargingAnimationImpl", "createChargeAnimIfNeed, mIsScreenOn : " + this.mIsScreenOn);
            if (isShouldResume()) {
                dispatchAnimStateChange(4, oplusAddBatteryStatus2.isChargingForKeyguard());
                recordAnimShowingState(1);
                if (this.mIsScreenOn && isBootCompleted()) {
                    this.mChargeAnimState = 0;
                    AnonymousClass4 anonymousClass4 = this.mHandler;
                    anonymousClass4.removeMessages(0);
                    anonymousClass4.sendEmptyMessageDelayed(0, 200L);
                } else {
                    this.mChargeAnimState = 0;
                    this.mPendingShowAnim = true;
                }
            } else {
                dispatchAnimStateChange(5, oplusAddBatteryStatus2.isChargingForKeyguard());
                KgdLogUtil.i("ChargingAnimationImpl", "isShouldResume() is false");
            }
        }
        boolean zIsRealCharging2 = oplusAddBatteryStatus2.isRealCharging();
        boolean z = oplusAddBatteryStatus2.isWirelessCharging;
        if (this.mContext == null) {
            return;
        }
        if (zIsRealCharging2 && z) {
            KeyguardUtils.Companion.getClass();
            try {
                topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
            } catch (RemoteException e) {
                KgdLogUtil.e("KeyguardUtils", e.getMessage(), e);
                topActivityComponentName = null;
            }
            if (topActivityComponentName == null || !"com.oplus.engineermode".equals(topActivityComponentName.getPackageName())) {
                KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                if (companion.shouldShowWirelessNotification(this.mContext)) {
                    ((NotificationManager) this.mContext.getSystemService(NotificationManager.class)).notify("ChargingAnimationImpl", 10, new Notification.Builder(this.mContext, "ALR").setSmallIcon(R.drawable.wireless_charging_shift_prompt_notify_icon).setContentText(this.mContext.getString(R.string.Wireless_charging_deviation_warning)).setAutoCancel(true).setVisibility(1).setCategory("sys").build());
                    companion.updateWirelessNotificationSp(this.mContext);
                    return;
                }
                return;
            }
        }
        ((NotificationManager) this.mContext.getSystemService(NotificationManager.class)).cancel("ChargingAnimationImpl", 10);
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onBatteryStateChanged(int i) {
        boolean zIsBootCompleted = isBootCompleted();
        int i2 = 0;
        if (i <= 0) {
            Handler handler = this.mBgHandler;
            ChargingAnimationImpl$$ExternalSyntheticLambda2 chargingAnimationImpl$$ExternalSyntheticLambda2 = new ChargingAnimationImpl$$ExternalSyntheticLambda2(i2);
            chargingAnimationImpl$$ExternalSyntheticLambda2.f$0 = this;
            chargingAnimationImpl$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(chargingAnimationImpl$$ExternalSyntheticLambda2);
        }
        if (this.mLevel != i) {
            this.mOplusAddBatteryStatus.setLevel(i);
            this.mOplusChargeAnimController.updateLevel(i);
            ChargeUtils.setBatteryIsLow(i);
            ArrayList arrayList = this.mCallbacks;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = this.mCallbacks;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    WeakReference weakReference = (WeakReference) obj;
                    if (weakReference != null && weakReference.get() != null) {
                        ((IAnimChargeChangedListener) weakReference.get()).onBatteryLevelChange(i);
                    }
                }
            }
            if (this.mLevel == 0) {
                this.mLevel = i;
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("ChargingAnimationImpl", "onBatteryStateChanged first tips after reboot, return");
                    return;
                }
                return;
            }
            this.mLevel = i;
            Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(this.mContext, this.mIsChargingProtectionState, this.mOplusAddBatteryStatus);
            StringBuilder sb = new StringBuilder("onBatteryStateChanged mLastTipKey=");
            sb.append(this.mLastTipKey);
            sb.append(",tipKey=");
            sb.append(chargeInfo.getFirst());
            sb.append(",tip=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(i, chargeInfo.getSecond(), ",level=", ",isBootComplete=", sb);
            sb.append(zIsBootCompleted);
            KgdLogUtil.i("ChargingAnimationImpl", sb.toString());
            if (isReverseForStylus(chargeInfo.getFirst())) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("ChargingAnimationImpl", "onBatteryStateChanged Reverse-charging for stylus, do not show tips");
                    return;
                }
                return;
            }
            if (!zIsBootCompleted || this.mPendingShowTips) {
                dispatchChargeTipChangeIfNeed(chargeInfo.getFirst(), chargeInfo.getSecond());
            } else {
                dispatchChargeTipChange(chargeInfo.getFirst(), chargeInfo.getSecond(), false);
            }
            if (AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType() && AodData.getInstance(this.mContext).mAodIsInShow && !this.mUpdateMonitor.mDeviceInteractive) {
                AODDisplayUtil.getInstance(this.mContext).requestScreenState(1, 300, "onBatteryStateChanged");
            }
        }
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        AnonymousClass4 anonymousClass4 = this.mHandler;
        anonymousClass4.removeMessages(3);
        Message messageObtain = Message.obtain();
        messageObtain.setWhat(3);
        ChargingAnimationImpl$$ExternalSyntheticLambda2 chargingAnimationImpl$$ExternalSyntheticLambda2 = new ChargingAnimationImpl$$ExternalSyntheticLambda2(1);
        chargingAnimationImpl$$ExternalSyntheticLambda2.f$0 = this;
        chargingAnimationImpl$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        messageObtain.setCallback(chargingAnimationImpl$$ExternalSyntheticLambda2);
        anonymousClass4.sendMessage(messageObtain);
    }

    public final void recordAnimShowingState(int i) {
        Handler handler;
        if (this.mContext == null || (handler = this.mBgHandler) == null) {
            return;
        }
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        anonymousClass11.val$state = i;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass11);
    }

    public final void registerCallback(WeakReference weakReference) {
        IAnimChargeChangedListener iAnimChargeChangedListener = (IAnimChargeChangedListener) weakReference.get();
        KgdLogUtil.i("ChargingAnimationImpl", "registerCallback, listener : " + iAnimChargeChangedListener);
        if (iAnimChargeChangedListener == null || this.mCallbacks.contains(weakReference)) {
            return;
        }
        this.mCallbacks.add(weakReference);
        iAnimChargeChangedListener.animChargeHasChanged(this.mChargeAnimState, this.mOplusAddBatteryStatus.isChargingForKeyguard());
        iAnimChargeChangedListener.onBatteryLevelChange(this.mLevel);
    }

    public final void removeTipsMessage() {
        this.mPendingShowTips = false;
        removeMessages(1);
    }

    public final void unregisterCallback(WeakReference weakReference) {
        KgdLogUtil.i("ChargingAnimationImpl", "unregisterCallback, call back : " + weakReference.get());
        this.mCallbacks.remove(weakReference);
    }

    public final void updateAnimeState(int i, String str) {
        AnonymousClass4 anonymousClass4;
        if ((i == 4 || i == 1) && (anonymousClass4 = this.mHandler) != null && anonymousClass4.hasMessages(0)) {
            anonymousClass4.removeMessages(0);
        }
        OplusChargeAnimController oplusChargeAnimController = this.mOplusChargeAnimController;
        if (oplusChargeAnimController != null) {
            oplusChargeAnimController.updateChargeAnimState(i, str);
        }
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onBatteryStateChanged(OplusBatteryStatus oplusBatteryStatus) {
    }
}
