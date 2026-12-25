package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ IntRect f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Placeable f$5;
    public /* synthetic */ Placeable f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ Placeable f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope placementScope;
        Placeable placeable;
        long j;
        Placeable placeable2 = this.f$0;
        Placeable placeable3 = this.f$1;
        Placeable placeable4 = this.f$2;
        IntRect intRect = this.f$3;
        boolean z = this.f$4;
        Placeable placeable5 = this.f$5;
        Placeable placeable6 = this.f$6;
        long j2 = this.f$7;
        Placeable placeable7 = this.f$8;
        Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
        placementScope2.place(placeable2, 0, 0, 0.0f);
        Placeable.PlacementScope.placeRelative$default(placementScope2, placeable3, 0, placeable2.getMeasuredHeight(), 0.0f, 4, null);
        placementScope2.place(placeable4, intRect.getLeft(), intRect.getTop(), 0.0f);
        if (z) {
            j = j2;
            placementScope = placementScope2;
            placeable = placeable6;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, placeable4.getMeasuredHeight() + intRect.getTop(), 0.0f, 4, null);
        } else {
            placementScope = placementScope2;
            placeable = placeable6;
            j = j2;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, intRect.getTop() - placeable5.getMeasuredHeight(), 0.0f, 4, null);
        }
        placementScope.place(placeable, 0, Constraints.m4497getMaxHeightimpl(j) - placeable.getMeasuredHeight(), 0.0f);
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable7, (Constraints.m4498getMaxWidthimpl(j) - placeable7.getMeasuredWidth()) / 2, Constraints.m4497getMaxHeightimpl(j) - placeable7.getMeasuredHeight(), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
