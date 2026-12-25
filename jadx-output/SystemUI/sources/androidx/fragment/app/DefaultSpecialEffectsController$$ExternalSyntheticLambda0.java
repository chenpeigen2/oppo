package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.SpecialEffectsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultSpecialEffectsController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DefaultSpecialEffectsController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((DefaultSpecialEffectsController) this.f$0).applyContainerChangesToOperation$fragment((SpecialEffectsController.Operation) this.f$1);
                break;
            default:
                DefaultSpecialEffectsController.TransitionEffect.$r8$lambda$XPsaHG5wamIliPOtNgnt00dmKPs((DefaultSpecialEffectsController.TransitionEffect) this.f$0, (ViewGroup) this.f$1);
                break;
        }
    }
}
