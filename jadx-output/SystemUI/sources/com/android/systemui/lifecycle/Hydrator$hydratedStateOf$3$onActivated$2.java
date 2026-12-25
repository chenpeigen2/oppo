package com.android.systemui.lifecycle;

import androidx.compose.runtime.MutableState;
import com.android.systemui.log.table.TableLogBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Hydrator$hydratedStateOf$3$onActivated$2 implements FlowCollector {
    public /* synthetic */ MutableState $mutableState;
    public /* synthetic */ String $traceName;
    public /* synthetic */ Hydrator this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Hydrator hydrator;
        TableLogBuffer tableLogBuffer;
        String str = this.$traceName;
        if (str != null && (tableLogBuffer = (hydrator = this.this$0).tableLogBuffer) != null) {
            tableLogBuffer.logChange(hydrator.traceName, str, obj != null ? obj.toString() : null);
        }
        this.$mutableState.setValue(obj);
        return Unit.INSTANCE;
    }
}
