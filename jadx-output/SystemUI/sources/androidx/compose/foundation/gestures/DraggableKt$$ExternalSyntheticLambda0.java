package androidx.compose.foundation.gestures;

import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DraggableKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        Float f = (Float) obj;
        f.floatValue();
        ((Function1) state.getValue()).invoke(f);
        return Unit.INSTANCE;
    }
}
