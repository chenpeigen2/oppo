package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultSpecialEffectsController$AnimationEffect$onCommit$1 implements Animation.AnimationListener {
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ SpecialEffectsController.Operation $operation;
    public /* synthetic */ View $viewToAnimate;
    public /* synthetic */ DefaultSpecialEffectsController.AnimationEffect this$0;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ViewGroup viewGroup = this.$container;
        View view = this.$viewToAnimate;
        DefaultSpecialEffectsController.AnimationEffect animationEffect = this.this$0;
        DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5 = new DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5(1);
        defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$0 = viewGroup;
        defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$1 = view;
        defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5.f$2 = animationEffect;
        VarHandle.storeStoreFence();
        viewGroup.post(defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5);
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(this.$operation);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(this.$operation);
        }
    }
}
