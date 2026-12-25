package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleChoiceScreenKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ NotificationRuleEditViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationRuleEditViewModel notificationRuleEditViewModel = this.f$0;
        PersonModel personModel = (PersonModel) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(866796234, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.PeopleChoiceScreen.<anonymous> (PeopleChoiceScreen.kt:65)");
        }
        float fM6144getIconSizeD9Ej5fM = EditScreenDimens.INSTANCE.m6144getIconSizeD9Ej5fM();
        boolean zChangedInstance = composer.changedInstance(notificationRuleEditViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new PeopleChoiceScreenKt$PeopleChoiceScreen$5$1$1(4, notificationRuleEditViewModel, NotificationRuleEditViewModel.class, "loadContactBitmapFromUri", "loadContactBitmapFromUri(Landroid/net/Uri;Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            composer.updateRememberedValue(objRememberedValue);
        }
        PeopleChoiceScreenKt.m6147PersonIconDzVHIIc(personModel, fM6144getIconSizeD9Ej5fM, (Function4) objRememberedValue, null, composer, (iIntValue & 14) | 48, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
