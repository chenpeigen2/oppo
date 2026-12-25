package androidx.fragment.app;

import androidx.fragment.app.DefaultSpecialEffectsController;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) ((Ref$ObjectRef) obj).element;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
            case 1:
                DefaultSpecialEffectsController.TransitionEffect.$r8$lambda$HPxq89ZUOmP2o9Mjwkc4dlAxsRo((DefaultSpecialEffectsController.TransitionEffect) obj);
                break;
            default:
                FragmentTransition.setViewVisibility((ArrayList) obj, 4);
                break;
        }
    }
}
