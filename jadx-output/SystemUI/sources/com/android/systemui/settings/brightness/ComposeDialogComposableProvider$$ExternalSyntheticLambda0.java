package com.android.systemui.settings.brightness;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposeDialogComposableProvider$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComposableProvider f$0;

    public /* synthetic */ ComposeDialogComposableProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        char c = 1;
        ComposableProvider composableProvider = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-587432128, iIntValue, -1, "com.android.systemui.settings.brightness.ComposeDialogComposableProvider.setComposableBrightness.<anonymous>.<anonymous> (ComposeDialogComposableProvider.kt:38)");
                    }
                    ComposeDialogComposableProvider$$ExternalSyntheticLambda0 composeDialogComposableProvider$$ExternalSyntheticLambda0 = new ComposeDialogComposableProvider$$ExternalSyntheticLambda0(c == true ? 1 : 0);
                    composeDialogComposableProvider$$ExternalSyntheticLambda0.f$0 = composableProvider;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(42777610, true, composeDialogComposableProvider$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(42777610, iIntValue, -1, "com.android.systemui.settings.brightness.ComposeDialogComposableProvider.setComposableBrightness.<anonymous>.<anonymous>.<anonymous> (ComposeDialogComposableProvider.kt:38)");
                    }
                    composableProvider.ProvideComposableContent(composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
