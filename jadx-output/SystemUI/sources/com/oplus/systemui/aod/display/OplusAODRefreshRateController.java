package com.oplus.systemui.aod.display;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.Display;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.screenmode.OplusDisplayModeManager;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAODRefreshRateController {
    public static final String BIOMETRIC_AUTHENTICATED_OF_SMT = "BiometricAuthenticatedOfSMT";
    public static final Companion Companion = new Companion();
    public static final String SETTINGS_KEY_1HZ_AOD_ENABLE = "Setting_AodClockModeOriginalType_ONEHZ";
    private static final String TAG = "OplusAODRefreshRateController";
    private final Lazy aodLockInLTPO$delegate = LazyKt__LazyJVMKt.lazy(new OplusAODRefreshRateController$$ExternalSyntheticLambda0());
    public volatile int aodRefreshRateStatus;
    public long aodTimeStampInLTPO;
    private final Context context;
    public boolean enableLTPOAod;
    public boolean oneHzAODEnable;
    private final ContentObserver oneHzAODEnableObserver;
    private DisplayStateListener oplusDisplayState;
    public float refreshRateSet;
    private RequestRefreshRateRunnable requestRefreshRateRunnable;
    private final WakefulnessLifecycle.Observer wakefulnessLifeLifecycleObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplayStateListener implements BaseDisplayUtil.OplusDisplayStateListener {
        public int displayState;
        public /* synthetic */ OplusAODRefreshRateController this$0;

        @Override // com.oplus.systemui.aod.display.BaseDisplayUtil.OplusDisplayStateListener
        public final void onDisplayChanged(int i) {
            OplusAODRefreshRateController oplusAODRefreshRateController = this.this$0;
            if (this.displayState != i) {
                this.displayState = i;
                if (i == 1) {
                    AodFeatureOption.INSTANCE.getClass();
                    if (AodFeatureOption.isVideoModeAodSupport()) {
                        oplusAODRefreshRateController.updateRefreshRateIfNeeded(i, false, "Display#STATE_OFF", false);
                        return;
                    } else {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                            Log.d("SystemUi--Aod", "OplusAODRefreshRateController-->not support changed refresh rate");
                            return;
                        }
                        return;
                    }
                }
                if (i != 2) {
                    if (i == 3 || i == 4) {
                        oplusAODRefreshRateController.updateRefreshRateIfNeeded(i, false, "Display#STATE_DOZE/DOZE_SUSPEND", false);
                        return;
                    }
                    return;
                }
                AodFeatureOption.INSTANCE.getClass();
                if (AodFeatureOption.isVideoModeAodSupport()) {
                    oplusAODRefreshRateController.updateRefreshRateIfNeeded(i, false, "Display#STATE_ON", false);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RequestRefreshRateRunnable implements Runnable {
        private final Context context;
        public boolean mDozing;
        public final float newLcdRefreshRate;
        public float refreshRate;
        public final float refreshRateForPanoramicAod;
        public final float refreshRateForVideoModeAod;

        public RequestRefreshRateRunnable(boolean z, Context context) {
            this.mDozing = z;
            Context applicationContext = context.getApplicationContext();
            this.context = applicationContext;
            this.refreshRateForPanoramicAod = 60.0f;
            this.newLcdRefreshRate = 120.0f;
            if (applicationContext == null) {
                LogUtil.w$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "init refreshRate null context", null, 8);
                return;
            }
            Iterator it = ArrayIteratorKt.iterator(applicationContext.getDisplay().getSupportedModes());
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Display.Mode mode = (Display.Mode) it.next();
                AodFeatureOption.INSTANCE.getClass();
                if (AodFeatureOption.isLcdScreenAodModeSupport() && this.newLcdRefreshRate >= ((int) mode.getRefreshRate())) {
                    float refreshRate = mode.getRefreshRate();
                    this.newLcdRefreshRate = refreshRate;
                    this.refreshRateForVideoModeAod = refreshRate;
                } else if (AodFeatureOption.isLcdScreenAodModeSupport()) {
                    continue;
                } else if (AodFeatureOption.isRamlessLhbmVideoModeAodSupport()) {
                    if (((int) mode.getRefreshRate()) == 30) {
                        this.refreshRateForVideoModeAod = mode.getRefreshRate();
                        break;
                    } else if (((int) mode.getRefreshRate()) == 60) {
                        this.refreshRateForVideoModeAod = mode.getRefreshRate();
                    }
                } else if (((int) mode.getRefreshRate()) == 60) {
                    this.refreshRateForVideoModeAod = mode.getRefreshRate();
                    break;
                }
            }
            LogUtil.i$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "init refreshRateForNormalOrWorkshopAod:" + this.refreshRateForVideoModeAod + " refreshRateForPanoramicAod " + this.refreshRateForPanoramicAod, null, 8);
        }

        private final float getRefreshRate() {
            if (AODDisplayUtil.getInstance(this.context).isPanoramicPerformType()) {
                return this.refreshRateForPanoramicAod;
            }
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isVideoModeAodSupport()) {
                return this.refreshRateForVideoModeAod;
            }
            return 0.0f;
        }

        public final boolean getMDozing() {
            return this.mDozing;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            if (this.mDozing) {
                SmoothTransitionController.Companion.getClass();
                if (!SmoothTransitionController.isGoingToSleep) {
                    LogUtil.w$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "setRefreshRate, device inactive", null, 8);
                    return;
                }
            }
            float refreshRate = getRefreshRate();
            this.refreshRate = refreshRate;
            if (refreshRate <= 0.0f && !this.mDozing && OplusAODRefreshRateController.this.aodRefreshRateStatus == 1) {
                this.refreshRate = OplusAODRefreshRateController.this.getRefreshRateSet();
            }
            boolean z = this.mDozing;
            float f = this.refreshRate;
            boolean zBooleanValue = false;
            if (f > 0.0f || !z) {
                LogUtil.i$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "requestRefreshRate, priority:121, status:" + (z ? 1 : 0) + ", rate:" + f, null, 8);
                try {
                    objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(OplusDisplayModeManager.getInstance().requestRefreshRate(AFConstants.ACTION_DEVICE_RECONNECT, z ? 1 : 0, this.refreshRate, (Bundle) null)));
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.w$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, FileProvider$$ExternalSyntheticOutline0.m("requestRefreshRate error: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
                }
                if (objM10817constructorimpl instanceof Result.Failure) {
                    objM10817constructorimpl = null;
                }
                Boolean bool = (Boolean) objM10817constructorimpl;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    OplusAODRefreshRateController.this.aodRefreshRateStatus = z ? 1 : 0;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
            } else {
                LogUtil.i$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "requestRefreshRate not support !", null, 8);
            }
            if (!zBooleanValue) {
                LogUtil.i$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "setRefreshRate failed!", null, 8);
                return;
            }
            OplusAODRefreshRateController.this.refreshRateSet = this.refreshRate;
            LogUtil.i$default(LogUtil.TAG_AOD, OplusAODRefreshRateController.TAG, "setRefreshRate succeed!", null, 8);
        }

        public final void setMDozing(boolean z) {
            this.mDozing = z;
        }
    }

    public OplusAODRefreshRateController(Context context) {
        this.context = context;
        OplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1 oplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1 = new OplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1();
        oplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessLifeLifecycleObserver = oplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        this.oneHzAODEnableObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.aod.display.OplusAODRefreshRateController$oneHzAODEnableObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.handle1HzAODSwitchChange();
            }
        };
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(oplusAODRefreshRateController$wakefulnessLifeLifecycleObserver$1);
        this.requestRefreshRateRunnable = new RequestRefreshRateRunnable(false, context);
        DisplayStateListener displayStateListener = new DisplayStateListener();
        displayStateListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.oplusDisplayState = displayStateListener;
    }

    private final Object getAodLockInLTPO() {
        return this.aodLockInLTPO$delegate.getValue();
    }

    public static void handleForceSet(RequestRefreshRateRunnable requestRefreshRateRunnable, int i, String str) {
        AodThreadUtil.removeCallbacksInWorkThread(requestRefreshRateRunnable);
        requestRefreshRateRunnable.setMDozing(false);
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, CarZone$$ExternalSyntheticOutline0.m("requestRefreshRateIfNeeded dozing: false, reason:", str, ", state: ", Display.stateToString(i), ", forceSet: true"), null, 8);
        if (Intrinsics.areEqual(str, BIOMETRIC_AUTHENTICATED_OF_SMT)) {
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Handler.getMain().postDelayed(requestRefreshRateRunnable, 10L);
                return;
            } else {
                KeyguardThreadUtil.Companion.postOnMainThreadDelay(requestRefreshRateRunnable, 10L);
                return;
            }
        }
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            requestRefreshRateRunnable.run();
        } else {
            KeyguardThreadUtil.Companion.postOnMainThreadImmediately(requestRefreshRateRunnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enableLTPOAod(int r13) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.OplusAODRefreshRateController.enableLTPOAod(int):void");
    }

    public final ContentObserver getOneHzAODEnableObserver() {
        return this.oneHzAODEnableObserver;
    }

    public final float getRefreshRateSet() {
        return this.refreshRateSet;
    }

    public final void handle1HzAODSwitchChange() {
        int intForUser = Settings.Secure.getIntForUser(this.context.getContentResolver(), SETTINGS_KEY_1HZ_AOD_ENABLE, 0, 0);
        Integer numValueOf = Integer.valueOf(intForUser);
        this.oneHzAODEnable = intForUser == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODRefreshRateController-->".concat("handleOSFPSoundDisableSwitchChange, value= " + numValueOf));
        }
    }

    public final void registerDisplayStateListener() {
        AODDisplayUtil.getInstance(this.context).registerOplusDisplayStateListener(this.oplusDisplayState);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateRefreshRateIfNeeded(int r9, boolean r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.OplusAODRefreshRateController.updateRefreshRateIfNeeded(int, boolean, java.lang.String, boolean):boolean");
    }

    public final boolean updateRefreshRateIfNeeded(int i, boolean z, String str) {
        return updateRefreshRateIfNeeded(i, z, str, false);
    }
}
