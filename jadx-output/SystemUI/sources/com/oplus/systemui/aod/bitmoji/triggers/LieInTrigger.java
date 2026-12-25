package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import com.oplus.systemui.aod.bitmoji.util.BitmojiAodUtils;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LieInTrigger extends CategoryTrigger {
    public static final Companion Companion = new Companion();
    private static final String MDM_LABEL = "LieIn Trigger";
    public static final String TRIGGER_ID = "relax";
    public boolean mInLieInTime;
    public boolean mIsLocked;
    public long mLockTime;
    private final ZenModeObserver mObserver;
    private final KeyguardUpdateMonitorCallback mUpdateCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ZenModeObserver extends ContentObserver {
        public boolean mIsZenModeOn;

        public ZenModeObserver(Handler handler) {
            super(handler);
            onChange(true);
        }

        public final boolean getMIsZenModeOn() {
            return this.mIsZenModeOn;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            LieInTrigger lieInTrigger = LieInTrigger.this;
            Companion companion = LieInTrigger.Companion;
            boolean z2 = Settings.Global.getInt(lieInTrigger.mContext.getContentResolver(), OplusNoDisturbListener.ZEN_MODE_SETTING, 0) > 0;
            String str = LieInTrigger.this.mTag;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                AodClockLayout$3$$ExternalSyntheticOutline0.m("ZEN_MODE change: ", "SystemUi--Aod", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), z2);
            }
            if (this.mIsZenModeOn != z2) {
                this.mIsZenModeOn = z2;
            }
            LieInTrigger lieInTrigger2 = LieInTrigger.this;
            lieInTrigger2.changeTrigger(LieInTrigger.TRIGGER_ID, lieInTrigger2.isActive());
        }

        public final void setMIsZenModeOn(boolean z) {
            this.mIsZenModeOn = z;
        }
    }

    public LieInTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        LieInTrigger$mUpdateCallback$1 lieInTrigger$mUpdateCallback$1 = new LieInTrigger$mUpdateCallback$1();
        lieInTrigger$mUpdateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = lieInTrigger$mUpdateCallback$1;
        this.mObserver = new ZenModeObserver(oplusBitmojiManager.getHandler());
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        indentingPrintWriter.println("isWeekend : " + (!BitmojiAodUtils.INSTANCE.isWorkDay()) + " , isInTime : " + BitmojiAodUtils.isInTime(8, 11));
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{TRIGGER_ID};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return TRIGGER_ID;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return MDM_LABEL;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        getKeyguardUpdateMonitor().registerCallback(this.mUpdateCallback);
        ZenModeObserver zenModeObserver = this.mObserver;
        if (zenModeObserver != null) {
            this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor(OplusNoDisturbListener.ZEN_MODE_SETTING), false, zenModeObserver);
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        if (BitmojiAodUtils.INSTANCE.isWorkDay() || !BitmojiAodUtils.isInTime(8, 11)) {
            return false;
        }
        if (this.mIsLocked && System.currentTimeMillis() - this.mLockTime >= 1800000) {
            return true;
        }
        ZenModeObserver zenModeObserver = this.mObserver;
        return zenModeObserver != null && zenModeObserver.getMIsZenModeOn();
    }
}
