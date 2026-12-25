package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.OnLayoutRectChangedModifierKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.spatial.ThrottledCallbacks;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AwaitFirstLayoutModifier extends ModifierNodeElement {
    private Node attachedNode;
    private CompletableDeferred lock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Node extends Modifier.Node {
        private DelegatableNode.RegistrationHandle handle;

        /* renamed from: $r8$lambda$Ny8QWH-K7DwdK5qK2HXCkONrsHw, reason: not valid java name */
        public static Unit m570$r8$lambda$Ny8QWHK7DwdK5qK2HXCkONrsHw(Node node, AwaitFirstLayoutModifier awaitFirstLayoutModifier) {
            DelegatableNode.RegistrationHandle registrationHandle = node.handle;
            if (registrationHandle != null) {
                ((ThrottledCallbacks.Entry) registrationHandle).unregister();
            }
            node.handle = null;
            CompletableDeferred completableDeferred = awaitFirstLayoutModifier.lock;
            if (completableDeferred != null) {
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
            }
            awaitFirstLayoutModifier.lock = null;
            return Unit.INSTANCE;
        }

        public Node() {
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onAttach() {
            AwaitFirstLayoutModifier awaitFirstLayoutModifier = AwaitFirstLayoutModifier.this;
            awaitFirstLayoutModifier.attachedNode = this;
            if (awaitFirstLayoutModifier.lock != null) {
                requestOnAfterLayoutCallback();
            }
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onDetach() {
            AwaitFirstLayoutModifier awaitFirstLayoutModifier = AwaitFirstLayoutModifier.this;
            if (awaitFirstLayoutModifier.attachedNode == this) {
                awaitFirstLayoutModifier.attachedNode = null;
            }
            DelegatableNode.RegistrationHandle registrationHandle = this.handle;
            if (registrationHandle != null) {
                ((ThrottledCallbacks.Entry) registrationHandle).unregister();
            }
            this.handle = null;
        }

        public final void requestOnAfterLayoutCallback() {
            AwaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0 awaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0 = new AwaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0();
            awaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0.f$0 = this;
            awaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0.f$1 = AwaitFirstLayoutModifier.this;
            VarHandle.storeStoreFence();
            this.handle = OnLayoutRectChangedModifierKt.registerOnLayoutRectChanged(this, 0L, 0L, awaitFirstLayoutModifier$Node$$ExternalSyntheticLambda0);
        }
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public Node create() {
        return new Node();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final int hashCode() {
        return 234;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("AwaitFirstLayoutModifier");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public final Object waitForFirstLayout(Continuation continuation) {
        CompletableDeferred CompletableDeferred = this.lock;
        if (CompletableDeferred == null) {
            CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
            this.lock = CompletableDeferred;
            Node node = this.attachedNode;
            if (node != null && node.isAttached) {
                node.requestOnAfterLayoutCallback();
            }
        }
        Object objAwait = CompletableDeferred.await(continuation);
        return objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(Node node) {
    }
}
