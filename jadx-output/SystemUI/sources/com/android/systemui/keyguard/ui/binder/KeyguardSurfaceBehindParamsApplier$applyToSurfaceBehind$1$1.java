package com.android.systemui.keyguard.ui.binder;

import android.graphics.Matrix;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import com.android.wm.shell.shared.compat.AnimatedSurface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 implements Runnable {
    public /* synthetic */ AnimatedSurface $surface;
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.surfaceBehind == null || !this.$surface.leash.isValid()) {
            Log.d("KeyguardUnlock", "Attempting to modify params of surface that isn't animating. Ignoring.");
            this.this$0.matrix.set(Matrix.IDENTITY_MATRIX);
            return;
        }
        float f = this.$surface.endState.bounds.left;
        boolean z = this.this$0.translateYSpring.mRunning;
        KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier = this.this$0;
        float value = z ? keyguardSurfaceBehindParamsApplier.animatedTranslationY.getValue() : keyguardSurfaceBehindParamsApplier.getViewParams().getTranslationY();
        float f2 = this.$surface.endState.bounds.top + value;
        float fClamp = Math.clamp(1.0f - (value / this.this$0.animatingFromTranslationY), 0.0f, 1.0f);
        float f3 = ((Math.abs(fClamp) <= Float.MAX_VALUE ? fClamp : 1.0f) * 0.050000012f) + 0.95f;
        boolean zIsRunning = this.this$0.alphaAnimator.isRunning();
        KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier2 = this.this$0;
        float alpha = zIsRunning ? keyguardSurfaceBehindParamsApplier2.animatedAlpha : keyguardSurfaceBehindParamsApplier2.getViewParams().getAlpha();
        this.this$0.matrix.setScale(f3, f3, this.$surface.endState.bounds.width() / 2.0f, this.$surface.endState.bounds.height() * 0.66f);
        this.this$0.matrix.postTranslate(f, f2);
        View view = this.this$0.keyguardViewController.getViewRootImpl().getView();
        if ((view != null && view.getVisibility() == 0) || !this.$surface.leash.isValid()) {
            this.this$0.getSurfaceTransactionApplier().scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.$surface.leash).withMatrix(this.this$0.matrix).withAlpha(alpha).withCornerRadius(this.this$0.roundedCornerRadius).build()});
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        AnimatedSurface animatedSurface = this.$surface;
        KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier3 = this.this$0;
        transaction.setMatrix(animatedSurface.leash, keyguardSurfaceBehindParamsApplier3.matrix, keyguardSurfaceBehindParamsApplier3.tmpFloat);
        transaction.setAlpha(animatedSurface.leash, alpha);
        transaction.setCornerRadius(animatedSurface.leash, keyguardSurfaceBehindParamsApplier3.roundedCornerRadius);
        transaction.apply();
    }
}
