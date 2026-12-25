package com.android.systemui.util.kotlin;

import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LocationControllerExtKt$isLocationEnabledFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocationController f$0;
    public /* synthetic */ LocationControllerExtKt$isLocationEnabledFlow$1$locationCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((LocationControllerImpl) this.f$0).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
