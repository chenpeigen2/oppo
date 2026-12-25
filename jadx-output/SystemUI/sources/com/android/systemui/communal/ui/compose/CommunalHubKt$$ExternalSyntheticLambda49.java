package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda49 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                if (z) {
                    function1.invoke(layoutCoordinates);
                }
                break;
            default:
                boolean z2 = this.f$0;
                Function1 function12 = this.f$1;
                LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) obj;
                if (z2) {
                    function12.invoke(layoutCoordinates2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
