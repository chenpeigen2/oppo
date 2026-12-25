package com.oplus.systemui.viewdialog.ui.viewmodel;

import com.android.systemui.animation.TransitionAnimator;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import kotlin.Pair;
import kotlin.Triple;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewDialogContentViewModel$animationManager$1 implements DetailAnimationManager.AnimationCallBack {
    public /* synthetic */ ViewDialogContentViewModel this$0;

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public final TransitionAnimator.Controller createEndController(Pair pair, Triple triple, boolean z) {
        ViewDialogAdapter viewDialogAdapter = this.this$0.adapter;
        DetailAnimationManager.AnimationCallBack animationCallBack = viewDialogAdapter instanceof DetailAnimationManager.AnimationCallBack ? (DetailAnimationManager.AnimationCallBack) viewDialogAdapter : null;
        if (animationCallBack != null) {
            return animationCallBack.createEndController(pair, triple, z);
        }
        return null;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public final TransitionAnimator.Controller createStartController(Pair pair, Triple triple, boolean z) {
        ViewDialogAdapter viewDialogAdapter = this.this$0.adapter;
        DetailAnimationManager.AnimationCallBack animationCallBack = viewDialogAdapter instanceof DetailAnimationManager.AnimationCallBack ? (DetailAnimationManager.AnimationCallBack) viewDialogAdapter : null;
        if (animationCallBack != null) {
            return animationCallBack.createStartController(pair, triple, z);
        }
        return null;
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationEnd(boolean z, boolean z2) {
        ViewDialogContentViewModel viewDialogContentViewModel = this.this$0;
        ViewDialogContentViewModel.access$onDialogAnimationEnd(viewDialogContentViewModel, z, z2);
        viewDialogContentViewModel.adapter.onAnimationEnd(z, z2);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationStart(boolean z) {
        ViewDialogContentViewModel viewDialogContentViewModel = this.this$0;
        ViewDialogContentViewModel.access$onDialogAnimationStart(viewDialogContentViewModel, z);
        viewDialogContentViewModel.adapter.onAnimationStart(z);
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationUpdate(float f) {
        this.this$0.setBehindViewAlpha(f);
    }
}
