package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SepQSHostAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ISepTileConfigRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ISepTileConfigRepository iSepTileConfigRepository = this.f$0;
        Throwable th = (Throwable) obj;
        if (th instanceof CancellationException) {
            LogUtil.i$default(LogUtil.TAG_QS, "SepQSHostAdapter", "cancel tracking!", null, 8);
        } else if (th instanceof TimeoutCancellationException) {
            LogUtil.i$default(LogUtil.TAG_QS, "SepQSHostAdapter", "tracking timeout!", null, 8);
            ((SepUserTileConfigRepository) iSepTileConfigRepository).updateMatchedState(true);
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, "SepQSHostAdapter", "tracking finished!", null, 8);
            ((SepUserTileConfigRepository) iSepTileConfigRepository).updateMatchedState(true);
        }
        return Unit.INSTANCE;
    }
}
