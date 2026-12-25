package com.android.systemui.common.ui.view;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TouchHandlingView$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        int i = TouchHandlingView.$r8$clinit;
        return Long.valueOf(ViewConfiguration.get(context).getLongPressTimeoutMillis());
    }
}
