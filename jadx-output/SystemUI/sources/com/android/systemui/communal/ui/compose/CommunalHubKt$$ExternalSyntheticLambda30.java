package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda30 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int span;
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                String str = (String) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-898067590, iIntValue, -1, "com.android.systemui.communal.ui.compose.Toolbar.<anonymous>.<anonymous> (CommunalHub.kt:1313)");
                    }
                    IconKt.m1372Iconww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
                    CommunalHubKt.ToolbarButtonText(composer, 0, str);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                SizeInfo sizeInfo = (SizeInfo) obj4;
                ((Integer) obj2).getClass();
                CommunalContentModel communalContentModel = (CommunalContentModel) obj3;
                Integer numValueOf = sizeInfo != null ? Integer.valueOf((int) (sizeInfo.m5662getGridSizeYbymL2g() & 4294967295L)) : null;
                if (numValueOf != null) {
                    span = communalContentModel.getSize().getSpan();
                    int iIntValue2 = numValueOf.intValue();
                    if (span > iIntValue2) {
                        span = iIntValue2;
                    }
                } else {
                    span = communalContentModel.getSize().getSpan();
                }
                return GridItemSpan.m557boximpl(LazyGridSpanKt.GridItemSpan(span));
        }
    }
}
