package androidx.compose.foundation.text.input.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.MatchResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HandwritingGestureApi34$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$IntRef f$0;
    public /* synthetic */ Ref$IntRef f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$IntRef ref$IntRef = this.f$0;
                Ref$IntRef ref$IntRef2 = this.f$1;
                MatchResult matchResult = (MatchResult) obj;
                if (ref$IntRef.element == -1) {
                    ref$IntRef.element = matchResult.getRange().getFirst();
                }
                ref$IntRef2.element = matchResult.getRange().getLast() + 1;
                break;
            default:
                Ref$IntRef ref$IntRef3 = this.f$0;
                Ref$IntRef ref$IntRef4 = this.f$1;
                MatchResult matchResult2 = (MatchResult) obj;
                if (ref$IntRef3.element == -1) {
                    ref$IntRef3.element = matchResult2.getRange().getFirst();
                }
                ref$IntRef4.element = matchResult2.getRange().getLast() + 1;
                break;
        }
        return "";
    }
}
