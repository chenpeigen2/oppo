package com.oplus.systemui.qs.slider;

import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.slider.OplusQsBrightnessSliderController;
import com.oplusos.systemui.common.observer.IObserverListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderController$mSuperPowerObserver$1 implements IObserverListener {
    public /* synthetic */ OplusQsBrightnessSliderController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = (OplusQsBaseToggleSliderLayout) oplusQsBrightnessSliderController.mView;
        OplusQsBrightnessSliderController.AnonymousClass1 anonymousClass1 = new OplusQsBrightnessSliderController.AnonymousClass1(1);
        anonymousClass1.this$0 = oplusQsBrightnessSliderController;
        VarHandle.storeStoreFence();
        oplusQsBaseToggleSliderLayout.post(anonymousClass1);
    }
}
