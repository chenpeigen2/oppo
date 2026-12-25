package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.dreams.DreamOverlayContainerViewController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerlessScrimController$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ ShadeExpansionChangeEvent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DreamOverlayContainerViewController.m5735$$Nest$mupdateTransitionState(((DreamOverlayContainerViewController.AnonymousClass1) obj).this$0, this.f$0.getFraction());
    }
}
