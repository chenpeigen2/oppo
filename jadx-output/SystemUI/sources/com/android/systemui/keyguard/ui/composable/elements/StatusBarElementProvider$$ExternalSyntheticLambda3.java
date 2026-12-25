package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.systemui.util.Utils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(Utils.getStatusBarHeaderHeightKeyguard(this.f$0));
    }
}
