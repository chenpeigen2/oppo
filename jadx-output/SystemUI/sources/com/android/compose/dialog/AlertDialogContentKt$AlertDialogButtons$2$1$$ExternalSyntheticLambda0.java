package com.android.compose.dialog;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ float f$4;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        Ref$ObjectRef ref$ObjectRef2 = this.f$1;
        Ref$ObjectRef ref$ObjectRef3 = this.f$2;
        int i = this.f$3;
        float f = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Placeable placeable = (Placeable) ref$ObjectRef.element;
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i - placeable.getWidth(), 0, 0.0f, 4, null);
        }
        Placeable placeable2 = (Placeable) ref$ObjectRef2.element;
        if (placeable2 != null) {
            if (ref$ObjectRef.element == 0) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i - placeable2.getWidth(), 0, 0.0f, 4, null);
            } else {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, ((i - placeable2.getWidth()) - ((Placeable) ref$ObjectRef.element).getWidth()) - MathKt.roundToInt(f), 0, 0.0f, 4, null);
            }
        }
        Placeable placeable3 = (Placeable) ref$ObjectRef3.element;
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, 0, 0, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
