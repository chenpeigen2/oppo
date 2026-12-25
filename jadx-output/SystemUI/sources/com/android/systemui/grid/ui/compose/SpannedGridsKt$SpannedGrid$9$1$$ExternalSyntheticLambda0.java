package com.android.systemui.grid.ui.compose;

import androidx.collection.IntIntPair;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ IntIntPair[] f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int[] f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iMax;
        int i;
        List list = this.f$0;
        IntIntPair[] intIntPairArr = this.f$1;
        boolean z = this.f$2;
        int i2 = this.f$3;
        int[] iArr = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (Object obj2 : list) {
            int i7 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Placeable placeable = (Placeable) obj2;
            int i8 = (int) (intIntPairArr[i3].packedValue & 4294967295L);
            int height = z ? placeable.getHeight() : placeable.getWidth();
            int i9 = (int) (intIntPairArr[i3].packedValue >> 32);
            if (i9 != i4) {
                i = i5 + i2 + i6;
                iMax = height;
            } else {
                iMax = Math.max(i5, height);
                i9 = i4;
                i = i6;
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, z ? iArr[i8] : i, z ? i : iArr[i8], 0.0f, 4, null);
            i4 = i9;
            i3 = i7;
            i5 = iMax;
            i6 = i;
        }
        return Unit.INSTANCE;
    }
}
