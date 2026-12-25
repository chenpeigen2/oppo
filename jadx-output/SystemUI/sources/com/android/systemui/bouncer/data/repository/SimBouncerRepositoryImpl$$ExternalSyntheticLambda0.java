package com.android.systemui.bouncer.data.repository;

import android.content.BroadcastReceiver;
import android.content.res.Resources;
import com.android.systemui.R;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SimBouncerRepositoryImpl$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Resources f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Resources resources = this.f$0;
        if (((BroadcastReceiver) obj2).getResultCode() != 0) {
            return resources.getString(R.string.error_disable_esim_msg);
        }
        return null;
    }
}
