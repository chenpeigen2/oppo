package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.content.Context;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.MusicTrigger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class DelayTrigger extends CategoryTrigger {
    public static final int SYS_DELAY_TIME = SystemProperties.getInt("sys.aod.bitmoji.delaytime", 600000);
    public KeyguardUpdateMonitorCallback mCallback;
    public long mInActiveTime;
    public boolean mIsDelayed;
    public final DelayTrigger$$ExternalSyntheticLambda0 mResetAndShow;
    public boolean mTriggerActive;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class TriggerUpdateMonitorCallback extends KeyguardUpdateMonitorCallback {
        public TriggerUpdateMonitorCallback() {
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedGoingToSleep(int i) {
            DelayTrigger delayTrigger = DelayTrigger.this;
            if (delayTrigger.getHandler() != null) {
                delayTrigger.getHandler().post(delayTrigger.mResetAndShow);
            } else {
                Log.e(delayTrigger.mTag, "onStartedGoingToSleep: handler is null");
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            DelayTrigger delayTrigger = DelayTrigger.this;
            if (delayTrigger.getHandler() != null) {
                delayTrigger.getHandler().removeCallbacks(delayTrigger.mResetAndShow);
            } else {
                Log.e(delayTrigger.mTag, "onStartedWakingUp: handler is null");
            }
        }
    }

    public DelayTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        DelayTrigger$$ExternalSyntheticLambda0 delayTrigger$$ExternalSyntheticLambda0 = new DelayTrigger$$ExternalSyntheticLambda0();
        delayTrigger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetAndShow = delayTrigger$$ExternalSyntheticLambda0;
        this.mInActiveTime = -1L;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        StringBuilder sb = new StringBuilder("enableDelay=");
        sb.append(!(this instanceof MusicTrigger));
        indentingPrintWriter.println(sb.toString());
        indentingPrintWriter.println("isDelayed=" + this.mIsDelayed);
        indentingPrintWriter.println("inActiveTime=" + this.mInActiveTime);
    }

    public abstract String getTriggerId();

    public KeyguardUpdateMonitorCallback getUpdateMonitorCallback() {
        if (this.mCallback == null) {
            this.mCallback = new TriggerUpdateMonitorCallback();
        }
        return this.mCallback;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void init() {
        if (this instanceof MusicTrigger) {
            return;
        }
        getKeyguardUpdateMonitor().registerCallback(getUpdateMonitorCallback());
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        if (!(this instanceof MusicTrigger) && this.mIsDelayed) {
            if (SystemClock.elapsedRealtime() - this.mStartTime < Trigger.IMAGE_PER_TIME * Trigger.IMAGES_PER_SET) {
                return true;
            }
            Log.w(this.mTag, "isActive: delay flag is still true but duration is exceed.");
        }
        return isActiveInner();
    }

    public abstract boolean isActiveInner();

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void onCompleted() {
        this.mIsDelayed = false;
    }

    public final void onTriggerChanged(String str, boolean z) {
        if (this.mTriggerActive != z) {
            this.mTriggerActive = z;
            if (!z) {
                if (this.mIsDelayed) {
                    Log.i(this.mTag, "we are in delay progress, block it!");
                    return;
                } else {
                    this.mInActiveTime = SystemClock.elapsedRealtime();
                    this.mIsDelayed = false;
                }
            }
            this.mBitmojiManager.onTriggerChanged(str, z);
        }
    }

    public final void reset$1() {
        if (this.mInActiveTime != -1) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, this.mTag, "reset(false)");
            }
            this.mInActiveTime = -1L;
        }
        if (!isActiveInner()) {
            this.mTriggerActive = false;
        }
        this.mIsDelayed = false;
    }
}
