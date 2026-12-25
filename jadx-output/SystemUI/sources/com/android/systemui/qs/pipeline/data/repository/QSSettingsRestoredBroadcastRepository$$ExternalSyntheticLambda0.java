package com.android.systemui.qs.pipeline.data.repository;

import android.content.BroadcastReceiver;
import android.content.Intent;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class QSSettingsRestoredBroadcastRepository$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = QSSettingsRestoredBroadcastRepository.$r8$clinit;
        return TuplesKt.to((Intent) obj, Integer.valueOf(((BroadcastReceiver) obj2).getSendingUserId()));
    }
}
