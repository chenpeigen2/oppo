package com.android.compose.animation;

import android.view.View;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        switch (i) {
            case 0:
                expandableControllerImpl.setCurrentComposeViewInOverlay((View) obj);
                break;
            case 1:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                if (layoutCoordinates.isAttached$1()) {
                    expandableControllerImpl.setBoundsInComposeViewRoot(LayoutCoordinatesKt.boundsInRoot(layoutCoordinates));
                }
                break;
            case 2:
                expandableControllerImpl.setBoundsInComposeViewRoot(LayoutCoordinatesKt.boundsInRoot((LayoutCoordinates) obj));
                break;
            default:
                LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) obj;
                if (layoutCoordinates2.isAttached$1()) {
                    expandableControllerImpl.setBoundsInComposeViewRoot(LayoutCoordinatesKt.boundsInRoot(layoutCoordinates2));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
