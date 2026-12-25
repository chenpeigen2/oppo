package com.android.systemui.bouncer.ui.composable;

import android.content.Context;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda48 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Context f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.android.systemui.bouncer.ui.composable.BouncerContentKt$$ExternalSyntheticLambda45, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List<BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel> list = this.f$0;
        Function0 function0 = this.f$1;
        Context context = this.f$2;
        ?? r13 = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        boolean z = 1;
        if (r13.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(552852544, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.UserSwitcherDropdownMenu.<anonymous> (BouncerContent.kt:999)");
            }
            for (BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel : list) {
                Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(Modifier.Companion, "user_switcher_item");
                BouncerContentKt$$ExternalSyntheticLambda50 bouncerContentKt$$ExternalSyntheticLambda50 = new BouncerContentKt$$ExternalSyntheticLambda50();
                bouncerContentKt$$ExternalSyntheticLambda50.f$0 = userSwitcherDropdownItemViewModel;
                bouncerContentKt$$ExternalSyntheticLambda50.f$1 = context;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1092915341, z, bouncerContentKt$$ExternalSyntheticLambda50, r13, 54);
                boolean zChanged = r13.changed(function0) | r13.changedInstance(userSwitcherDropdownItemViewModel);
                ?? RememberedValue = r13.rememberedValue();
                if (zChanged || RememberedValue == Composer.Companion.getEmpty()) {
                    RememberedValue = new BouncerContentKt$$ExternalSyntheticLambda45(z);
                    RememberedValue.f$0 = function0;
                    RememberedValue.f$1 = userSwitcherDropdownItemViewModel;
                    VarHandle.storeStoreFence();
                    r13.updateRememberedValue(RememberedValue);
                }
                BouncerContentKt$$ExternalSyntheticLambda52 bouncerContentKt$$ExternalSyntheticLambda52 = new BouncerContentKt$$ExternalSyntheticLambda52();
                bouncerContentKt$$ExternalSyntheticLambda52.f$0 = userSwitcherDropdownItemViewModel;
                VarHandle.storeStoreFence();
                AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) RememberedValue, modifierSysuiResTag, ComposableLambdaKt.rememberComposableLambda(-1320431024, z, bouncerContentKt$$ExternalSyntheticLambda52, r13, 54), null, false, null, null, null, r13, 3462, 496);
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
