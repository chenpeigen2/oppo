package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationRulesActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final NotificationRuleEditViewModel.Factory editViewModelFactory;
    private final NotificationRuleFreeformTextCreationViewModel.Factory freeformTextViewModelFactory;
    private final NotificationRulesScreen notificationRulesScreen;
    private final NotificationRulesScreenViewModel.Factory viewModelFactory;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$oyWRF2kz_tB7hHLg5myILrzsEB8(com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            r2 = r14 & 3
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == r5) goto L9
            r2 = r4
            goto La
        L9:
            r2 = r3
        La:
            r6 = r14 & 1
            boolean r2 = r13.shouldExecute(r2, r6)
            if (r2 == 0) goto L8a
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L21
            r2 = -1
            java.lang.String r6 = "com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity.onCreate.<anonymous>.<anonymous> (NotificationRulesActivity.kt:63)"
            r8 = -1185199800(0xffffffffb95b4948, float:-2.0912767E-4)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r14, r2, r6)
        L21:
            com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel$Factory r1 = r12.viewModelFactory
            r2 = r1
            com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel$Factory r1 = r12.editViewModelFactory
            r6 = r2
            com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel$Factory r2 = r12.freeformTextViewModelFactory
            boolean r8 = r13.changedInstance(r12)
            java.lang.Object r9 = r13.rememberedValue()
            if (r8 != 0) goto L3b
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L48
        L3b:
            com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity$$ExternalSyntheticLambda2 r9 = new com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity$$ExternalSyntheticLambda2
            r9.<init>()
            r9.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r9)
        L48:
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.material3.MaterialTheme r10 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r10.getColorScheme(r13, r3)
            long r10 = r3.m1155getBackground0d7_KjU()
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.BackgroundKt.m139backgroundbw27NRU$default(r8, r10)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.statusBarsPadding(r3)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(r3)
            r8 = 1098907648(0x41800000, float:16.0)
            float r8 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r8)
            r10 = 0
            r11 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m466paddingVpY3zN4$default(r3, r8, r10, r5, r11)
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r3, r10, r4, r11)
            com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesScreen r0 = r12.notificationRulesScreen
            r8 = 0
            r3 = r9
            r9 = 16
            r4 = 0
            r7 = r6
            r6 = r0
            r0 = r7
            r7 = r13
            com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesScreen.ComposeDefaultImpls.Content$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8d
        L8a:
            r13.skipToGroupEnd()
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity.$r8$lambda$oyWRF2kz_tB7hHLg5myILrzsEB8(com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesActivity, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public NotificationRulesActivity(NotificationRulesScreenViewModel.Factory factory, NotificationRuleEditViewModel.Factory factory2, NotificationRuleFreeformTextCreationViewModel.Factory factory3, NotificationRulesScreen notificationRulesScreen) {
        this.viewModelFactory = factory;
        this.editViewModelFactory = factory2;
        this.freeformTextViewModelFactory = factory3;
        this.notificationRulesScreen = notificationRulesScreen;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this, null, 3);
        finish();
        if (getUserId() != 0) {
            finish();
        }
        NotificationRulesActivity$$ExternalSyntheticLambda0 notificationRulesActivity$$ExternalSyntheticLambda0 = new NotificationRulesActivity$$ExternalSyntheticLambda0(0);
        notificationRulesActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent(this, null, ComposableLambdaKt.composableLambdaInstance(-574702638, true, notificationRulesActivity$$ExternalSyntheticLambda0));
    }
}
