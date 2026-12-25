package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.oplus.systemui.qs.base.scenario.PrivacyScenarioCapsuleViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScenarioCapsuleViewBinder$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                PrivacyScenarioCapsuleViewModel privacyScenarioCapsuleViewModel = (PrivacyScenarioCapsuleViewModel) this.f$0;
                ViewGroup viewGroup = (ViewGroup) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1972221644, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.bind.<anonymous>.<anonymous> (ScenarioCapsuleViewBinder.kt:187)");
                    }
                    ScenarioCapsuleViewBinder scenarioCapsuleViewBinder = ScenarioCapsuleViewBinder.INSTANCE;
                    ScenarioCapsuleViewBinder$$ExternalSyntheticLambda6 scenarioCapsuleViewBinder$$ExternalSyntheticLambda6 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda6(0);
                    scenarioCapsuleViewBinder$$ExternalSyntheticLambda6.f$0 = viewGroup;
                    VarHandle.storeStoreFence();
                    scenarioCapsuleViewBinder.CapsuleDecorProvider(privacyScenarioCapsuleViewModel, ComposableLambdaKt.rememberComposableLambda(474498581, true, scenarioCapsuleViewBinder$$ExternalSyntheticLambda6, composer, 54), composer, 560);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((ScenarioCapsuleViewBinder) this.f$0).SyncHostVisibility((View) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(65));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((ScenarioCapsuleViewBinder) this.f$0).CapsuleBackground((Modifier) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(71));
                break;
            default:
                ((Integer) obj2).getClass();
                ((ScenarioCapsuleViewBinder) this.f$0).FirstLaunchProvider((Function2) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(71));
                break;
        }
        return Unit.INSTANCE;
    }
}
