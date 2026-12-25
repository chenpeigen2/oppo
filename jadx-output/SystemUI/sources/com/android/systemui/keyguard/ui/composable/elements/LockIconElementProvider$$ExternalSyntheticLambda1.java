package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockIconElementProvider$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ IntRect f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        IntRect intRect = this.f$0;
        Constraints.Companion companion = Constraints.Companion;
        int width = intRect.getWidth();
        int height = intRect.getHeight();
        companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(width, height));
        int width2 = placeableMo3825measureBRTryo0.getWidth();
        int height2 = placeableMo3825measureBRTryo0.getHeight();
        LockIconAlignmentLines lockIconAlignmentLines = LockIconAlignmentLines.INSTANCE;
        Map<AlignmentLine, Integer> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(lockIconAlignmentLines.getLeft(), Integer.valueOf(intRect.getLeft())), TuplesKt.to(lockIconAlignmentLines.getTop(), Integer.valueOf(intRect.getTop())), TuplesKt.to(lockIconAlignmentLines.getRight(), Integer.valueOf(intRect.getRight())), TuplesKt.to(lockIconAlignmentLines.getBottom(), Integer.valueOf(intRect.getBottom())));
        LockIconElementProvider$$ExternalSyntheticLambda2 lockIconElementProvider$$ExternalSyntheticLambda2 = new LockIconElementProvider$$ExternalSyntheticLambda2(1);
        lockIconElementProvider$$ExternalSyntheticLambda2.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return ((MeasureScope) obj).layout(width2, height2, mapMapOf, lockIconElementProvider$$ExternalSyntheticLambda2);
    }
}
