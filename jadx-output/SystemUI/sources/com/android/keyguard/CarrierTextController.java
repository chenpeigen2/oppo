package com.android.keyguard;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CarrierTextController extends ViewController {
    public final AnonymousClass1 mCarrierTextCallback;
    public final CarrierTextManager mCarrierTextManager;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.CarrierTextController$1, reason: invalid class name */
    public final class AnonymousClass1 implements CarrierTextManager.CarrierTextCallback {
    }

    public CarrierTextController(CarrierText carrierText, CarrierTextManager.Builder builder, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        super(carrierText);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        VarHandle.storeStoreFence();
        this.mCarrierTextCallback = anonymousClass1;
        this.mCarrierTextManager = builder.setShowAirplaneMode(carrierText.getShowAirplaneMode()).setShowMissingSim(carrierText.getShowMissingSim()).setDebugLocationString(carrierText.getDebugLocation()).build();
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
    }

    @Override // com.android.systemui.util.ViewController
    public void onInit() {
        ((CarrierText) this.mView).setSelected(this.mKeyguardUpdateMonitor.mDeviceInteractive);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        this.mCarrierTextManager.setListening(this.mCarrierTextCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        this.mCarrierTextManager.setListening(null);
    }
}
