package com.android.systemui.cursorposition.data.repository;

import android.os.Handler;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleDisplayCursorPositionRepositoryImpl implements SingleDisplayCursorPositionRepository {
    private static final String TAG = "CursorPositionPerDisplayRepositoryImpl";
    private final Handler backgroundHandler;
    private final Flow cursorPositions;
    private final InputMonitorBuilder inputMonitorBuilder;
    private final InputEventListenerBuilder listenerBuilder;
    private ProducerScope scope;
    public static final Companion Companion = new Companion();
    private static final InputMonitorBuilder defaultInputMonitorBuilder = SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1.INSTANCE;
    private static final InputEventListenerBuilder defaultInputEventListenerBuilder = SingleDisplayCursorPositionRepositoryImpl$Companion$defaultInputMonitorBuilder$1.INSTANCE$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final InputEventListenerBuilder getDefaultInputEventListenerBuilder() {
            return SingleDisplayCursorPositionRepositoryImpl.defaultInputEventListenerBuilder;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SingleDisplayCursorPositionRepositoryImpl create(int i, InputEventListenerBuilder inputEventListenerBuilder, InputMonitorBuilder inputMonitorBuilder);
    }

    public SingleDisplayCursorPositionRepositoryImpl(int i, Handler handler, InputEventListenerBuilder inputEventListenerBuilder, InputMonitorBuilder inputMonitorBuilder) {
        this.backgroundHandler = handler;
        this.listenerBuilder = inputEventListenerBuilder;
        this.inputMonitorBuilder = inputMonitorBuilder;
        this.cursorPositions = FlowKt.m11148catch(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$1(this, i, null)), HandlerDispatcherKt.from(handler, null)), new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(i, null));
    }

    public final void destroy() {
        ProducerScope producerScope = this.scope;
        if (producerScope != null) {
            producerScope.close(null);
        }
    }

    @Override // com.android.systemui.cursorposition.data.repository.SingleDisplayCursorPositionRepository
    public Flow getCursorPositions() {
        return this.cursorPositions;
    }
}
