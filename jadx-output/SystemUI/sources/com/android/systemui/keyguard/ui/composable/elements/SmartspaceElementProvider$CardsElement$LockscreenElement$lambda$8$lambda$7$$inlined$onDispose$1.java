package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceElementProvider$CardsElement$LockscreenElement$lambda$8$lambda$7$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ SmartspaceElementProvider$CardsElement$LockscreenElement$2$1$listener$1 $listener$inlined;
    public /* synthetic */ SmartspaceElementProvider this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.smartspaceController.removeListener(this.$listener$inlined);
    }
}
