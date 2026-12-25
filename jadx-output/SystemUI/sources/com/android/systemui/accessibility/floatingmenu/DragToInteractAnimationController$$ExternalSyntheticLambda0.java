package com.android.systemui.accessibility.floatingmenu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.accessibility.floatingmenu.DragToInteractAnimationController;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DragToInteractAnimationController$$ExternalSyntheticLambda0 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DragToInteractAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                final DragToInteractAnimationController dragToInteractAnimationController = (DragToInteractAnimationController) obj3;
                final DismissCircleView dismissCircleView = (DismissCircleView) ((Pair) obj2).getFirst();
                MenuView menuView = dragToInteractAnimationController.mMenuView;
                Context context = menuView.getContext();
                DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
                MenuAnimationController.MenuPositionProperty menuPositionProperty = new MenuAnimationController.MenuPositionProperty(anonymousClass1.toString());
                menuPositionProperty.mProperty = anonymousClass1;
                VarHandle.storeStoreFence();
                DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
                MenuAnimationController.MenuPositionProperty menuPositionProperty2 = new MenuAnimationController.MenuPositionProperty(anonymousClass12.toString());
                menuPositionProperty2.mProperty = anonymousClass12;
                VarHandle.storeStoreFence();
                DragToInteractAnimationController.AnonymousClass1 anonymousClass13 = new DragToInteractAnimationController.AnonymousClass1(context, menuView, menuPositionProperty, menuPositionProperty2);
                anonymousClass13.setFlingToTargetEnabled(false);
                anonymousClass13.addTarget(new MagnetizedObject.MagneticTarget(dismissCircleView, (int) dragToInteractAnimationController.mMinInteractSize));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                DragToInteractAnimationController$$ExternalSyntheticLambda2 dragToInteractAnimationController$$ExternalSyntheticLambda2 = new DragToInteractAnimationController$$ExternalSyntheticLambda2();
                dragToInteractAnimationController$$ExternalSyntheticLambda2.f$0 = dragToInteractAnimationController;
                dragToInteractAnimationController$$ExternalSyntheticLambda2.f$1 = dismissCircleView;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(dragToInteractAnimationController$$ExternalSyntheticLambda2);
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.accessibility.floatingmenu.DragToInteractAnimationController.2
                    public final /* synthetic */ DismissCircleView val$circleView;

                    public AnonymousClass2(final DismissCircleView dismissCircleView2) {
                        dismissCircleView = dismissCircleView2;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator, boolean z) {
                        super.onAnimationEnd(animator, z);
                        if (z) {
                            dismissCircleView.setScaleX(1.0f);
                            dismissCircleView.setScaleY(1.0f);
                            DragToInteractAnimationController.this.mMenuView.setAlpha(1.0f);
                        }
                    }
                });
                dragToInteractAnimationController.mInteractMap.put(Integer.valueOf(dismissCircleView2.getId()), new android.util.Pair(anonymousClass13, valueAnimatorOfFloat));
                break;
            case 1:
                ((MagnetizedObject) ((android.util.Pair) obj2).first).setMagnetListener((MagnetizedObject.MagnetListener) obj3);
                break;
            default:
                ((MagnetizedObject) ((android.util.Pair) obj2).first).maybeConsumeMotionEvent((MotionEvent) obj3);
                break;
        }
    }
}
