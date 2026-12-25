package com.android.systemui.bouncer.ui.composable;

import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerOverlayKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BouncerOverlayContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        BouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1 bouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1 = new BouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1();
        bouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1.$viewModel$inlined = bouncerOverlayContentViewModel;
        VarHandle.storeStoreFence();
        return bouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1;
    }
}
