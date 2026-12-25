package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.CaptioningManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CaptioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CaptioningManager f$0;
    public /* synthetic */ CaptioningRepositoryImpl$captioningModel$2$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCaptioningChangeListener(this.f$1);
        return Unit.INSTANCE;
    }
}
