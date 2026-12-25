package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.State;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                return Float.valueOf(((Number) function0.invoke()).floatValue() * ((Number) ((State) this.f$1).getValue()).floatValue());
            default:
                LazyGridState lazyGridState = (LazyGridState) this.f$0;
                String str = (String) this.f$1;
                Iterator<T> it = lazyGridState.getLayoutInfo().getVisibleItemsInfo().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((LazyGridMeasuredItem) ((LazyGridItemInfo) next)).getKey(), str)) {
                        }
                    } else {
                        next = null;
                    }
                }
                return (LazyGridItemInfo) next;
        }
    }
}
