package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.util.kotlin.Quint;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Quint quint = (Quint) obj;
        return Boolean.valueOf(!((Boolean) quint.first).booleanValue() && ((Boolean) quint.second).booleanValue());
    }
}
