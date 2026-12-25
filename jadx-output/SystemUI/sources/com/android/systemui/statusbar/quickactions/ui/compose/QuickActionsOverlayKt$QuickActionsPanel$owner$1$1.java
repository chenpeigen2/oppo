package com.android.systemui.statusbar.quickactions.ui.compose;

import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.lifecycle.Lifecycle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActionsOverlayKt$QuickActionsPanel$owner$1$1 implements OnBackPressedDispatcherOwner {
    public Lifecycle lifecycle;
    public OnBackPressedDispatcher onBackPressedDispatcher;

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }
}
