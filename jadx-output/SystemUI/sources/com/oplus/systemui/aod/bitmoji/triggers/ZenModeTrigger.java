package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.util.IndentingPrintWriter;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout$3$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenModeTrigger extends DelayTrigger {
    private static final String MDM_LABEL = "zenmode";
    private static final String OP_ZEN_MODE_STATUS = "op_breath_mode_status";
    public static final String TRIGGER_ID = "zen";
    public boolean isInZendMode;
    public long mEndZenModeTime;
    private final ZenModeObserver mObserver;
    public long mStartZenModeTime;
    public long mUsedZenModeTime;
    public static final Companion Companion = new Companion();
    public static final Uri URI_ZEN_MODE = Settings.Secure.getUriFor("op_breath_mode_status");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ZenModeObserver extends ContentObserver {
        public ZenModeObserver(Handler handler) {
            super(handler);
            onChange(true);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            ZenModeTrigger zenModeTrigger = ZenModeTrigger.this;
            Companion companion = ZenModeTrigger.Companion;
            boolean z2 = Settings.Secure.getInt(zenModeTrigger.mContext.getContentResolver(), "op_breath_mode_status", 0) == 1;
            String str = ZenModeTrigger.this.mTag;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                AodClockLayout$3$$ExternalSyntheticOutline0.m("ZenMode change : ", "SystemUi--Aod", Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR), z2);
            }
            ZenModeTrigger zenModeTrigger2 = ZenModeTrigger.this;
            if (zenModeTrigger2.isInZendMode != z2) {
                zenModeTrigger2.isInZendMode = z2;
                if (z2) {
                    zenModeTrigger2.mStartZenModeTime = System.currentTimeMillis();
                } else {
                    zenModeTrigger2.mEndZenModeTime = System.currentTimeMillis();
                    ZenModeTrigger zenModeTrigger3 = ZenModeTrigger.this;
                    zenModeTrigger3.mUsedZenModeTime = zenModeTrigger3.mEndZenModeTime - zenModeTrigger3.mStartZenModeTime;
                }
                ZenModeTrigger zenModeTrigger4 = ZenModeTrigger.this;
                zenModeTrigger4.onTriggerChanged(ZenModeTrigger.TRIGGER_ID, zenModeTrigger4.isInZendMode);
            }
        }
    }

    public ZenModeTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        this.mObserver = new ZenModeObserver(oplusBitmojiManager.getHandler());
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        indentingPrintWriter.println("mIsInZenMode=" + this.isInZendMode);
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
        return 3;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return TRIGGER_ID;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        super.init();
        this.mContext.getContentResolver().registerContentObserver(URI_ZEN_MODE, false, this.mObserver);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        if (this.isInZendMode) {
            return true;
        }
        return this.mUsedZenModeTime < 1200000 ? System.currentTimeMillis() - this.mEndZenModeTime <= 1800000 : System.currentTimeMillis() - this.mEndZenModeTime <= 3600000;
    }
}
