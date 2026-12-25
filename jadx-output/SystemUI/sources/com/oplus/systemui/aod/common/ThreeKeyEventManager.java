package com.oplus.systemui.aod.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateListener;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeKeyEventManager implements ThreeKeyStateObserver {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ThreeKeyEventManager";
    private static ThreeKeyEventManager instance;
    private final Context context;
    private final Runnable mHideThreeKeyRunnable;
    private final Runnable mShowThreeKeyRunnable;
    private AodThreekeyLayout mView;
    public boolean showThreeKey;
    private final AtomicInteger mThreeKeyState = new AtomicInteger(-1);
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ThreeKeyEventManager getInstance(Context context) {
            if (ThreeKeyEventManager.instance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(ThreeKeyEventManager.class)) {
                    if (ThreeKeyEventManager.instance == null) {
                        ThreeKeyEventManager.instance = new ThreeKeyEventManager(context);
                    }
                }
            }
            ThreeKeyEventManager threeKeyEventManager = ThreeKeyEventManager.instance;
            threeKeyEventManager.getClass();
            return threeKeyEventManager;
        }
    }

    public ThreeKeyEventManager(Context context) {
        this.context = context;
        ThreeKeyEventManager$mHideThreeKeyRunnable$1 threeKeyEventManager$mHideThreeKeyRunnable$1 = new ThreeKeyEventManager$mHideThreeKeyRunnable$1(1);
        threeKeyEventManager$mHideThreeKeyRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShowThreeKeyRunnable = threeKeyEventManager$mHideThreeKeyRunnable$1;
        ThreeKeyEventManager$mHideThreeKeyRunnable$1 threeKeyEventManager$mHideThreeKeyRunnable$12 = new ThreeKeyEventManager$mHideThreeKeyRunnable$1(0);
        threeKeyEventManager$mHideThreeKeyRunnable$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHideThreeKeyRunnable = threeKeyEventManager$mHideThreeKeyRunnable$12;
    }

    public final Context getContext() {
        return this.context;
    }

    public final void release() {
        this.mHandler.removeCallbacks(this.mShowThreeKeyRunnable);
        this.mHandler.removeCallbacks(this.mHideThreeKeyRunnable);
        ThreeKeyStateListener.getInstance().removeObserver(this.context, this);
        AodThreekeyLayout aodThreekeyLayout = this.mView;
        if (aodThreekeyLayout != null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodThreekeyLayout", "release");
            }
            aodThreekeyLayout.mAodData.setAodThreekeyIsInShow(false);
        }
        this.mView = null;
        if (AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            return;
        }
        this.showThreeKey = false;
    }

    public final void setup(AodThreekeyLayout aodThreekeyLayout) {
        if (aodThreekeyLayout == null) {
            return;
        }
        this.mView = aodThreekeyLayout;
        this.mThreeKeyState.getAndSet(ThreeKeyStateListener.getInstance().getThreeKeyMode());
        ThreeKeyStateListener.getInstance().addObserver(this.context, this);
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setup showThreeKey: ", this.showThreeKey), null, 8);
        if (this.showThreeKey) {
            this.mHandler.removeCallbacks(this.mShowThreeKeyRunnable);
            this.mHandler.post(this.mShowThreeKeyRunnable);
            this.showThreeKey = false;
        }
    }

    @Override // com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver
    public final void stateChange(int i) {
        int andSet = this.mThreeKeyState.getAndSet(i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("stateChange: old= ", andSet, i, ", new= ", "ThreeKeyEventManager-->"));
        }
        this.mHandler.removeCallbacks(this.mShowThreeKeyRunnable);
        if (AodManager.getInstance(this.context).mCurrentNearState) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "ThreeKeyEventManager-->prevent mode is active, do nothing");
                return;
            }
            return;
        }
        if (AODDisplayUtil.getInstance(this.context).isPanoramicProcessType() && AodData.getInstance(this.context).mAodIsInShow) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "ThreeKeyEventManager-->panoramic aod is showing, do nothing");
                return;
            }
            return;
        }
        if (i == 5) {
            this.mHandler.removeCallbacks(this.mHideThreeKeyRunnable);
            this.mHandler.post(this.mHideThreeKeyRunnable);
        } else if (andSet == 5) {
            this.showThreeKey = SmoothTransitionController.Companion.getInstance(this.context).isClassicAod() || ZenAodUtils.isInZenMode(this.context);
        } else {
            this.mHandler.post(this.mShowThreeKeyRunnable);
        }
    }
}
