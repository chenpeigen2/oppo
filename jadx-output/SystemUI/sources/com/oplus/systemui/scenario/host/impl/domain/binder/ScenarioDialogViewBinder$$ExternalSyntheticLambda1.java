package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ PrivacyScenarioDialogViewModel f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ScenarioAssistantNavigation scenarioAssistantNavigation = (ScenarioAssistantNavigation) this.f$0;
                PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel = this.f$1;
                View view = (View) this.f$2;
                View view2 = (View) this.f$3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1205875872, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.bind.<anonymous>.<anonymous> (ScenarioDialogViewBinder.kt:234)");
                    }
                    ScenarioDialogViewBinder scenarioDialogViewBinder = ScenarioDialogViewBinder.INSTANCE;
                    ScenarioDialogViewBinder$$ExternalSyntheticLambda2 scenarioDialogViewBinder$$ExternalSyntheticLambda2 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda2(0);
                    scenarioDialogViewBinder$$ExternalSyntheticLambda2.f$0 = view;
                    scenarioDialogViewBinder$$ExternalSyntheticLambda2.f$1 = view2;
                    VarHandle.storeStoreFence();
                    scenarioDialogViewBinder.DialogTheme(scenarioAssistantNavigation, privacyScenarioDialogViewModel, ComposableLambdaKt.rememberComposableLambda(-1248263468, true, scenarioDialogViewBinder$$ExternalSyntheticLambda2, composer, 54), composer, 4480);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ((ScenarioDialogViewBinder) this.f$0).DialogTheme((ViewDialogNavigation) this.f$2, this.f$1, (Function2) this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(4481));
                break;
        }
        return Unit.INSTANCE;
    }
}
