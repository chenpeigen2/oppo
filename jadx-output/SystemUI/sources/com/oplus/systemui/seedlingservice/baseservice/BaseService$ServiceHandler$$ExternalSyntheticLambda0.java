package com.oplus.systemui.seedlingservice.baseservice;

import android.os.Bundle;
import android.os.Message;
import com.oplus.systemui.seedlingservice.baseservice.BaseService;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BaseService$ServiceHandler$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BaseService$ServiceHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return BaseService.ServiceHandler.handleMessage$lambda$0((Message) obj);
            default:
                return BaseService.ServiceHandler.handleMessage$lambda$1((Bundle) obj);
        }
    }
}
