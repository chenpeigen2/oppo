package com.oplus.systemui.statusbar.notification.helper;

import com.oplusos.notification.INotificationCenter;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationCenterConnectImpl$runWithRestart$2$1$1 implements Function1 {
    public /* synthetic */ Function1 $callback;
    public /* synthetic */ CancellableContinuationImpl $consumer;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$consumer.resumeWith(Result.m10817constructorimpl(this.$callback.invoke((INotificationCenter) obj)));
        return Unit.INSTANCE;
    }
}
