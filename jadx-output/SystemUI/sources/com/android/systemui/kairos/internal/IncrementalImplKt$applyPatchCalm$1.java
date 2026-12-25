package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncrementalImplKt$applyPatchCalm$1 implements BiConsumer {
    public /* synthetic */ Map $current;
    public /* synthetic */ Map $filteredPatch;
    public /* synthetic */ Map $new;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Object objM5873presentae06X6M;
        Object objM5871unboximpl = ((Maybe) obj2).m5871unboximpl();
        Map map = this.$current;
        Map map2 = this.$filteredPatch;
        Map map3 = this.$new;
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        if (objM5871unboximpl == missingValue) {
            objM5873presentae06X6M = Maybe.Companion.m5872getAbsentf9iE5qs();
        } else {
            Maybe.Companion companion = Maybe.Companion;
            if (!map.containsKey(obj) || !Intrinsics.areEqual(MapsKt__MapsKt.getValue(map, obj), objM5871unboximpl)) {
                map2.put(obj, new Maybe(objM5871unboximpl));
                map3.put(obj, objM5871unboximpl);
            }
            objM5873presentae06X6M = companion.m5873presentae06X6M(Unit.INSTANCE);
        }
        Map map4 = this.$current;
        Map map5 = this.$filteredPatch;
        Map map6 = this.$new;
        if (objM5873presentae06X6M == missingValue && map4.containsKey(obj)) {
            map5.put(obj, new Maybe(objM5871unboximpl));
            map6.remove(obj);
        }
    }
}
