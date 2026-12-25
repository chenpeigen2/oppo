package com.android.systemui.keyguard.ui.composable.elements;

import android.view.View;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.IntOffset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceElementProvider$Companion$LookaheadAndroidView$listener$1$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ MutableState $lookaheadInvalidationTrigger$delegate;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.$lookaheadInvalidationTrigger$delegate.setValue(IntOffset.m4547boximpl((view.getWidth() << 32) | (view.getHeight() & 4294967295L)));
    }
}
