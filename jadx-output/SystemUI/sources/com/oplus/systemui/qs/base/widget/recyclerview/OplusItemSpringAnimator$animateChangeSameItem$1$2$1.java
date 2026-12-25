package com.oplus.systemui.qs.base.widget.recyclerview;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder;
import com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusItemSpringAnimator$animateChangeSameItem$1$2$1 extends OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper {
    public /* synthetic */ boolean $isSameHolder;
    public /* synthetic */ RecyclerView.ViewHolder $newHolder;
    public /* synthetic */ RecyclerView.ViewHolder $oldHolder;
    public /* synthetic */ OplusItemSpringAnimationHolder $this_apply;
    public /* synthetic */ View $view;
    public /* synthetic */ OplusItemSpringAnimator this$0;

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationEnd(boolean z) {
        RecyclerView.ViewHolder viewHolder;
        RecyclerView.ViewHolder viewHolder2 = this.$newHolder;
        OplusItemSpringAnimator oplusItemSpringAnimator = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("animateChangeImpl:newViewAnimation onAnimationEnd isCancel: ", "OplusItemSpringAnimator-->", "SystemUi--QuickSettings", z);
        }
        KeyEvent.Callback callback = this.$view;
        if (callback instanceof OplusItemSpringAnimator.ItemAnimationListener) {
            ((OplusItemSpringAnimator.ItemAnimationListener) callback).getClass();
        }
        this.$this_apply.removeListener();
        OplusItemSpringAnimationHolder.Companion.clearSpringAnimationHolder(this.$view);
        this.$view.setAlpha(1.0f);
        this.$view.setTranslationX(0.0f);
        this.$view.setTranslationY(0.0f);
        if (!this.$isSameHolder && (viewHolder = this.$oldHolder) != null) {
            oplusItemSpringAnimator.dispatchAnimationFinished(viewHolder);
        }
        oplusItemSpringAnimator.dispatchAnimationFinished(viewHolder2);
        oplusItemSpringAnimator.changeAnimations.remove(viewHolder2);
        oplusItemSpringAnimator.dispatchFinishedWhenDone();
    }

    @Override // com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimationHolder.OplusSpringAnimationListenerWrapper
    public final void onAnimationStart() {
        RecyclerView.ViewHolder viewHolder;
        if (!this.$isSameHolder && (viewHolder = this.$oldHolder) != null) {
            viewHolder.itemView.setAlpha(0.0f);
        }
        this.$view.setAlpha(1.0f);
        KeyEvent.Callback callback = this.$view;
        if (callback instanceof OplusItemSpringAnimator.ItemAnimationListener) {
            ((OplusItemSpringAnimator.ItemAnimationListener) callback).getClass();
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateChangeImpl: newViewAnimation onAnimationStart ");
        }
    }
}
