package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.input.key.KeyEvent;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalTouchableSurfaceKt$CommunalTouchableSurface$4$1 implements Function1 {
    public /* synthetic */ CommunalViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((KeyEvent) obj).getClass();
        this.$viewModel.signalUserInteraction();
        return Boolean.FALSE;
    }
}
