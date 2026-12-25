package com.android.systemui.communal.posturing.data.repository;

import android.hardware.SensorEvent;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostureDetectionAlgorithm$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ PostureDetectionAlgorithm f$1;

    public /* synthetic */ PostureDetectionAlgorithm$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return PostureDetectionAlgorithm.m5593$r8$lambda$AmIFdexaBmkgQOFhMT_xY2bR0((SensorEvent) this.f$0, this.f$1);
            default:
                return PostureDetectionAlgorithm.$r8$lambda$KMhCujsgHXsKPsbK1H8H9xFAH2E((AccelSampleBuffer) this.f$0, this.f$1);
        }
    }
}
