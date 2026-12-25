package com.oplus.systemui.volume.utils.effect;

import android.content.Context;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeMaterialEffectObserver {
    public static final OplusVolumeMaterialEffectObserver INSTANCE = new OplusVolumeMaterialEffectObserver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.utils.effect.OplusVolumeMaterialEffectObserver$register$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runnable $registerBlurLightGate;
        public /* synthetic */ Runnable $registerSpotLightGate;
        public /* synthetic */ OplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1 $unregisterSuperPower;

        @Override // java.lang.Runnable
        public final void run() {
            this.$unregisterSuperPower.run();
            this.$registerBlurLightGate.run();
            this.$registerSpotLightGate.run();
        }
    }

    public static final Runnable register(Context context, Runnable runnable, Runnable runnable2) {
        OplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1 oplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1 = new OplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1();
        oplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1.$onBlurLightChanged = runnable;
        oplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1.$onSpotLightChanged = runnable2;
        VarHandle.storeStoreFence();
        OplusVolumeMaterialEffectObserver$register$superPowerListener$1 oplusVolumeMaterialEffectObserver$register$superPowerListener$1 = new OplusVolumeMaterialEffectObserver$register$superPowerListener$1();
        oplusVolumeMaterialEffectObserver$register$superPowerListener$1.$onBaseConditionChanged = oplusVolumeMaterialEffectObserver$register$onBaseConditionChanged$1;
        VarHandle.storeStoreFence();
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(oplusVolumeMaterialEffectObserver$register$superPowerListener$1);
        OplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1 oplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1 = new OplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1();
        oplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1.$superPowerListener = oplusVolumeMaterialEffectObserver$register$superPowerListener$1;
        VarHandle.storeStoreFence();
        Runnable runnableRegisterEnableStateObserver = OplusVolumeBlurLightGate.registerEnableStateObserver(context, runnable);
        Runnable runnableRegisterEnableStateObserver2 = OplusVolumeSpotLightGate.registerEnableStateObserver(context, runnable2);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$unregisterSuperPower = oplusVolumeMaterialEffectObserver$register$unregisterSuperPower$1;
        anonymousClass1.$registerBlurLightGate = runnableRegisterEnableStateObserver;
        anonymousClass1.$registerSpotLightGate = runnableRegisterEnableStateObserver2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
