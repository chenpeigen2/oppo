package com.oplus.systemui.qs.media;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.animation.TransitionAnimator;
import com.oplus.systemui.media.qsdetail.OplusMediaOutputEndController;
import com.oplus.systemui.media.qsdetail.OplusMediaOutputStartController;
import com.oplus.systemui.qs.base.widget.OplusQSPageIndicator;
import com.oplus.systemui.qs.media.OplusQsMediaDetailPanelDialog;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaDetailPanelDialog$showMediaOutputDialog$animationCallback$1 implements DetailAnimationManager.AnimationCallBack {
    public /* synthetic */ OplusQsMediaDetailPanelDialog this$0;

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public final TransitionAnimator.Controller createEndController(Pair pair, Triple triple, boolean z) {
        if (z) {
            return new OplusMediaOutputEndController((View) triple.getFirst(), (Function0) triple.getThird(), true, ((Number) triple.getSecond()).intValue());
        }
        return null;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager.AnimationCallBack
    public final TransitionAnimator.Controller createStartController(Pair pair, Triple triple, boolean z) {
        View view = (View) pair.getFirst();
        if (!z || view == null) {
            return null;
        }
        OplusQSPageIndicator oplusQSPageIndicator = this.this$0.mediaPageIndicator;
        return new OplusMediaOutputStartController(view, oplusQSPageIndicator == null ? null : oplusQSPageIndicator, (Function0) triple.getThird(), true, ((Number) triple.getSecond()).intValue());
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationEnd(boolean z, boolean z2) {
        OplusQsMediaDetailPanelDialog oplusQsMediaDetailPanelDialog = this.this$0;
        ConstraintLayout constraintLayout = oplusQsMediaDetailPanelDialog.frameLayout;
        if (constraintLayout == null) {
            constraintLayout = null;
        }
        constraintLayout.suppressLayout(false);
        ConstraintLayout constraintLayout2 = oplusQsMediaDetailPanelDialog.frameContainerLayout;
        (constraintLayout2 != null ? constraintLayout2 : null).suppressLayout(false);
        OplusQsMediaDetailPanelDialog.Callback callback = oplusQsMediaDetailPanelDialog.callback;
        if (callback != null) {
            OplusNotificationLogger.logMediaPanel(OplusQsMediaDialogController.TAG, "OplusQsMediaDialogController::onShowMediaOutputEnd");
            ((OplusQsMediaDialogController$createQsMediaDialog$1) callback).this$0.mediaOutputDetailAdapter.setMediaDetailToMediaOutputAnimating(false);
        }
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationStart(boolean z) {
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager.AnimationCallBack
    public final void onAnimationUpdate(float f) {
    }
}
