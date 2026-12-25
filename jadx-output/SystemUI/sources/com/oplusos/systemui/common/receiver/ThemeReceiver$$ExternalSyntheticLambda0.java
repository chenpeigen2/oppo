package com.oplusos.systemui.common.receiver;

import com.oplusos.systemui.common.receiver.ThemeReceiver;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeReceiver$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ThemeReceiver themeReceiver = new ThemeReceiver();
        ThemeReceiver.AnonymousClass1 anonymousClass1 = new ThemeReceiver.AnonymousClass1();
        anonymousClass1.this$0 = themeReceiver;
        VarHandle.storeStoreFence();
        themeReceiver.addListener(anonymousClass1);
        themeReceiver.addListener(new ThemeReceiver.AnonymousClass2());
        return themeReceiver;
    }
}
