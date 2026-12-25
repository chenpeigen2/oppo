package com.android.systemui.statusbar.pipeline.shared.ui.view;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@VisibleForTesting
/* loaded from: classes4.dex */
public interface SingleBindableStatusBarIconViewBinding extends ModernStatusBarViewBinding {
    int getDecorTint();

    int getIconTint();

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    /* synthetic */ boolean getShouldIconBeVisible();
}
