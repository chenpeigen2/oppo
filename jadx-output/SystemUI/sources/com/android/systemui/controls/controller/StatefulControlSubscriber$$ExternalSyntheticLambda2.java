package com.android.systemui.controls.controller;

import android.service.controls.IControlsSubscription;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatefulControlSubscriber$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatefulControlSubscriber f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StatefulControlSubscriber$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return StatefulControlSubscriber.onError$lambda$2(this.f$0, (String) this.f$1);
            default:
                return StatefulControlSubscriber.onSubscribe$lambda$0(this.f$0, (IControlsSubscription) this.f$1);
        }
    }
}
