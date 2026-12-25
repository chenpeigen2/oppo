package com.android.systemui.statusbar.ui.viewmodel;

import com.android.internal.view.AppearanceRegion;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarRegionSamplingViewModel$endSideSampledAppearanceRegion$1$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ProducerScope producerScope = this.f$0;
        AppearanceRegion appearanceRegion = (AppearanceRegion) obj;
        switch (i) {
            case 0:
                producerScope.mo11133trySendJP2dKIU(appearanceRegion);
                break;
            default:
                producerScope.mo11133trySendJP2dKIU(appearanceRegion);
                break;
        }
        return Unit.INSTANCE;
    }
}
