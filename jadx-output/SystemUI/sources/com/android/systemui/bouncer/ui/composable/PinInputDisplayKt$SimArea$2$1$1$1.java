package com.android.systemui.bouncer.ui.composable;

import android.content.DialogInterface;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PinInputDisplayKt$SimArea$2$1$1$1 implements DialogInterface.OnDismissListener {
    public /* synthetic */ PinBouncerViewModel $viewModel;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.$viewModel.onErrorDialogDismissed();
    }
}
