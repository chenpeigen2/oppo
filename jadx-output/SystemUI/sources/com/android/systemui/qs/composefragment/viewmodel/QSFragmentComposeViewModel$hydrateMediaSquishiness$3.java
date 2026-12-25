package com.android.systemui.qs.composefragment.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentComposeViewModel$hydrateMediaSquishiness$3 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentComposeViewModel this$0;

    public /* synthetic */ QSFragmentComposeViewModel$hydrateMediaSquishiness$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.getQsMediaHost().setSquishFraction(((Number) obj).floatValue());
                break;
            case 1:
                QSFragmentComposeViewModelKt.access$applyDisappearParameters(this.this$0.getQqsMediaHost(), ((Boolean) obj).booleanValue());
                break;
            case 2:
                QSFragmentComposeViewModelKt.access$applyDisappearParameters(this.this$0.getQsMediaHost(), ((Boolean) obj).booleanValue());
                break;
            case 3:
                this.this$0.getQqsMediaHost().setExpansion(((Number) obj).floatValue());
                break;
            default:
                this.this$0.squishinessInteractor.setSquishinessValue(((Number) obj).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
