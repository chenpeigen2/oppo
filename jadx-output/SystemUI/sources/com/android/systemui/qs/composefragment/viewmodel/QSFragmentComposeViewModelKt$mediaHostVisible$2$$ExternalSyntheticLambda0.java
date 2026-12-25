package com.android.systemui.qs.composefragment.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        producerScope.mo11133trySendJP2dKIU(bool);
        return Unit.INSTANCE;
    }
}
