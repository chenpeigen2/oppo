package com.android.systemui.ambient.lowlight.dagger;

import com.android.systemui.ambient.lowlight.dagger.AmbientSuppressionComponent;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AmbientLowLightModule {
    public static final AmbientLowLightModule INSTANCE = new AmbientLowLightModule();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ambient.lowlight.dagger.AmbientLowLightModule$providesDreamOffLowLightActionEntry$1, reason: invalid class name */
    public final class AnonymousClass1 implements Provider {
        public /* synthetic */ AmbientSuppressionComponent.Factory $factory;

        @Override // javax.inject.Provider, jakarta.inject.Provider
        public final ExclusiveActivatable get() {
            return this.$factory.create(1).getLowLightAction();
        }
    }

    public final LowLightActionEntry providesDreamOffLowLightActionEntry(AmbientSuppressionComponent.Factory factory) {
        LowLightDisplayBehavior lowLightDisplayBehavior = LowLightDisplayBehavior.NO_DREAM;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$factory = factory;
        VarHandle.storeStoreFence();
        return new LowLightActionEntry(lowLightDisplayBehavior, anonymousClass1);
    }
}
