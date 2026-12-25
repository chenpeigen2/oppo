package com.oplus.systemui.qs.slider;

import android.graphics.Rect;
import com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ OplusQsSliderDetailAnimationManager.AnimationViews $animaViews$inlined;
    public /* synthetic */ Float $endRadius$inlined;
    public /* synthetic */ Rect $fromRect$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect $targetRect$inlined;
    public /* synthetic */ OplusQsSliderDetailAnimationManager this$0;

    public /* synthetic */ OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusQsSliderDetailAnimationManager.access$setAnimationViewsEndState(this.this$0, this.$animaViews$inlined, this.$targetRect$inlined, this.$fromRect$inlined, this.$endRadius$inlined);
                break;
            default:
                OplusQsSliderDetailAnimationManager.access$setAnimationViewsEndState(this.this$0, this.$animaViews$inlined, this.$targetRect$inlined, this.$fromRect$inlined, this.$endRadius$inlined);
                ViewDialogAnimationManager.AnimationCallBack animationCallBack = this.this$0.getAnimationCallBack();
                if (animationCallBack != null) {
                    animationCallBack.onAnimationStart(this.this$0.isLaunching);
                    break;
                }
                break;
        }
    }
}
