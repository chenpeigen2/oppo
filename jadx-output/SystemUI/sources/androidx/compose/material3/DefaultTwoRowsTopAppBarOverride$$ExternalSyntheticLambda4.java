package androidx.compose.material3;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTwoRowsTopAppBarOverride$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DefaultTwoRowsTopAppBarOverride$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopAppBarState state;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(AppBarKt.getTopTitleAlphaEasing().transform(((Number) ((Function0) obj).invoke()).floatValue()));
            case 1:
                return Float.valueOf(1.0f - ((Number) ((Function0) obj).invoke()).floatValue());
            case 2:
                return Boolean.valueOf(((Number) ((Function0) obj).invoke()).floatValue() < 0.5f);
            default:
                TopAppBarScrollBehavior scrollBehavior = ((TwoRowsTopAppBarOverrideScope) obj).getScrollBehavior();
                return Float.valueOf((scrollBehavior == null || (state = scrollBehavior.getState()) == null) ? 0.0f : state.getCollapsedFraction());
        }
    }
}
