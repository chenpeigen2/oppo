package com.android.systemui.bouncer.ui.composable;

import android.content.DialogInterface;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerContentKt$Dialog$1$1$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ BouncerOverlayContentViewModel.DialogViewModel $viewModel;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.$viewModel.getOnDismiss().invoke();
    }
}
