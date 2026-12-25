package androidx.compose.runtime;

import androidx.compose.runtime.tooling.CompositionObserverHandle;
import androidx.compose.runtime.tooling.CompositionRegistrationObserver;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RecomposerInfo {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Companion {
        public static final /* synthetic */ int $r8$clinit = 0;
        private static final StateFlow DefaultErrorStateFlow = StateFlowKt.MutableStateFlow(null);

        private static /* synthetic */ void getDefaultErrorStateFlow$annotations() {
        }
    }

    static {
        int i = Companion.$r8$clinit;
    }

    static /* synthetic */ void getErrorState$annotations() {
    }

    long getChangeCount();

    default StateFlow getErrorState() {
        return Companion.DefaultErrorStateFlow;
    }

    boolean getHasPendingWork();

    Flow getState();

    default CompositionObserverHandle observe(CompositionRegistrationObserver compositionRegistrationObserver) {
        return null;
    }
}
