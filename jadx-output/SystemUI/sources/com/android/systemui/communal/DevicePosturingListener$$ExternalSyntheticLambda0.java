package com.android.systemui.communal;

import com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DevicePosturingListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DevicePosturingListener f$0;

    public /* synthetic */ DevicePosturingListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DevicePosturingListener devicePosturingListener = this.f$0;
        switch (i) {
            case 0:
                return devicePosturingListener.wakeLockBuilder.setMaxTimeout(Duration.m11083getInWholeMillisecondsimpl(PosturingInteractor.Companion.m5596getSLIDING_WINDOW_DURATIONUwyO8pc()) * 2).setTag(DevicePosturingListener.TAG).setLevelsAndFlags(6).build();
            default:
                return devicePosturingListener.command;
        }
    }
}
