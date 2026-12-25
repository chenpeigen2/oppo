package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableState mutableState = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(19620036, iIntValue, -1, "com.android.systemui.communal.ui.compose.section.HubOnboardingBottomSheet.<anonymous>.<anonymous>.<anonymous> (HubOnboardingSection.kt:107)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Object obj4 = objRememberedValue;
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            HubOnboardingSectionKt$$ExternalSyntheticLambda3 hubOnboardingSectionKt$$ExternalSyntheticLambda3 = new HubOnboardingSectionKt$$ExternalSyntheticLambda3();
            hubOnboardingSectionKt$$ExternalSyntheticLambda3.f$0 = mutableState;
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(hubOnboardingSectionKt$$ExternalSyntheticLambda3);
            obj4 = hubOnboardingSectionKt$$ExternalSyntheticLambda3;
        }
        HubOnboardingSectionKt.HubOnboardingBottomSheetContent((Function0) obj4, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
