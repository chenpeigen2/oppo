package com.android.app.displaylib;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PerDisplayInstanceRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PerDisplayInstanceRepositoryImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return PerDisplayInstanceRepositoryImpl.$r8$lambda$iucwqeRFaHSeGgvzYJXzbsvm8uk(this.f$0, this.f$1);
            case 1:
                PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl = this.f$0;
                Integer num = (Integer) this.f$1;
                return perDisplayInstanceRepositoryImpl.getDebugName() + " creating instance for displayId=" + num;
            default:
                PerDisplayInstanceRepositoryImpl perDisplayInstanceRepositoryImpl2 = this.f$0;
                Integer num2 = (Integer) this.f$1;
                PerDisplayInstanceProvider perDisplayInstanceProvider = perDisplayInstanceRepositoryImpl2.instanceProvider;
                num2.getClass();
                return perDisplayInstanceProvider.createInstance(num2.intValue());
        }
    }
}
