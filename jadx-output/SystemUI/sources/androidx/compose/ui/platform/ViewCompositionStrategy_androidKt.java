package androidx.compose.ui.platform;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.sync.MutexImpl$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ViewCompositionStrategy_androidKt {
    public static final Function0 access$installForLifecycle(AbstractComposeView abstractComposeView, final Lifecycle lifecycle) {
        if (lifecycle.getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            MutexImpl$$ExternalSyntheticBUOutline0.m("Cannot configure ", abstractComposeView, " to disposeComposition at Lifecycle ON_DESTROY: ", lifecycle, "is already destroyed");
            return null;
        }
        final ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0 viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0 = new ViewCompositionStrategy_androidKt$$ExternalSyntheticLambda0();
        viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0.f$0 = abstractComposeView;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0);
        return new Function0() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy_androidKt$installForLifecycle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                lifecycle.removeObserver(viewCompositionStrategy_androidKt$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        };
    }
}
