package com.oplus.flashback.manager.panel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.performLongClick(this.f$1);
                break;
            default:
                FlashViewsWindowManager flashViewsWindowManager = this.f$0;
                int i = this.f$1;
                if (flashViewsWindowManager.mIsExpand && i > 0) {
                    flashViewsWindowManager.collapsePanelView();
                    break;
                }
                break;
        }
    }
}
