package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$viewModel$inlined.setState(null);
                break;
            default:
                this.$viewModel$inlined.setComposeScope(null);
                break;
        }
    }
}
