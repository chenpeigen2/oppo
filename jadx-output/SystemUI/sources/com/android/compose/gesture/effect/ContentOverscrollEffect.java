package com.android.compose.gesture.effect;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ContentOverscrollEffect extends OverscrollEffect {
    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ */
    /* synthetic */ Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation);

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0 */
    /* synthetic */ long mo123applyToScrollRhakbz0(long j, int i, Function1 function1);

    @Override // androidx.compose.foundation.OverscrollEffect
    /* bridge */ /* synthetic */ default Modifier getEffectModifier() {
        return super.getEffectModifier();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* bridge */ /* synthetic */ default DelegatableNode getNode() {
        return super.getNode();
    }

    float getOverscrollDistance();
}
