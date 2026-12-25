package com.android.wm.shell.desktopmode;

import android.content.Context;
import android.graphics.Rect;
import android.util.ArrayMap;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.core.util.Supplier;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.wm.shell.animation.FloatProperties;
import com.android.wm.shell.dagger.WMShellModule$$ExternalSyntheticLambda3;
import com.android.wm.shell.desktopmode.SpringDragToDesktopTransitionHandler;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModeDragAndDropAnimatorHelper {
    private final Context context;
    private final Supplier transactionSupplier;

    public DesktopModeDragAndDropAnimatorHelper(Context context, Supplier supplier) {
        this.context = context;
        this.transactionSupplier = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAnimator$lambda$0(SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        transaction.show(change.getLeash());
        transaction.apply();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAnimator$lambda$1(Transitions.TransitionFinishCallback transitionFinishCallback) {
        transitionFinishCallback.onTransitionFinished(null);
        return Unit.INSTANCE;
    }

    private final DesktopModeDragAndDropAnimator createSpringAnimator(final TransitionInfo.Change change, final Rect rect, final Function0 function0, Function0 function02) {
        ((WMShellModule$$ExternalSyntheticLambda3) this.transactionSupplier).getClass();
        final SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SpringDragToDesktopTransitionHandler.Companion companion = SpringDragToDesktopTransitionHandler.Companion;
        PhysicsAnimator.SpringConfig springConfig = new PhysicsAnimator.SpringConfig(companion.getPOSITION_SPRING_STIFFNESS(), companion.getPOSITION_SPRING_DAMPING_RATIO());
        PhysicsAnimator.SpringConfig springConfig2 = new PhysicsAnimator.SpringConfig(companion.getSIZE_SPRING_STIFFNESS(), companion.getSIZE_SPRING_DAMPING_RATIO());
        final Rect endAbsBounds = change.getEndAbsBounds();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        PhysicsAnimator physicsAnimatorAddUpdateListener = PhysicsAnimator.Companion.getInstance(new Rect(rect)).spring(FloatProperties.RECT_X, endAbsBounds.left, springConfig).spring(FloatProperties.RECT_Y, endAbsBounds.top, springConfig).spring(FloatProperties.RECT_WIDTH, endAbsBounds.width(), springConfig2).spring(FloatProperties.RECT_HEIGHT, endAbsBounds.height(), springConfig2).addUpdateListener(new PhysicsAnimator.UpdateListener() { // from class: com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper.createSpringAnimator.1
            public final void onAnimationUpdateForProperty(Rect rect2, ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate> arrayMap) {
                if (!ref$BooleanRef.element) {
                    function0.invoke();
                    ref$BooleanRef.element = true;
                }
                float animationFraction = SpringDragToDesktopTransitionHandler.Companion.getAnimationFraction(rect, endAbsBounds, rect2);
                SurfaceControl.Transaction transaction2 = transaction;
                TransitionInfo.Change change2 = change;
                transaction2.setAlpha(change2.getLeash(), animationFraction);
                transaction2.setScale(change2.getLeash(), animationFraction, animationFraction);
                transaction2.setPosition(change2.getLeash(), rect2.left, rect2.top);
                transaction2.setFrameTimeline(Choreographer.getInstance().getVsyncId());
                transaction2.apply();
            }

            @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
            public /* bridge */ /* synthetic */ void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
                onAnimationUpdateForProperty((Rect) obj, (ArrayMap<FloatPropertyCompat, PhysicsAnimator.AnimationUpdate>) arrayMap);
            }
        });
        DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0(0);
        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0.f$0 = function02;
        VarHandle.storeStoreFence();
        return new DesktopModeDragAndDropSpringAnimator(physicsAnimatorAddUpdateListener.withEndActions(desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSpringAnimator$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final DesktopModeDragAndDropAnimator createAnimator(TransitionInfo.Change change, Rect rect, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ((WMShellModule$$ExternalSyntheticLambda3) this.transactionSupplier).getClass();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1();
        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1.f$0 = transaction;
        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1.f$1 = change;
        VarHandle.storeStoreFence();
        DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0 = new DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0(1);
        desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0.f$0 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        return createSpringAnimator(change, rect, desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1, desktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda0);
    }

    public final Context getContext() {
        return this.context;
    }

    public final Supplier getTransactionSupplier() {
        return this.transactionSupplier;
    }
}
