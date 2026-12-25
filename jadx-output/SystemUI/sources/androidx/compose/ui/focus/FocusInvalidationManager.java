package androidx.compose.ui.focus;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.node.Owner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FocusInvalidationManager {
    private final FocusOwner focusOwner;
    public boolean isInvalidationScheduled;
    private final Owner owner;
    private final MutableScatterSet focusTargetNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet focusEventNodes = ScatterSetKt.mutableScatterSetOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.focus.FocusInvalidationManager$scheduleInvalidation$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FocusInvalidationManager.access$invalidateNodes((FocusInvalidationManager) this.receiver);
            return Unit.INSTANCE;
        }
    }

    public FocusInvalidationManager(FocusOwner focusOwner, Owner owner) {
        this.focusOwner = focusOwner;
        this.owner = owner;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$invalidateNodes(androidx.compose.ui.focus.FocusInvalidationManager r21) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusInvalidationManager.access$invalidateNodes(androidx.compose.ui.focus.FocusInvalidationManager):void");
    }

    public final void scheduleInvalidation() {
        if (this.isInvalidationScheduled) {
            return;
        }
        this.owner.registerOnEndApplyChangesListener(new AnonymousClass1(0, this, FocusInvalidationManager.class, "invalidateNodes", "invalidateNodes()V", 0));
        this.isInvalidationScheduled = true;
    }

    public final void scheduleInvalidation(FocusEventModifierNode focusEventModifierNode) {
        if (this.focusEventNodes.add(focusEventModifierNode)) {
            scheduleInvalidation();
        }
    }

    public final void scheduleInvalidation(FocusTargetNode focusTargetNode) {
        if (this.focusTargetNodes.add(focusTargetNode)) {
            scheduleInvalidation();
        }
    }
}
