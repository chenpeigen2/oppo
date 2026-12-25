package com.android.systemui.display.domain.interactor;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DisplayStateInteractorImpl$isFolded$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.f$0, bool, "DisplayStateInteractor", KeyguardLogger$$ExternalSyntheticOutline0.m("Error sending fold state update to ", bool.booleanValue()));
        return Unit.INSTANCE;
    }
}
