package com.android.systemui.communal.ui.compose.section;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HubOnboardingSectionKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SystemUIDialogFactory f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialogFactory systemUIDialogFactory = this.f$1;
        MutableState mutableState = this.f$2;
        Function0 function0 = this.f$3;
        MutableState mutableState2 = this.f$4;
        HubOnboardingSectionKt$$ExternalSyntheticLambda2 hubOnboardingSectionKt$$ExternalSyntheticLambda2 = new HubOnboardingSectionKt$$ExternalSyntheticLambda2();
        hubOnboardingSectionKt$$ExternalSyntheticLambda2.f$0 = mutableState;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default = SystemUIDialogFactoryExtKt.m6781createBottomSheetHpu9SfQ$default(systemUIDialogFactory, null, ComposableLambdaKt.composableLambdaInstance(19620036, true, hubOnboardingSectionKt$$ExternalSyntheticLambda2), true, Dp.m4514constructorimpl(627.0f), 71);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1.$onDismiss = function0;
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1.$dismissingDueToCancel$delegate = mutableState2;
        VarHandle.storeStoreFence();
        componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default.setOnDismissListener(hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$1);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2.$dismissingDueToCancel$delegate = mutableState2;
        VarHandle.storeStoreFence();
        componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default.setOnCancelListener(hubOnboardingSectionKt$HubOnboardingBottomSheet$1$1$2$2);
        componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default.show();
        mutableState.setValue(componentSystemUIDialogM6781createBottomSheetHpu9SfQ$default);
        HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1 = new HubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1();
        hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1.$dialog$delegate$inlined = mutableState;
        VarHandle.storeStoreFence();
        return hubOnboardingSectionKt$HubOnboardingBottomSheet$lambda$12$lambda$11$$inlined$onDispose$1;
    }
}
