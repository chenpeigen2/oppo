package com.oplus.systemui.qs.detail.binder;

import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailContainerViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSDetailContainerBinder$collectAccessibilityState$1 implements Runnable {
    public /* synthetic */ View $container;
    public /* synthetic */ QSDetailContainerViewModel $viewModel;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.$container;
        view.announceForAccessibility(view.getContext().getString(R.string.accessibility_quick_settings_detail, this.$viewModel.getTitle()));
        this.$container.sendAccessibilityEvent(32);
        this.$container.requestAccessibilityFocus();
    }
}
