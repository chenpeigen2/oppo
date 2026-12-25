package com.android.systemui.keyguard.ui.view;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DeviceEntryIconView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        int i = DeviceEntryIconView.$r8$clinit;
        return Long.valueOf(ViewConfiguration.get(context).getLongPressTimeoutMillis());
    }
}
