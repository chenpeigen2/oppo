package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager;
import com.oplus.systemui.aod.bitmoji.triggers.WorkdayTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import com.oplus.systemui.aod.bitmoji.util.BitmojiAodUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WorkdayTrigger extends CategoryTrigger implements OplusBitmojiStepsManager.StepsChangeCallBack {
    public static final Companion Companion = new Companion();
    private static final String MDM_LABEL = "workday";
    public static final String TRIGGER_ID = "workday";
    private final KeyguardUpdateMonitorCallback mCallback;
    public boolean mInWorkDayTime;
    public int mSteps;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WorkdayTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        this.mCallback = new KeyguardUpdateMonitorCallback() { // from class: com.oplus.systemui.aod.bitmoji.triggers.WorkdayTrigger$mCallback$1
            @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
            public final void onTimeChanged() {
                WorkdayTrigger workdayTrigger = this.this$0;
                WorkdayTrigger.Companion companion = WorkdayTrigger.Companion;
                workdayTrigger.getClass();
                boolean z = BitmojiAodUtils.INSTANCE.isWorkDay() && BitmojiAodUtils.isInTime(9, 17);
                WorkdayTrigger workdayTrigger2 = this.this$0;
                if (workdayTrigger2.mInWorkDayTime != z) {
                    workdayTrigger2.mInWorkDayTime = z;
                    workdayTrigger2.changeTrigger(WorkdayTrigger.TRIGGER_ID, workdayTrigger2.isActive());
                }
            }
        };
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        OplusBitmojiStepsManager companion = OplusBitmojiStepsManager.Companion.getInstance();
        Integer numValueOf = companion != null ? Integer.valueOf(companion.getSteps()) : null;
        indentingPrintWriter.println("mSteps=" + numValueOf + " , isWorkDay : " + BitmojiAodUtils.INSTANCE.isWorkDay() + " , isInTime : " + BitmojiAodUtils.isInTime(9, 17));
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"workday"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "workday";
    }

    public final KeyguardUpdateMonitorCallback getMCallback() {
        return this.mCallback;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "workday";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        OplusBitmojiManager oplusBitmojiManager = this.mBitmojiManager;
        if (oplusBitmojiManager == null || (keyguardUpdateMonitor = oplusBitmojiManager.getKeyguardUpdateMonitor()) == null) {
            return;
        }
        keyguardUpdateMonitor.registerCallback(this.mCallback);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        return this.mSteps < 1000 && BitmojiAodUtils.INSTANCE.isWorkDay() && BitmojiAodUtils.isInTime(9, 17);
    }

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.StepsChangeCallBack
    public final void onStepsChange(int i) {
        this.mSteps = i;
        changeTrigger("workday", isActive());
    }
}
