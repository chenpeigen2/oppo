package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.view.View;
import com.android.app.animation.Interpolators;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ExpandableNotificationRowDragController$$ExternalSyntheticLambda0 implements View.OnDragListener {
    public /* synthetic */ ExpandableNotificationRowDragController f$0;

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        int action = dragEvent.getAction();
        if (action != 1) {
            if (action != 4) {
                return false;
            }
            if (!dragEvent.getResult()) {
                final SurfaceControl dragSurface = dragEvent.getDragSurface();
                final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
                ExpandableNotificationRowDragController$$ExternalSyntheticLambda1 expandableNotificationRowDragController$$ExternalSyntheticLambda1 = new ExpandableNotificationRowDragController$$ExternalSyntheticLambda1();
                expandableNotificationRowDragController$$ExternalSyntheticLambda1.f$0 = transaction;
                expandableNotificationRowDragController$$ExternalSyntheticLambda1.f$1 = dragSurface;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(expandableNotificationRowDragController$$ExternalSyntheticLambda1);
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowDragController.1
                    public boolean mCanceled = false;
                    public final /* synthetic */ SurfaceControl val$dragSurface;
                    public final /* synthetic */ SurfaceControl.Transaction val$tx;

                    public AnonymousClass1(final SurfaceControl dragSurface2, final SurfaceControl.Transaction transaction2) {
                        surfaceControl = dragSurface2;
                        transaction = transaction2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        if (surfaceControl.isValid()) {
                            transaction.remove(surfaceControl);
                            transaction.apply();
                            transaction.close();
                        }
                        this.mCanceled = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (!this.mCanceled && surfaceControl.isValid()) {
                            transaction.remove(surfaceControl);
                            transaction.apply();
                            transaction.close();
                        }
                    }
                });
                valueAnimatorOfFloat.start();
            } else if (view instanceof ExpandableNotificationRow) {
            }
            view.setOnDragListener(null);
        }
        return true;
    }
}
