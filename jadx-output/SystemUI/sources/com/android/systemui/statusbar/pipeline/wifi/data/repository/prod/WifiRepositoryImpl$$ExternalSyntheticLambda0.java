package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.content.pm.UserInfo;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.prod.WifiRepositoryImpl;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WifiRepositoryImpl$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WifiRepositoryImpl.Companion companion = WifiRepositoryImpl.Companion;
        return Boolean.valueOf(((UserInfo) obj).id == ((UserInfo) obj2).id);
    }
}
