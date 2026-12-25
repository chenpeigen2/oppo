package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.statusbar.phone.KeyguardBypassController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardBypassController f$0;
    public /* synthetic */ DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregisterOnBypassStateChangedListener(this.f$1);
        return Unit.INSTANCE;
    }
}
