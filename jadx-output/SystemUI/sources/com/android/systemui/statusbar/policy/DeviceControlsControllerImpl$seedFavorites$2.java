package com.android.systemui.statusbar.policy;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.controls.controller.SeedResponse;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceControlsControllerImpl$seedFavorites$2 implements Consumer {
    public /* synthetic */ SharedPreferences $prefs;
    public /* synthetic */ DeviceControlsControllerImpl this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SeedResponse seedResponse = (SeedResponse) obj;
        Log.d("DeviceControlsControllerImpl", "Controls seeded: " + seedResponse);
        if (seedResponse.getAccepted()) {
            DeviceControlsControllerImpl.addPackageToSeededSet(this.$prefs, seedResponse.getPackageName());
            if (this.this$0.getPosition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() == null) {
                this.this$0.setPosition$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(7);
            }
            this.this$0.fireControlsUpdate();
            Optional<ControlsListingController> controlsListingController = this.this$0.controlsComponent.getControlsListingController();
            DeviceControlsControllerImpl deviceControlsControllerImpl = this.this$0;
            DeviceControlsControllerImpl.AnonymousClass1 anonymousClass1 = new DeviceControlsControllerImpl.AnonymousClass1(3);
            anonymousClass1.this$0 = deviceControlsControllerImpl;
            VarHandle.storeStoreFence();
            controlsListingController.ifPresent(anonymousClass1);
        }
    }
}
