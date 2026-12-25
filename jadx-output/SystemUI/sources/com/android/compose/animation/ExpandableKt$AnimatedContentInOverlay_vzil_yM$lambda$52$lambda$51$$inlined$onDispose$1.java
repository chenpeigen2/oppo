package com.android.compose.animation;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExpandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ComposeView $composeViewInOverlay$inlined;
    public /* synthetic */ Function1 $onOverlayComposeViewChanged$inlined;
    public /* synthetic */ ViewGroupOverlay $overlay$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ComposeView composeView = this.$composeViewInOverlay$inlined;
        composeView.disposeComposition();
        this.$overlay$inlined.remove(composeView);
        this.$onOverlayComposeViewChanged$inlined.invoke(null);
    }
}
