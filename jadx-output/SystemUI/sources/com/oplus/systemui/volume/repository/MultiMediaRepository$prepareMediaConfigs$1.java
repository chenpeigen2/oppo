package com.oplus.systemui.volume.repository;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiMediaRepository$prepareMediaConfigs$1 implements Runnable {
    public /* synthetic */ Function0 $onComplete;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MultiMediaRepository$prepareMediaConfigs$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((MultiMediaRepository$$ExternalSyntheticLambda0) this.$onComplete).invoke();
                break;
            default:
                Function0 function0 = this.$onComplete;
                if (function0 != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}
