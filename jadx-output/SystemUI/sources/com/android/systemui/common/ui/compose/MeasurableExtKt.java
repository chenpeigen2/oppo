package com.android.systemui.common.ui.compose;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MeasurableExtKt {
    public static final <LayoutIdType> Measurable singleton(List<? extends Measurable> list, LayoutIdType layoutidtype) {
        if (list.size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(list.size(), "Only one Measurable expected but there are actually ", " measurables. Use byLayoutId instead"));
            return null;
        }
        for (Measurable measurable : list) {
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), layoutidtype)) {
                return measurable;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Collection contains no element matching the predicate.");
        return null;
    }
}
