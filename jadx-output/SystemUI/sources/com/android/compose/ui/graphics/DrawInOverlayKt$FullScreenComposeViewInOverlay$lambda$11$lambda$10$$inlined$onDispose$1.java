package com.android.compose.ui.graphics;

import android.view.ViewGroupOverlay;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.platform.ComposeView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawInOverlayKt$FullScreenComposeViewInOverlay$lambda$11$lambda$10$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ViewGroupOverlay $overlay$inlined;
    public /* synthetic */ ComposeView $view$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$overlay$inlined.remove(this.$view$inlined);
    }
}
