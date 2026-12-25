package com.oplus.systemui.media.seedling.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AbsMediaClient$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AbsMediaClient f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AbsMediaClient absMediaClient = this.f$0;
        if (absMediaClient.isDestroyed) {
            return Unit.INSTANCE;
        }
        boolean z = absMediaClient.getMediaData().getState() != 0 && absMediaClient.getMediaData().getDuration() > 0;
        if (absMediaClient.getMediaData().getSeekEnable() == z) {
            return Unit.INSTANCE;
        }
        absMediaClient.getMediaData().setSeekEnable(z);
        absMediaClient.dispatchMediaDataLoaded(0, "seekBarSuppressEnd");
        return Unit.INSTANCE;
    }
}
