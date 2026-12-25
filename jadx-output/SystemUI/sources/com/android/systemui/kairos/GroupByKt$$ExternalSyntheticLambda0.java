package com.android.systemui.kairos;

import com.android.systemui.kairos.util.Either;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.These;
import com.android.systemui.kairos.util.TheseKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GroupByKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                These these = (These) obj2;
                if (these instanceof These.Both) {
                    return MapsKt__MapsKt.hashMapOf(TuplesKt.to(Boolean.TRUE, these), TuplesKt.to(Boolean.FALSE, these));
                }
                if (these instanceof These.Second) {
                    return MapsKt__MapsKt.hashMapOf(TuplesKt.to(Boolean.FALSE, these));
                }
                if (these instanceof These.First) {
                    return MapsKt__MapsKt.hashMapOf(TuplesKt.to(Boolean.TRUE, these));
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            case 1:
                Object objMaybeFirst = TheseKt.maybeFirst((These) obj2);
                if (objMaybeFirst != Maybe.MissingValue.INSTANCE) {
                    return objMaybeFirst;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing value");
                return null;
            case 2:
                Object objMaybeSecond = TheseKt.maybeSecond((These) obj2);
                if (objMaybeSecond != Maybe.MissingValue.INSTANCE) {
                    return objMaybeSecond;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing value");
                return null;
            case 3:
                return Boolean.valueOf(((Either) obj2) instanceof Either.First);
            case 4:
                return ((Either.First) ((Either) obj2)).value;
            default:
                return ((Either.Second) ((Either) obj2)).value;
        }
    }
}
