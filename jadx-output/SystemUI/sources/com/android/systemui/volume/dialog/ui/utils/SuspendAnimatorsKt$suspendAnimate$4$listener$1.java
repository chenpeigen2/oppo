package com.android.systemui.volume.dialog.ui.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$4$listener$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ CancellableContinuationImpl $continuation;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SuspendAnimatorsKt$suspendAnimate$4$listener$1(CancellableContinuationImpl cancellableContinuationImpl, int i) {
        this.$r8$classId = i;
        this.$continuation = cancellableContinuationImpl;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
                break;
            default:
                SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
                break;
            default:
                SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
                break;
        }
    }
}
