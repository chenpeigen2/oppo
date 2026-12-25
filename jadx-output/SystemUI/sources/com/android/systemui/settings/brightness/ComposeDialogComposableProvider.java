package com.android.systemui.settings.brightness;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposeDialogComposableProvider {
    public static final ComposeDialogComposableProvider INSTANCE = new ComposeDialogComposableProvider();

    public final void setComposableBrightness(ComposeView composeView, ComposableProvider composableProvider) {
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        ComposeDialogComposableProvider$$ExternalSyntheticLambda0 composeDialogComposableProvider$$ExternalSyntheticLambda0 = new ComposeDialogComposableProvider$$ExternalSyntheticLambda0(0);
        composeDialogComposableProvider$$ExternalSyntheticLambda0.f$0 = composableProvider;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-587432128, true, composeDialogComposableProvider$$ExternalSyntheticLambda0));
    }
}
