package com.oplus.systemui.separate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsCenterModeSelectDialogController$changeQsMode$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $separateMode;
    public /* synthetic */ QsCenterModeSelectDialogController this$0;

    public /* synthetic */ QsCenterModeSelectDialogController$changeQsMode$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                QsCenterModeSelectDialogController qsCenterModeSelectDialogController = this.this$0;
                qsCenterModeSelectDialogController.isModeChange = true;
                if (((Boolean) qsCenterModeSelectDialogController.isShadeCollapsed.getValue()).booleanValue()) {
                    this.this$0.setSeparateModeBySettings(this.$separateMode);
                    this.this$0.isModeChange = false;
                    break;
                }
                break;
            case 1:
                this.this$0.shadeCollapsedStateChange(this.$separateMode);
                break;
            case 2:
                this.this$0.updateShadeExpand(this.$separateMode);
                break;
            default:
                this.this$0.separateModeChange(this.$separateMode);
                break;
        }
    }
}
