package com.oplus.systemui.statusbar.notification.flashlight.seeding;

import android.os.Bundle;
import android.os.RemoteException;
import com.oplus.systemui.seedlingservice.flashlight.FlashlightTip;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FlashlightSeedling$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws RemoteException {
        FlashlightTip.INSTANCE.handleClick((Bundle) obj);
        return Unit.INSTANCE;
    }
}
