package com.android.compose.gesture;

import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NestedScrollControllerKt {
    public static final Modifier nestedScrollController(Modifier modifier, NestedScrollControlState nestedScrollControlState, NestedScrollableBound nestedScrollableBound) {
        return modifier.then(new NestedScrollControllerElement(CollectionsKt__CollectionsJVMKt.listOf(nestedScrollControlState), nestedScrollableBound));
    }

    public static final Modifier nestedScrollController(Modifier modifier, List<NestedScrollControlState> list, NestedScrollableBound nestedScrollableBound) {
        return modifier.then(new NestedScrollControllerElement(list, nestedScrollableBound));
    }
}
