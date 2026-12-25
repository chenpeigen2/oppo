package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepository;
import dagger.Lazy;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Lazy f$0;
    public /* synthetic */ DeviceEntryFaceAuthStatusInteractor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Lazy lazy = this.f$0;
        DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor = this.f$1;
        return FlowKt.stateIn(FlowKt.flow(new DeviceEntryFaceAuthStatusInteractor$authenticationStatus_delegate$lambda$1$$inlined$transform$1(((DeviceEntryFaceAuthRepository) lazy.get()).mo5709getAuthenticationStatus(), null, deviceEntryFaceAuthStatusInteractor)), deviceEntryFaceAuthStatusInteractor.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }
}
