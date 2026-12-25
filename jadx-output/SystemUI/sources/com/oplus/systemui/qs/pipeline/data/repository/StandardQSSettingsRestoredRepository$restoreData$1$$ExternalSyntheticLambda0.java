package com.oplus.systemui.qs.pipeline.data.repository;

import com.oplus.systemui.qs.pipeline.data.event.QSBackupRestoreProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StandardQSSettingsRestoredRepository$restoreData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSBackupRestoreProxy f$0;
    public /* synthetic */ StandardQSSettingsRestoredRepository$restoreData$1$onRestoreData$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCallBack(this.f$1);
        return Unit.INSTANCE;
    }
}
