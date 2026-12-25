package androidx.transition;

import androidx.core.os.CancellationSignal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentTransitionSupport$$ExternalSyntheticLambda0 implements CancellationSignal.OnCancelListener {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ Transition f$1;
    public /* synthetic */ Runnable f$2;

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        Runnable runnable = this.f$0;
        Transition transition = this.f$1;
        Runnable runnable2 = this.f$2;
        if (runnable != null) {
            runnable.run();
        } else {
            transition.cancel();
            runnable2.run();
        }
    }
}
