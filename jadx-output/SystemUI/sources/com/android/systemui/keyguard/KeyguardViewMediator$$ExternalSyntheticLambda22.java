package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.wm.shell.shared.compat.AnimatedSurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda22 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SyncRtSurfaceTransactionApplier f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.f$1.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(((AnimatedSurface) this.f$0).leash).withAlpha(valueAnimator.getAnimatedFraction()).build()});
                break;
            case 1:
                ((KeyguardViewMediator.AnonymousClass10) this.f$0).lambda$onAnimationStart$7(this.f$1, valueAnimator);
                break;
            default:
                KeyguardViewMediator.AnonymousClass9.lambda$handleOnAnimationStart$1((RemoteAnimationTarget) this.f$0, this.f$1, valueAnimator);
                break;
        }
    }
}
