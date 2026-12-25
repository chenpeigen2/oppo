package com.android.systemui.communal.widgets;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.communal.widgets.EditWidgetsActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditWidgetsActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EditWidgetsActivity f$0;

    public /* synthetic */ EditWidgetsActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        EditWidgetsActivity editWidgetsActivity = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                EditWidgetsActivity.Companion companion = EditWidgetsActivity.Companion;
                int i2 = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-664677188, iIntValue, -1, "com.android.systemui.communal.widgets.EditWidgetsActivity.onCreate.<anonymous> (EditWidgetsActivity.kt:207)");
                    }
                    EditWidgetsActivity$$ExternalSyntheticLambda1 editWidgetsActivity$$ExternalSyntheticLambda1 = new EditWidgetsActivity$$ExternalSyntheticLambda1(i2);
                    editWidgetsActivity$$ExternalSyntheticLambda1.f$0 = editWidgetsActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-700058190, true, editWidgetsActivity$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return EditWidgetsActivity.$r8$lambda$xAnaoiCVzAS9WvB3_191nhqagNM(editWidgetsActivity, composer, iIntValue);
        }
    }
}
