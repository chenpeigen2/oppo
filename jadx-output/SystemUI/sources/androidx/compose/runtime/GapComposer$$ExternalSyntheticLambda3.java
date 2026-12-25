package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class GapComposer$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ GapComposer f$0;
    public /* synthetic */ MovableContentStateReference f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GapComposer gapComposer = this.f$0;
        MovableContentStateReference movableContentStateReference = this.f$1;
        gapComposer.invokeMovableContentLambda(movableContentStateReference.getContent$runtime(), movableContentStateReference.getLocals$runtime(), movableContentStateReference.getParameter$runtime(), true);
        return Unit.INSTANCE;
    }
}
