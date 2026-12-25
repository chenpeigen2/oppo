package androidx.compose.runtime;

import androidx.compose.runtime.composer.RememberManager;
import androidx.compose.runtime.composer.gapbuffer.SlotWriter;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class GapComposerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ RememberManager f$0;
    public /* synthetic */ SlotWriter f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RememberManager rememberManager = this.f$0;
        SlotWriter slotWriter = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        if (obj2 instanceof ComposeNodeLifecycleCallback) {
            ((RememberEventDispatcher) rememberManager).deactivating((ComposeNodeLifecycleCallback) obj2);
        } else if (!(obj2 instanceof ReusableRememberObserverHolder)) {
            if (obj2 instanceof RememberObserverHolder) {
                GapComposerKt.removeData(slotWriter, iIntValue, obj2);
                ((RememberEventDispatcher) rememberManager).forgetting((RememberObserverHolder) obj2);
            } else if (obj2 instanceof RecomposeScopeImpl) {
                GapComposerKt.removeData(slotWriter, iIntValue, obj2);
                ((RecomposeScopeImpl) obj2).release();
            }
        }
        return Unit.INSTANCE;
    }
}
