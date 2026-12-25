package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Either;
import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MapPatchKt$$ExternalSyntheticLambda0 implements Function1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.android.systemui.kairos.util.Either$Second, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object objM5871unboximpl = ((Maybe) entry.getValue()).m5871unboximpl();
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        ?? M5872getAbsentf9iE5qs = objM5871unboximpl == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(Either.First.m5868boximpl(Either.First.m5869constructorimpl(TuplesKt.to(key, objM5871unboximpl))));
        if (M5872getAbsentf9iE5qs == missingValue) {
            Object objM5870constructorimpl = Either.Second.m5870constructorimpl(key);
            M5872getAbsentf9iE5qs = new Either.Second();
            M5872getAbsentf9iE5qs.value = objM5870constructorimpl;
            VarHandle.storeStoreFence();
        }
        return (Either) M5872getAbsentf9iE5qs;
    }
}
