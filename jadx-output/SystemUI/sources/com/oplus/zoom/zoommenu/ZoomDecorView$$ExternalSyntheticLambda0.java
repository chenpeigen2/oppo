package com.oplus.zoom.zoommenu;

import com.oplus.zoom.zoommenu.ZoomDecorAnimationHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomDecorView$$ExternalSyntheticLambda0 implements ZoomDecorAnimationHelper.AnimationUpdater {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomDecorView f$0;

    public /* synthetic */ ZoomDecorView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.zoom.zoommenu.ZoomDecorAnimationHelper.AnimationUpdater
    public final void onAnimationUpdate() {
        int i = this.$r8$classId;
        ZoomDecorView zoomDecorView = this.f$0;
        switch (i) {
            case 0:
                zoomDecorView.lambda$updateHandleBackgroundWithAnim$3();
                break;
            case 1:
                zoomDecorView.lambda$updateScaleBoundWithAnim$1();
                break;
            case 2:
                zoomDecorView.lambda$updateZoomTipWithAnim$2();
                break;
            default:
                zoomDecorView.lambda$updateThreeButtonWithAnim$0();
                break;
        }
    }
}
