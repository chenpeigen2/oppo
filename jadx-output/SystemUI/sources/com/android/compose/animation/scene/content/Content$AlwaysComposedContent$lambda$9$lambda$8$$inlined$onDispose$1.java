package com.android.compose.animation.scene.content;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ RestrictedLifecycleOwner $lifecycleOwner$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$lifecycleOwner$inlined.destroy();
    }
}
