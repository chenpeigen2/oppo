package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.KairosNetwork;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KairosActivatableKt {
    public static final Object activateIn(KairosActivatable kairosActivatable, KairosNetwork kairosNetwork, Continuation continuation) {
        KairosActivatableKt$$ExternalSyntheticLambda0 kairosActivatableKt$$ExternalSyntheticLambda0 = new KairosActivatableKt$$ExternalSyntheticLambda0();
        kairosActivatableKt$$ExternalSyntheticLambda0.f$0 = kairosActivatable;
        VarHandle.storeStoreFence();
        Object objActivateSpec = kairosNetwork.activateSpec(null, kairosActivatableKt$$ExternalSyntheticLambda0, continuation);
        return objActivateSpec == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateSpec : Unit.INSTANCE;
    }

    public static final <T extends KairosActivatable> T activated(BuildScope buildScope, KairosActivatableFactory kairosActivatableFactory) {
        T t = (T) kairosActivatableFactory.create(buildScope);
        t.activate(buildScope);
        return t;
    }
}
