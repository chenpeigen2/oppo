package com.android.systemui.window.ui;

import com.android.systemui.window.shared.model.BlurEffect;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowRootViewBinder$bind$1$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WindowRootViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.onBlurApplied((int) ((BlurEffect) obj).getRadius());
        return Unit.INSTANCE;
    }
}
