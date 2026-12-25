package com.oplus.systemui.privacy.dialog;

import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSPrivacyDialogController$callBack$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Intent f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        Bundle extras = this.f$0.getExtras();
        return str + "=" + (extras != null ? extras.get(str) : null);
    }
}
