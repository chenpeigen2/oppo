package androidx.fragment.app;

import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SpecialEffectsController.Operation f$0;
    public /* synthetic */ DefaultSpecialEffectsController.TransitionEffect f$1;

    public /* synthetic */ DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SpecialEffectsController.Operation operation = this.f$0;
                DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.f$1;
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(operation);
                }
                operation.completeEffect(transitionEffect);
                break;
            default:
                SpecialEffectsController.Operation operation2 = this.f$0;
                DefaultSpecialEffectsController.TransitionEffect transitionEffect2 = this.f$1;
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(operation2);
                }
                operation2.completeEffect(transitionEffect2);
                break;
        }
    }
}
