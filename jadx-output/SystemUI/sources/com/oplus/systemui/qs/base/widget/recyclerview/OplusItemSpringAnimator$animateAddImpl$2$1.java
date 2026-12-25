package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusItemSpringAnimator$animateAddImpl$2$1 extends OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper {
    public /* synthetic */ RecyclerView.ViewHolder $holder;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusItemSpringAnimationHolder $this_apply;
    public /* synthetic */ View $view;
    public /* synthetic */ OplusItemSpringAnimator this$0;

    public /* synthetic */ OplusItemSpringAnimator$animateAddImpl$2$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationStart$com$oplus$systemui$qs$base$widget$recyclerview$OplusItemSpringAnimator$startTranslationForOldHolder$1() {
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationEnd(boolean z) {
        switch (this.$r8$classId) {
            case 0:
                RecyclerView.ViewHolder viewHolder = this.$holder;
                OplusItemSpringAnimator oplusItemSpringAnimator = this.this$0;
                KeyEvent.Callback callback = this.$view;
                if (callback instanceof OplusItemSpringAnimator.ItemAnimationListener) {
                    ((OplusItemSpringAnimator.ItemAnimationListener) callback).getClass();
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("animateAddImpl: onAnimationEnd isCancel: ", "OplusItemSpringAnimator-->", "SystemUi--QuickSettings", z);
                }
                this.$view.setAlpha(1.0f);
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                this.$this_apply.removeListener();
                OplusItemSpringAnimationHolder.Companion.clearSpringAnimationHolder(this.$view);
                oplusItemSpringAnimator.dispatchAnimationFinished(viewHolder);
                oplusItemSpringAnimator.addAnimations.remove(viewHolder);
                oplusItemSpringAnimator.dispatchFinishedWhenDone();
                break;
            case 1:
                OplusItemSpringAnimator oplusItemSpringAnimator2 = this.this$0;
                RecyclerView.ViewHolder viewHolder2 = this.$holder;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateRemoveImpl: onAnimationEnd ," + viewHolder2 + " ,isCancel: " + z));
                }
                this.$this_apply.removeListener();
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                OplusItemSpringAnimationHolder.Companion.clearSpringAnimationHolder(this.$view);
                oplusItemSpringAnimator2.dispatchAnimationFinished(viewHolder2);
                oplusItemSpringAnimator2.removeAnimations.remove(viewHolder2);
                oplusItemSpringAnimator2.dispatchFinishedWhenDone();
                break;
            default:
                this.$view.setTranslationX(0.0f);
                this.$view.setTranslationY(0.0f);
                this.$this_apply.removeListener();
                OplusItemSpringAnimationHolder.Companion.clearSpringAnimationHolder(this.$view);
                OplusItemSpringAnimator oplusItemSpringAnimator3 = this.this$0;
                oplusItemSpringAnimator3.moveAnimations.remove(this.$holder);
                oplusItemSpringAnimator3.dispatchFinishedWhenDone();
                break;
        }
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationStart() {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateAddImpl: onAnimationStart ");
                }
                KeyEvent.Callback callback = this.$view;
                if (callback instanceof OplusItemSpringAnimator.ItemAnimationListener) {
                    DeformationFrameLayout deformationFrameLayout = (DeformationFrameLayout) ((OplusItemSpringAnimator.ItemAnimationListener) callback);
                    LogUtil.i$default(LogUtil.TAG_QS, "DeformationFrameLayout", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("[onAddAnimationStart], isEditMode=", ", isImmersiveOperation=", deformationFrameLayout.isEditMode, deformationFrameLayout.isImmersiveOperation), null, 8);
                    deformationFrameLayout.onRemoveIconShowStatusChange(deformationFrameLayout.isEditMode && !deformationFrameLayout.isImmersiveOperation);
                    break;
                }
                break;
            case 1:
                RecyclerView.ViewHolder viewHolder = this.$holder;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateRemoveImpl: onAnimationStart ," + viewHolder));
                    break;
                }
                break;
        }
    }
}
