package com.android.systemui.assist;

import com.android.systemui.topwindoweffects.data.repository.InvocationEffectEnabler;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AssistManager$3$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((InvocationEffectEnabler) obj).setEnabled(this.f$0);
    }
}
