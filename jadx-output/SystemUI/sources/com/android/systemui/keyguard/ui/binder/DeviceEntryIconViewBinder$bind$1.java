package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.plugins.FalsingManager;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryIconViewBinder$bind$1 implements TouchHandlingView.Listener {
    public /* synthetic */ CoroutineScope $applicationScope;
    public /* synthetic */ FalsingManager $falsingManager;
    public /* synthetic */ DeviceEntryIconViewModel $viewModel;

    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
    public /* bridge */ /* synthetic */ void onDoubleTapDetected(View view) {
        super.onDoubleTapDetected(view);
    }

    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
    public final void onLongPressDetected(View view, int i, int i2) {
        if (this.$falsingManager.isFalseLongTap(1)) {
            Log.d("DeviceEntryIconViewBinder", "Long press rejected because it is not a11yAction and it is a falseLongTap");
        } else {
            CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new DeviceEntryIconViewBinder$bind$1$onLongPressDetected$1(view, this.$viewModel, null), 7);
        }
    }

    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
    public /* bridge */ /* synthetic */ void onSingleTapDetected(View view, int i, int i2) {
        super.onSingleTapDetected(view, i, i2);
    }
}
