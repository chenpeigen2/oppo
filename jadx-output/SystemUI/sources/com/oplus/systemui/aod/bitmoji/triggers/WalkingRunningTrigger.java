package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import com.android.internal.util.IndentingPrintWriter;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WalkingRunningTrigger extends DelayTrigger implements OplusBitmojiStepsManager.StepsChangeCallBack {
    public static final Companion Companion = new Companion();
    private static final String MDM_LABEL = "in_motion";
    public static final String TRIGGER_ID = "in_motion";
    public int mSteps;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WalkingRunningTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        OplusBitmojiStepsManager companion = OplusBitmojiStepsManager.Companion.getInstance();
        if (companion != null) {
            companion.registerCallback(this);
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dumpDetail(indentingPrintWriter, strArr);
        OplusBitmojiStepsManager companion = OplusBitmojiStepsManager.Companion.getInstance();
        indentingPrintWriter.println("mSteps=" + (companion != null ? Integer.valueOf(companion.getSteps()) : null));
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"in_motion"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return "in_motion";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return "in_motion";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 3;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public String getTriggerId() {
        return "in_motion";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.DelayTrigger
    public final boolean isActiveInner() {
        return this.mSteps > 5000;
    }

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiStepsManager.StepsChangeCallBack
    public final void onStepsChange(int i) {
        this.mSteps = i;
        if (i >= 5000) {
            onTriggerChanged("in_motion", true);
        } else {
            onTriggerChanged("in_motion", false);
        }
    }
}
