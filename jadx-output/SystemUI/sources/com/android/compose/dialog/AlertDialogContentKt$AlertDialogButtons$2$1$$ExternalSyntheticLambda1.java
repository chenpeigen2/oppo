package com.android.compose.dialog;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Ref$ObjectRef f$2;
    public /* synthetic */ int f$3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        Ref$ObjectRef ref$ObjectRef2 = this.f$1;
        Ref$ObjectRef ref$ObjectRef3 = this.f$2;
        int i = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Placeable placeable = (Placeable) ref$ObjectRef.element;
        if (placeable != null) {
            AlertDialogContentKt$AlertDialogButtons$2$1.measure_3p2s80s$lambda$4$place(placeable, placementScope, i, ref$IntRef);
        }
        Placeable placeable2 = (Placeable) ref$ObjectRef2.element;
        if (placeable2 != null) {
            AlertDialogContentKt$AlertDialogButtons$2$1.measure_3p2s80s$lambda$4$place(placeable2, placementScope, i, ref$IntRef);
        }
        Placeable placeable3 = (Placeable) ref$ObjectRef3.element;
        if (placeable3 != null) {
            AlertDialogContentKt$AlertDialogButtons$2$1.measure_3p2s80s$lambda$4$place(placeable3, placementScope, i, ref$IntRef);
        }
        return Unit.INSTANCE;
    }
}
