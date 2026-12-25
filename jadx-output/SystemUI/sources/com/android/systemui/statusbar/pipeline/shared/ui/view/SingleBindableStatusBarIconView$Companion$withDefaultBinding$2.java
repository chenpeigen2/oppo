package com.android.systemui.statusbar.pipeline.shared.ui.view;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SingleBindableStatusBarIconView$Companion$withDefaultBinding$2 implements SingleBindableStatusBarIconViewBinding {
    public /* synthetic */ MutableStateFlow $decorTint;
    public /* synthetic */ MutableStateFlow $iconTint;
    public /* synthetic */ Ref$BooleanRef $isCollecting;
    public /* synthetic */ Function0 $shouldBeVisible;
    public /* synthetic */ MutableStateFlow $visibilityState;

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconViewBinding
    public int getDecorTint() {
        return ((Number) this.$decorTint.getValue()).intValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconViewBinding
    public int getIconTint() {
        return ((Number) this.$iconTint.getValue()).intValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconViewBinding, com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public boolean getShouldIconBeVisible() {
        return ((Boolean) this.$shouldBeVisible.invoke()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final boolean isCollecting() {
        return this.$isCollecting.element;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onDecorTintChanged(int i) {
        this.$decorTint.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onIconTintChanged(int i, int i2) {
        this.$iconTint.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onVisibilityStateChanged(int i) {
        this.$visibilityState.setValue(Integer.valueOf(i));
    }
}
