package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.tooling.CompositionObserverHandle;
import androidx.compose.runtime.tooling.CompositionRegistrationObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Recomposer$addCompositionRegistrationObserver$2 implements CompositionObserverHandle {
    public /* synthetic */ CompositionRegistrationObserver $observer;
    public /* synthetic */ Recomposer this$0;

    @Override // androidx.compose.runtime.tooling.CompositionObserverHandle
    public final void dispose() {
        Object obj = this.this$0.stateLock;
        Recomposer recomposer = this.this$0;
        CompositionRegistrationObserver compositionRegistrationObserver = this.$observer;
        synchronized (obj) {
            MutableObjectList mutableObjectList = recomposer.registrationObservers;
            if (mutableObjectList != null) {
                mutableObjectList.remove(compositionRegistrationObserver);
            }
        }
    }
}
