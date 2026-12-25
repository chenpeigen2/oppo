package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SensorActivityDrillInKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SensorActivityViewModel f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ List f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SensorActivityViewModel sensorActivityViewModel = this.f$0;
                String str = this.f$1;
                List list = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1606774053, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.AppDetailItem.<anonymous> (SensorActivityDrillIn.kt:171)");
                    }
                    SensorActivityDrillInKt.SupportingContent(sensorActivityViewModel, str, list, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                SensorActivityDrillInKt.SupportingContent(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
