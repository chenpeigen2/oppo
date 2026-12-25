package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRuleEditKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ NotificationRuleEditViewModel f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationRuleEditViewModel notificationRuleEditViewModel = this.f$0;
        long j = this.f$1;
        PersonModel personModel = (PersonModel) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(858973898, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRuleEdit.<anonymous>.<anonymous> (NotificationRuleEdit.kt:101)");
        }
        float fMo234toDpGaN1DYA = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo234toDpGaN1DYA(j);
        boolean zChangedInstance = composer.changedInstance(notificationRuleEditViewModel);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new NotificationRuleEditKt$NotificationRuleEdit$inlineTextContent$1$1$1$1(4, notificationRuleEditViewModel, NotificationRuleEditViewModel.class, "loadContactBitmapFromUri", "loadContactBitmapFromUri(Landroid/net/Uri;Landroid/content/Context;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            composer.updateRememberedValue(objRememberedValue);
        }
        PeopleChoiceScreenKt.m6147PersonIconDzVHIIc(personModel, fMo234toDpGaN1DYA, (Function4) objRememberedValue, null, composer, iIntValue & 14, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
