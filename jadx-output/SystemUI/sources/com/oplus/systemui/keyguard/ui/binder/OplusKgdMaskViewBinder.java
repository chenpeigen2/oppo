package com.oplus.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.oplus.systemui.keyguard.oneshot.OneShotMaskCoordinator;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKgdMaskViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdMaskViewBinder {
    private static final String TAG = "OplusKgdMaskViewBinder";
    public static final OplusKgdMaskViewBinder INSTANCE = new OplusKgdMaskViewBinder();
    private static final Lazy maskCoordinator$delegate = LazyKt__LazyJVMKt.lazy(new OplusKgdMaskViewBinder$$ExternalSyntheticLambda0());

    private final OneShotMaskCoordinator getMaskCoordinator() {
        return (OneShotMaskCoordinator) maskCoordinator$delegate.getValue();
    }

    public final void bind(View view, OplusKgdMaskViewModel oplusKgdMaskViewModel) {
        if (view != null) {
            view.setAlpha(0.0f);
            view.setBackgroundColor(-16777216);
            RepeatWhenAttachedKt.repeatWhenAttached$default(view, Dispatchers.getMain().getImmediate(), new OplusKgdMaskViewBinder$bind$1$1(oplusKgdMaskViewModel, view, null), 2);
        }
        oplusKgdMaskViewModel.init();
    }
}
