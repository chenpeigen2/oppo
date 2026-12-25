package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentInViewNode f$0;
    public /* synthetic */ Job f$2;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentInViewNode contentInViewNode = this.f$0;
        Job job = this.f$2;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$3;
        float fFloatValue = ((Float) obj).floatValue();
        float f = contentInViewNode.reverseDirection ? 1.0f : -1.0f;
        ScrollingLogic scrollingLogic = contentInViewNode.scrollingLogic;
        long jM322reverseIfNeededMKHz9U = scrollingLogic.m322reverseIfNeededMKHz9U(scrollingLogic.m325toOffsettuRUvjQ(f * fFloatValue));
        int iM3729getUserInputWNlRxjI = NestedScrollSource.Companion.m3729getUserInputWNlRxjI();
        ScrollingLogic scrollingLogic2 = scrollingLogic$nestedScrollScope$1.this$0;
        float fM324toFloatk4lQ0M = scrollingLogic.m324toFloatk4lQ0M(scrollingLogic.m322reverseIfNeededMKHz9U(scrollingLogic2.m321performScroll3eAAhYA(scrollingLogic2.outerStateScope, jM322reverseIfNeededMKHz9U, iM3729getUserInputWNlRxjI))) * f;
        if (Math.abs(fM324toFloatk4lQ0M) < Math.abs(fFloatValue)) {
            JobKt.cancel(job, "Scroll animation cancelled because scroll was not consumed (" + fM324toFloatk4lQ0M + " < " + fFloatValue + ')', null);
        }
        return Unit.INSTANCE;
    }
}
