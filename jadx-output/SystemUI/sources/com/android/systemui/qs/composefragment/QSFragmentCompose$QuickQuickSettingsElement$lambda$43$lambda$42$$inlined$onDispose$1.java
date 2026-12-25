package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ QSFragmentCompose this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.qqsVisible.setValue(Boolean.FALSE);
    }
}
