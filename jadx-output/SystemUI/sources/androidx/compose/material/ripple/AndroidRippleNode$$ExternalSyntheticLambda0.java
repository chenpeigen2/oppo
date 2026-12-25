package androidx.compose.material.ripple;

import androidx.compose.ui.node.DrawModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidRippleNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AndroidRippleNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DrawModifierNodeKt.invalidateDraw(this.f$0);
        return Unit.INSTANCE;
    }
}
