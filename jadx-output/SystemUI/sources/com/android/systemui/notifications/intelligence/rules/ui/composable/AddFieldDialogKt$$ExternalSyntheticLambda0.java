package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AddFieldDialogKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function1 f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.android.systemui.notifications.intelligence.rules.ui.composable.AddFieldDialogKt$$ExternalSyntheticLambda3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List<RulesScreenViewState.EditField> list = this.f$0;
        Function0 function0 = this.f$1;
        Function1 function1 = this.f$2;
        ?? r13 = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        boolean z = true;
        if (r13.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1060473530, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AddFieldDialog.<anonymous> (AddFieldDialog.kt:34)");
            }
            for (RulesScreenViewState.EditField editField : list) {
                AddFieldDialogKt$$ExternalSyntheticLambda2 addFieldDialogKt$$ExternalSyntheticLambda2 = new AddFieldDialogKt$$ExternalSyntheticLambda2();
                addFieldDialogKt$$ExternalSyntheticLambda2.f$0 = editField;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1739747668, z, addFieldDialogKt$$ExternalSyntheticLambda2, r13, 54);
                boolean zChanged = r13.changed(function0) | r13.changed(function1) | r13.changedInstance(editField);
                Function0 function0RememberedValue = r13.rememberedValue();
                if (zChanged || function0RememberedValue == Composer.Companion.getEmpty()) {
                    function0RememberedValue = new AddFieldDialogKt$$ExternalSyntheticLambda3();
                    function0RememberedValue.f$0 = function0;
                    function0RememberedValue.f$1 = function1;
                    function0RememberedValue.f$2 = editField;
                    VarHandle.storeStoreFence();
                    r13.updateRememberedValue(function0RememberedValue);
                }
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, function0RememberedValue, null, null, null, false, null, null, null, r13, 6, 508);
                z = z;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            r13.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
