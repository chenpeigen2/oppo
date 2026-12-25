package com.android.systemui.personalcontext.attribution;

import android.service.personalcontext.insight.interaction.AttributionDetails;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AttributionDialogComposableKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AttributionDetails f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                AttributionDetails attributionDetails = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).intValue();
                AttributionDialogComposableKt.Attributions(attributionDetails, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                AttributionDetails attributionDetails2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).intValue();
                AttributionDialogComposableKt.AttributionDialogComposable(attributionDetails2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
