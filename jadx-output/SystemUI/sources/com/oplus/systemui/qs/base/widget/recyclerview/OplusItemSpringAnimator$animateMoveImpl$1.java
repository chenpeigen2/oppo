package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusItemSpringAnimator$animateMoveImpl$1 extends OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper {
    public /* synthetic */ int $deltaX;
    public /* synthetic */ int $deltaY;
    public /* synthetic */ RecyclerView.ViewHolder $holder;
    public /* synthetic */ boolean $moveInScreen;
    public /* synthetic */ boolean $moveOutScreen;
    public /* synthetic */ OplusItemSpringAnimationHolder $springAnimationHolder;
    public /* synthetic */ View $view;
    public /* synthetic */ OplusItemSpringAnimator this$0;

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationEnd(boolean z) {
        OplusItemSpringAnimator oplusItemSpringAnimator = this.this$0;
        RecyclerView.ViewHolder viewHolder = this.$holder;
        if (this.$moveOutScreen || z) {
            this.$view.setAlpha(1.0f);
            this.$view.setScaleX(1.0f);
            this.$view.setScaleY(1.0f);
            if (this.$deltaX != 0) {
                this.$view.setTranslationX(0.0f);
            }
            if (this.$deltaY != 0) {
                this.$view.setTranslationY(0.0f);
            }
        }
        if (this.$moveInScreen) {
            this.$view.setAlpha(1.0f);
            this.$view.setScaleX(1.0f);
            this.$view.setScaleY(1.0f);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateMoveImpl: onAnimationEnd ," + viewHolder + " ,isCancel: " + z));
        }
        this.$springAnimationHolder.removeListener();
        OplusItemSpringAnimationHolder.Companion.clearSpringAnimationHolder(this.$view);
        oplusItemSpringAnimator.dispatchAnimationFinished(viewHolder);
        oplusItemSpringAnimator.moveAnimations.remove(viewHolder);
        oplusItemSpringAnimator.dispatchFinishedWhenDone();
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationStart() {
        RecyclerView.ViewHolder viewHolder = this.$holder;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateMoveImpl: onAnimationStart ," + viewHolder));
        }
        if (this.$moveInScreen) {
            if (this.$deltaX != 0) {
                this.$view.setTranslationX(0.0f);
            }
            if (this.$deltaY != 0) {
                this.$view.setTranslationY(0.0f);
            }
            this.$view.setAlpha(0.0f);
            this.$view.setScaleX(0.0f);
            this.$view.setScaleY(0.0f);
        }
    }
}
