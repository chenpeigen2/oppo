package com.android.compose.grid;

import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class GridsKt$Grid$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ float f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        int i3;
        Placeable placeable;
        int i4 = this.f$0;
        int i5 = this.f$1;
        float f = this.f$2;
        int i6 = this.f$3;
        List list = this.f$4;
        boolean z = this.f$5;
        float f2 = this.f$6;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int iMo233roundToPx0680j_4 = 0;
        for (int i7 = 0; i7 < i4; i7++) {
            int i8 = 0;
            int iMax = 0;
            int iMo233roundToPx0680j_42 = 0;
            while (i8 < i5) {
                int i9 = (i7 * i5) + i8;
                if (i9 < i6) {
                    Placeable placeable2 = (Placeable) list.get(i9);
                    if (z) {
                        int i10 = i8;
                        placeable = placeable2;
                        i = i10;
                        int i11 = iMax;
                        i3 = iMo233roundToPx0680j_42;
                        i2 = i11;
                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i3, iMo233roundToPx0680j_4, 0.0f, 4, null);
                    } else {
                        i = i8;
                        i2 = iMax;
                        i3 = iMo233roundToPx0680j_42;
                        placeable = placeable2;
                        placementScope.place(placeable, i3, iMo233roundToPx0680j_4, 0.0f);
                    }
                    iMo233roundToPx0680j_42 = placementScope.mo233roundToPx0680j_4(f2) + placeable.getWidth() + i3;
                    iMax = Math.max(i2, placeable.getHeight());
                } else {
                    i = i8;
                    iMax = iMax;
                }
                i8 = i + 1;
            }
            iMo233roundToPx0680j_4 += placementScope.mo233roundToPx0680j_4(f) + iMax;
        }
        return Unit.INSTANCE;
    }
}
