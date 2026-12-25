package androidx.compose.ui.node;

import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OwnerSnapshotObserver {
    private final SnapshotStateObserver observer;
    private final Function1 onCommitAffectingLookaheadMeasure = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookaheadMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                LayoutNode.requestLookaheadRemeasure$ui$default(layoutNode, false, 7);
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingMeasure = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                LayoutNode.requestRemeasure$ui$default(layoutNode, false, 7);
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingSemantics = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingSemantics$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                layoutNode.invalidateSemantics$ui();
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingLayout = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                layoutNode.requestRelayout$ui(false);
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingLayoutModifier = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                layoutNode.requestRelayout$ui(false);
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingLayoutModifierInLookahead = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifierInLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                layoutNode.requestLookaheadRelayout$ui(false);
            }
            return Unit.INSTANCE;
        }
    };
    private final Function1 onCommitAffectingLookahead = new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLookahead$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (layoutNode.isAttached$1()) {
                layoutNode.requestLookaheadRelayout$ui(false);
            }
            return Unit.INSTANCE;
        }
    };

    public OwnerSnapshotObserver(Function1 function1) {
        this.observer = new SnapshotStateObserver(function1);
    }

    public final void clear$ui(Object obj) {
        this.observer.clear(obj);
    }

    public final void clearInvalidObservations$ui() {
        this.observer.clearIf(new Function1() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(!((OwnerScope) obj).isValidOwnerScope());
            }
        });
    }

    public final void observeLayoutModifierSnapshotReads$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingLayoutModifier, function0);
    }

    public final void observeLayoutModifierSnapshotReadsAffectingLookahead$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingLayoutModifierInLookahead, function0);
    }

    public final void observeLayoutSnapshotReads$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingLayout, function0);
    }

    public final void observeLayoutSnapshotReadsAffectingLookahead$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingLookahead, function0);
    }

    public final void observeMeasureSnapshotReads$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingMeasure, function0);
    }

    public final void observeMeasureSnapshotReadsAffectingLookahead$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingLookaheadMeasure, function0);
    }

    public final <T extends OwnerScope> void observeReads$ui(T t, Function1 function1, Function0 function0) {
        this.observer.observeReads(t, function1, function0);
    }

    public final void observeSemanticsReads$ui(LayoutNode layoutNode, Function0 function0) {
        this.observer.observeReads(layoutNode, this.onCommitAffectingSemantics, function0);
    }

    public final void startObserving$ui() {
        this.observer.start();
    }

    public final void stopObserving$ui() {
        this.observer.stop();
        this.observer.clear();
    }
}
