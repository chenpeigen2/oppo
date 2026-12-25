package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda13 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MutableSharedFlow f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        MutableSharedFlow mutableSharedFlow = this.f$1;
        if (z) {
            mutableSharedFlow.tryEmit(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
