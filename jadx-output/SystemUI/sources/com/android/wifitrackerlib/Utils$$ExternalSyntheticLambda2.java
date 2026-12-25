package com.android.wifitrackerlib;

import android.content.Context;
import java.util.StringJoiner;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class Utils$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ StringJoiner f$0;
    public /* synthetic */ Context f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.add(Utils.bandToBandString(((Integer) obj).intValue(), this.f$1));
    }
}
