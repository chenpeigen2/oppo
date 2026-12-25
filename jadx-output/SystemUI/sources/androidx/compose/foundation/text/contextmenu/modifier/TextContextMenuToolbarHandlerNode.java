package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextContextMenuToolbarHandlerNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, TextContextMenuDataProvider {
    private Function1 computeContentBounds;
    private final State derivedData$delegate;
    private Function1 onHide;
    private Function1 onShow;
    private Rect previousContentBounds;
    private ToolbarRequester requester;
    private Job textToolbarJob;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ TextContextMenuProvider $provider;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextContextMenuProvider textContextMenuProvider, Continuation continuation) {
            super(2, continuation);
            this.$provider = textContextMenuProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TextContextMenuToolbarHandlerNode.this.new AnonymousClass1(this.$provider, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
        
            if (r7.invoke(r6) == r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L31
                if (r1 == r5) goto L2d
                if (r1 == r4) goto L27
                if (r1 == r3) goto L23
                if (r1 == r2) goto L1b
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L1b:
                java.lang.Object r6 = r6.L$0
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                kotlin.ResultKt.throwOnFailure(r7)
                goto L7a
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L63
            L27:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2b
                goto L52
            L2b:
                r7 = move-exception
                goto L66
            L2d:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2b
                goto L45
            L31:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode.this     // Catch: java.lang.Throwable -> L2b
                kotlin.jvm.functions.Function1 r7 = r7.getOnShow()     // Catch: java.lang.Throwable -> L2b
                if (r7 == 0) goto L45
                r6.label = r5     // Catch: java.lang.Throwable -> L2b
                java.lang.Object r7 = r7.invoke(r6)     // Catch: java.lang.Throwable -> L2b
                if (r7 != r0) goto L45
                goto L78
            L45:
                androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider r7 = r6.$provider     // Catch: java.lang.Throwable -> L2b
                androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode.this     // Catch: java.lang.Throwable -> L2b
                r6.label = r4     // Catch: java.lang.Throwable -> L2b
                java.lang.Object r7 = r7.showTextContextMenu(r1, r6)     // Catch: java.lang.Throwable -> L2b
                if (r7 != r0) goto L52
                goto L78
            L52:
                androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r7 = androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode.this
                kotlin.jvm.functions.Function1 r7 = r7.getOnHide()
                if (r7 == 0) goto L63
                r6.label = r3
                java.lang.Object r6 = r7.invoke(r6)
                if (r6 != r0) goto L63
                goto L78
            L63:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L66:
                androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode r1 = androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode.this
                kotlin.jvm.functions.Function1 r1 = r1.getOnHide()
                if (r1 == 0) goto L7b
                r6.L$0 = r7
                r6.label = r2
                java.lang.Object r6 = r1.invoke(r6)
                if (r6 != r0) goto L79
            L78:
                return r0
            L79:
                r6 = r7
            L7a:
                r7 = r6
            L7b:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public TextContextMenuToolbarHandlerNode(ToolbarRequester toolbarRequester, Function1 function1, Function1 function12, Function1 function13) {
        this.requester = toolbarRequester;
        this.onShow = function1;
        this.onHide = function12;
        this.computeContentBounds = function13;
        TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0 = new TextContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0();
        textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.derivedData$delegate = SnapshotStateKt.derivedStateOf(textContextMenuToolbarHandlerNode$$ExternalSyntheticLambda0);
        this.previousContentBounds = Rect.Companion.getZero();
    }

    private final TextContextMenuData getDerivedData() {
        return (TextContextMenuData) this.derivedData$delegate.getValue();
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    public Rect contentBounds(LayoutCoordinates layoutCoordinates) {
        Rect rect;
        if (this.isAttached && (rect = (Rect) this.computeContentBounds.invoke(layoutCoordinates)) != null) {
            this.previousContentBounds = rect;
            return rect;
        }
        return this.previousContentBounds;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    public TextContextMenuData data() {
        return getDerivedData();
    }

    public final Function1 getComputeContentBounds() {
        return this.computeContentBounds;
    }

    public final Function1 getOnHide() {
        return this.onHide;
    }

    public final Function1 getOnShow() {
        return this.onShow;
    }

    public final ToolbarRequester getRequester() {
        return this.requester;
    }

    public final void hide() {
        Job job = this.textToolbarJob;
        if (job == null) {
            return;
        }
        Job.Key key = Job.Key;
        job.cancel(null);
        this.textToolbarJob = null;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.requester.setToolbarHandlerState$foundation(ToolbarHandlerState.Attached);
        this.requester.setToolbarHandlerNode$foundation(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.requester.setToolbarHandlerState$foundation(ToolbarHandlerState.Detached);
        this.requester.setToolbarHandlerNode$foundation(null);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider
    /* renamed from: position-tuRUvjQ */
    public long mo802positiontuRUvjQ(LayoutCoordinates layoutCoordinates) {
        return contentBounds(layoutCoordinates).m2856getTopLeftF1C5BW0();
    }

    public final void setComputeContentBounds(Function1 function1) {
        this.computeContentBounds = function1;
    }

    public final void setOnHide(Function1 function1) {
        this.onHide = function1;
    }

    public final void setOnShow(Function1 function1) {
        this.onShow = function1;
    }

    public final void setRequester(ToolbarRequester toolbarRequester) {
        this.requester = toolbarRequester;
    }

    public final void show() {
        TextContextMenuProvider textContextMenuProvider;
        if (this.isAttached) {
            Job job = this.textToolbarJob;
            if ((job == null || !job.isActive()) && (textContextMenuProvider = (TextContextMenuProvider) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, TextContextMenuProviderKt.getLocalTextContextMenuToolbarProvider())) != null) {
                this.textToolbarJob = BuildersKt.launch$default(getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(textContextMenuProvider, null), 1);
            }
        }
    }

    public final void update(ToolbarRequester toolbarRequester) {
        this.requester.setToolbarHandlerNode$foundation(null);
        this.requester = toolbarRequester;
        toolbarRequester.setToolbarHandlerNode$foundation(this);
        this.requester.setToolbarHandlerState$foundation(this.isAttached ? ToolbarHandlerState.Attached : ToolbarHandlerState.Detached);
    }
}
