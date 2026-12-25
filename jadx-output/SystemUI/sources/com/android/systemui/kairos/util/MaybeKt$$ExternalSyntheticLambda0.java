package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Maybe;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MaybeKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
                return new Maybe(objM5871unboximpl == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(TuplesKt.to(key, objM5871unboximpl)));
            case 1:
                return Boolean.valueOf(((Maybe) obj).m5871unboximpl() != Maybe.MissingValue.INSTANCE);
            default:
                return ((Maybe) obj).m5871unboximpl();
        }
    }
}
