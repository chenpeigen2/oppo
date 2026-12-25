package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollableKt$semanticsScrollBy$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ScrollingLogic f$1;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ScrollingLogic scrollingLogic = this.f$1;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        long jM325toOffsettuRUvjQ = scrollingLogic.m325toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(fFloatValue - ref$FloatRef.element));
        int iM3729getUserInputWNlRxjI = NestedScrollSource.Companion.m3729getUserInputWNlRxjI();
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        ref$FloatRef.element += scrollingLogic.reverseIfNeeded(scrollingLogic.m324toFloatk4lQ0M(scrollingLogic2.m321performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM325toOffsettuRUvjQ, iM3729getUserInputWNlRxjI)));
        return Unit.INSTANCE;
    }
}
