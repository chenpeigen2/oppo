package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final /* synthetic */ class NotificationScrollViewModel$remoteInputRowBottomBoundConsumer$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((RemoteInputInteractor) this.receiver).setRemoteInputRowBottomBound((Float) obj);
        return Unit.INSTANCE;
    }
}
