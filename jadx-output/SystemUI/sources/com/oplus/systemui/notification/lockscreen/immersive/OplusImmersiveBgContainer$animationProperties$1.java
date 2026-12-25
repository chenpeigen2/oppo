package com.oplus.systemui.notification.lockscreen.immersive;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Property;
import android.view.View;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusImmersiveBgContainer$animationProperties$1 extends AnimationProperties {
    public /* synthetic */ OplusImmersiveBgContainer this$0;

    @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
    public AnimationFilter getAnimationFilter() {
        return this.this$0.animationFilter;
    }

    @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
    public final AnimatorListenerAdapter getAnimationFinishListener(Property property) {
        final OplusImmersiveBgContainer oplusImmersiveBgContainer = this.this$0;
        return new AnimatorListenerAdapter() { // from class: com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveBgContainer$animationProperties$1$getAnimationFinishListener$1
            public boolean mWasCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mWasCancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                oplusImmersiveBgContainer.animatorSet.remove(animator);
                if (!oplusImmersiveBgContainer.animatorSet.isEmpty() || this.mWasCancelled) {
                    return;
                }
                oplusImmersiveBgContainer.onAnimationFinished();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.mWasCancelled = false;
                oplusImmersiveBgContainer.animatorSet.add(animator);
            }
        };
    }

    @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
    public final boolean wasAdded(View view) {
        ImmersiveBgEntry showingEntry = this.this$0.ambientState.getShowingEntry();
        return Intrinsics.areEqual(showingEntry != null ? showingEntry.getView() : null, view);
    }
}
