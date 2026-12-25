package androidx.compose.runtime;

import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ComposerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ RememberManager f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RememberManager rememberManager = this.f$0;
        ((Integer) obj).intValue();
        if (obj2 instanceof ComposeNodeLifecycleCallback) {
            ((RememberEventDispatcher) rememberManager).releasing((ComposeNodeLifecycleCallback) obj2);
        }
        if (obj2 instanceof RememberObserverHolder) {
            ((RememberEventDispatcher) rememberManager).forgetting((RememberObserverHolder) obj2);
        }
        if (obj2 instanceof RecomposeScopeImpl) {
            ((RecomposeScopeImpl) obj2).release();
        }
        return Unit.INSTANCE;
    }
}
