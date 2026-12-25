package com.android.systemui.animation;

import android.util.Log;
import android.view.SurfaceControl;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ActivityTransitionAnimator$AnimationDelegateInternal$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return (TransitionAnimator.State) obj;
            case 1:
                ((ActivityTransitionAnimator.AnimationDelegateInternal) obj).removeTimeouts();
                return Unit.INSTANCE;
            default:
                AnimatedSurface animatedSurface = (AnimatedSurface) obj;
                try {
                    SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                    try {
                        transaction.reparent(animatedSurface.leash, null);
                        transaction.apply(false);
                        CloseableKt.closeFinally(transaction, null);
                    } finally {
                    }
                } catch (IllegalStateException unused) {
                    Log.e("ActivityTransitionAnimator", "Failed to clean up transition leash: already released");
                }
                return Unit.INSTANCE;
        }
    }
}
