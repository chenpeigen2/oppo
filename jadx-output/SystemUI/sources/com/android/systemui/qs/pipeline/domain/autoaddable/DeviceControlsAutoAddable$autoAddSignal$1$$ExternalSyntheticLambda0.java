package com.android.systemui.qs.pipeline.domain.autoaddable;

import com.android.systemui.statusbar.policy.DeviceControlsControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeviceControlsAutoAddable$autoAddSignal$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DeviceControlsAutoAddable f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((DeviceControlsControllerImpl) this.f$0.deviceControlsController).removeCallback();
        return Unit.INSTANCE;
    }
}
