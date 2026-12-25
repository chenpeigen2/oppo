package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.State;
import com.android.systemui.keyguard.ui.composable.elements.UnfoldTranslations;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenUpperRegionViewModel$unfoldTranslations$1 implements UnfoldTranslations {
    public State end$delegate;
    public State start$delegate;

    @Override // com.android.systemui.keyguard.ui.composable.elements.UnfoldTranslations
    public float getEnd() {
        return ((Number) this.end$delegate.getValue()).floatValue();
    }

    @Override // com.android.systemui.keyguard.ui.composable.elements.UnfoldTranslations
    public float getStart() {
        return ((Number) this.start$delegate.getValue()).floatValue();
    }
}
