package com.oplus.systemui.qs.detail.flashlight.binder;

import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.detail.flashlight.viewmodel.FlashlightDetailViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightDetailBinder$updateAccessibilityState$1 implements Runnable {
    public /* synthetic */ View $card;
    public /* synthetic */ FlashlightDetailViewModel $viewModel;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$card.isAttachedToWindow() && this.$card.isShown()) {
            this.$card.announceForAccessibility(this.$card.getContext().getString(((Boolean) this.$viewModel.getFlashlightEnabled().getValue()).booleanValue() ? R.string.notification_flashlight_hasopen : R.string.notification_flashlight_hasclose));
            this.$card.sendAccessibilityEvent(32);
            this.$card.requestAccessibilityFocus();
        }
    }
}
