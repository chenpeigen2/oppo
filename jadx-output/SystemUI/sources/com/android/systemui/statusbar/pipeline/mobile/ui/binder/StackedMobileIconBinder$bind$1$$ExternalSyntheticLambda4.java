package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.ui.text.font.FontFamily;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategyFactory;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ StackedMobileIconViewModel f$0;
    public /* synthetic */ OplusStackedMobileIconViewModelImpl f$1;
    public /* synthetic */ OplusStackedMobileIconLayoutStrategyFactory f$2;
    public /* synthetic */ SingleBindableStatusBarComposeIconView f$3;
    public /* synthetic */ SystemTypefaceHelper.ComposeFontInfo f$4;
    public /* synthetic */ FontFamily f$5;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel r0 = r10.f$0
            com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl r1 = r10.f$1
            com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategyFactory r2 = r10.f$2
            com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView r3 = r10.f$3
            com.oplusos.systemui.common.typeface.SystemTypefaceHelper$ComposeFontInfo r4 = r10.f$4
            androidx.compose.ui.text.font.FontFamily r6 = r10.f$5
            r7 = r11
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r10 = r12.intValue()
            r11 = r10 & 3
            r12 = 2
            if (r11 == r12) goto L1c
            r11 = 1
            goto L1d
        L1c:
            r11 = 0
        L1d:
            r12 = r10 & 1
            boolean r11 = r7.shouldExecute(r11, r12)
            if (r11 == 0) goto L73
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L34
            r11 = -1
            java.lang.String r12 = "com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StackedMobileIconBinder.kt:196)"
            r5 = -590955944(0xffffffffdcc6ba58, float:-4.4749546E17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r10, r11, r12)
        L34:
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            boolean r11 = r7.changedInstance(r3)
            java.lang.Object r12 = r7.rememberedValue()
            if (r11 != 0) goto L48
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L55
        L48:
            com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda5 r12 = new com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda5
            r12.<init>()
            r12.f$0 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r12)
        L55:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r10, r12)
            r10 = r4
            androidx.compose.ui.text.font.FontFamily r4 = r10.getFontFamily()
            androidx.compose.ui.text.font.FontWeight r5 = r10.getFontWeight()
            r8 = 0
            r9 = 0
            com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconKt.OplusStackedMobileIcon(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L76
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L76
        L73:
            r7.skipToGroupEnd()
        L76:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$1$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
