package com.oplus.systemui.aod.common;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.WindowManager;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodManager {
    public static AodManager sAodManager;
    public Context mContext;
    public boolean mCurrentNearState;
    public Handler mHandler;
    public int mIsNetworkLessOrSatelliteState;
    public boolean mIsOrientationUpsideDown;
    public AnonymousClass2 mNetworkLessOrSatelliteStateObserver;
    public boolean mOnNearState;
    public int mPhoneState;
    public int mPowerOffReason;
    public int mRotation;
    public int mRotationWhilePowerOff;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public PowerManager.WakeLock mWakeLock;
    public boolean mWhiteSwanExpandedLandscapeWhenPowerOff;
    public WindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.common.AodManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AodManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onPhoneStateChanged(int i) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "onPhoneStateChanged:", LogUtil.TAG_AOD, "AodManager");
            }
            this.this$0.mPhoneState = i;
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [com.oplus.systemui.aod.common.AodManager$2] */
    public static AodManager getInstance(Context context) {
        if (sAodManager == null) {
            AodManager aodManager = new AodManager();
            aodManager.mPhoneState = 0;
            aodManager.mIsNetworkLessOrSatelliteState = 0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = aodManager;
            VarHandle.storeStoreFence();
            aodManager.mUpdateMonitorCallback = anonymousClass1;
            Context applicationContext = context.getApplicationContext();
            aodManager.mContext = applicationContext;
            aodManager.mHandler = new Handler(Looper.getMainLooper());
            aodManager.mWindowManager = (WindowManager) applicationContext.getSystemService("window");
            PowerManager powerManager = (PowerManager) applicationContext.getSystemService("power");
            if (powerManager != null) {
                aodManager.mWakeLock = powerManager.newWakeLock(1, "AodService:wakeLock");
            }
            aodManager.mWakeLock.setReferenceCounted(false);
            Handler handler = aodManager.mHandler;
            AodManager$$ExternalSyntheticLambda0 aodManager$$ExternalSyntheticLambda0 = new AodManager$$ExternalSyntheticLambda0();
            aodManager$$ExternalSyntheticLambda0.f$0 = aodManager;
            VarHandle.storeStoreFence();
            handler.post(aodManager$$ExternalSyntheticLambda0);
            aodManager.mNetworkLessOrSatelliteStateObserver = new ContentObserver(aodManager.mHandler) { // from class: com.oplus.systemui.aod.common.AodManager.2
                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    AodManager aodManager2 = AodManager.this;
                    aodManager2.mIsNetworkLessOrSatelliteState = AbsSettingsValueProxy.getGlobalIntValue(aodManager2.mContext, "is_network_less_or_satellite_state", 0);
                    if (LogUtil.getNormalDebug()) {
                        ClipboardOverlayView$$ExternalSyntheticOutline0.m(AodManager.this.mIsNetworkLessOrSatelliteState, LogUtil.TAG_AOD, "AodManager", new StringBuilder("mNetworkLessOrSatelliteStateObserver:"));
                    }
                }
            };
            MultiUserContentHelper.registerForUserSwitch(applicationContext, MultiUserContentHelper.getGlobalUri("is_network_less_or_satellite_state"), false, aodManager.mNetworkLessOrSatelliteStateObserver, -2);
            sAodManager = aodManager;
        }
        return sAodManager;
    }

    public final void acquireWakeLock(long j) {
        LogUtil.i(LogUtil.TAG_AOD, "AodManager", "acquireWakeLock: " + j);
        AODDisplayUtil.getInstance(this.mContext).acquireWakeLockInWorkThread(1, j);
    }

    public int getPowerOffReason() {
        return this.mPowerOffReason;
    }

    public int getScreenState() {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager != null) {
            return windowManager.getDefaultDisplay().getState();
        }
        return 0;
    }

    public final boolean isInCall() {
        return this.mPhoneState != 0 || this.mIsNetworkLessOrSatelliteState == 1;
    }

    public final boolean isPortrait() {
        return this.mRotation == 0;
    }

    public final boolean isPortraitWhilePowerOff() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isWhiteSwanFoldDevice() || DeviceStateController.getInstance().isFolding()) {
            if (this.mRotationWhilePowerOff != 1) {
                return false;
            }
        } else if (this.mRotation != 0) {
            return false;
        }
        return true;
    }

    public final boolean notNeedWakeAod() {
        AodStealthModeManager.INSTANCE.getClass();
        if (!AodStealthModeManager.isStealthSecurityModeEnable()) {
            if (AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessTypeInEnergySaveSituation()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodManager", "notNeedWakeAod, return false while not support panoramic aod all day, or large fold devices not in folding state.");
                    return false;
                }
            } else {
                if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(this.mContext)) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodManager", "notNeedWakeAod return true, checkInDuration false");
                    }
                    return true;
                }
                if (ZenAodUtils.isZenAodSwitchOn(this.mContext) && ZenAodUtils.isInZenMode(this.mContext)) {
                    LogUtil.i(LogUtil.TAG_AOD, "AodManager", "notNeedWakeAod return true, is in ZenMode");
                    return true;
                }
            }
        }
        return false;
    }

    public void setCurrentNearState(boolean z) {
        this.mCurrentNearState = z;
    }

    public void setOnNearState(boolean z) {
        this.mOnNearState = z;
    }

    public void setOrientationUpsideDown(boolean z) {
        this.mIsOrientationUpsideDown = z;
    }

    public final boolean shouldRapidUnlockWhilePanoramicAOD() {
        if (isPortraitWhilePowerOff()) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLargeScreenFolding();
    }

    public final void updateRotation(boolean z) {
        int rotation = this.mWindowManager.getDefaultDisplay().getRotation();
        if (!z) {
            this.mRotation = rotation;
            return;
        }
        this.mRotation = 0;
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(rotation, "updateRotation: realRotation= ", LogUtil.TAG_AOD, "AodManager");
        }
    }
}
