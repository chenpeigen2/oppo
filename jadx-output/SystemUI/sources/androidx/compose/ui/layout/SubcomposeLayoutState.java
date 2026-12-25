package androidx.compose.ui.layout;

import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ShouldPauseCallback;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SubcomposeLayoutState {
    private LayoutNodeSubcompositionsState _state;
    private final SubcomposeSlotReusePolicy slotReusePolicy;
    private final Function2 setRoot = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            LayoutNode layoutNode = (LayoutNode) obj;
            SubcomposeLayoutState subcomposeLayoutState = this.this$0;
            LayoutNodeSubcompositionsState subcompositionsState$ui = layoutNode.getSubcompositionsState$ui();
            if (subcompositionsState$ui == null) {
                subcompositionsState$ui = new LayoutNodeSubcompositionsState(layoutNode, this.this$0.slotReusePolicy);
                layoutNode.setSubcompositionsState$ui(subcompositionsState$ui);
            }
            subcomposeLayoutState._state = subcompositionsState$ui;
            this.this$0.getState().makeSureStateIsConsistent();
            this.this$0.getState().setSlotReusePolicy(this.this$0.slotReusePolicy);
            return Unit.INSTANCE;
        }
    };
    private final Function2 setCompositionContext = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            this.this$0.getState().setCompositionContext((CompositionContext) obj2);
            return Unit.INSTANCE;
        }
    };
    private final Function2 setMeasurePolicy = new Function2() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
        {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((LayoutNode) obj).setMeasurePolicy(this.this$0.getState().createMeasurePolicy((Function2) obj2));
            return Unit.INSTANCE;
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PausedPrecomposition {
        PrecomposedSlotHandle apply();

        void cancel();

        boolean isComplete();

        boolean resume(ShouldPauseCallback shouldPauseCallback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PrecomposedSlotHandle {
        void dispose();

        default int getPlaceablesCount() {
            return 0;
        }

        /* renamed from: getSize-YEO4UFw */
        default long mo3838getSizeYEO4UFw(int i) {
            return IntSize.Companion.m4577getZeroYbymL2g();
        }

        /* renamed from: premeasure-0kLqBqw */
        default void mo3839premeasure0kLqBqw(int i, long j) {
        }

        default void traverseDescendants(Object obj, Function1 function1) {
        }
    }

    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.slotReusePolicy = subcomposeSlotReusePolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutNodeSubcompositionsState getState() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this._state;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        Path$$ExternalSyntheticBUOutline0.m("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }

    public final PausedPrecomposition createPausedPrecomposition(Object obj, Function2 function2) {
        return getState().precomposePaused(obj, function2);
    }

    public final void forceRecomposeChildren$ui() {
        getState().forceRecomposeChildren();
    }

    public final Function2 getSetCompositionContext$ui() {
        return this.setCompositionContext;
    }

    public final Function2 getSetMeasurePolicy$ui() {
        return this.setMeasurePolicy;
    }

    public final Function2 getSetRoot$ui() {
        return this.setRoot;
    }

    public final PrecomposedSlotHandle precompose(Object obj, Function2 function2) {
        return getState().precompose(obj, function2);
    }
}
