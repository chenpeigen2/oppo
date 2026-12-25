package com.android.systemui.broadcast;

import android.content.Intent;
import android.os.UserHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BroadcastSender$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BroadcastSender f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BroadcastSender$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return BroadcastSender.$r8$lambda$6mvxk6Ca3PFjTRXqROXgwRMgCU8(this.f$0, this.f$1, (String) this.f$2);
            default:
                return BroadcastSender.$r8$lambda$wmC0KhqPWx5Z1epTrENtPzKN5Y0(this.f$0, this.f$1, (UserHandle) this.f$2);
        }
    }
}
