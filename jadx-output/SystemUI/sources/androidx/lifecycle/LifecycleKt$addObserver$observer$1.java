package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LifecycleKt$addObserver$observer$1 implements LifecycleEventObserver {
    public /* synthetic */ Object $action;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.$r8$classId) {
            case 0:
                ((Function3) this.$action).invoke(this, lifecycleOwner, event);
                break;
            default:
                ProducerScope producerScope = (ProducerScope) this.$action;
                producerScope.mo11133trySendJP2dKIU(event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    producerScope.close(null);
                    break;
                }
                break;
        }
    }
}
