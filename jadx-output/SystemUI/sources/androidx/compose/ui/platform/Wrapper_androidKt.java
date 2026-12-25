package androidx.compose.ui.platform;

import android.view.ViewGroup;
import androidx.compose.runtime.AbstractApplier;
import androidx.compose.runtime.CancellationHandle;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.UiApplier;
import androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Wrapper_androidKt {
    private static final ViewGroup.LayoutParams DefaultLayoutParams = new ViewGroup.LayoutParams(-2, -2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.platform.Wrapper_androidKt$setContent$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class AnonymousClass1 implements LifecycleRetainedValuesStoreOwner.FrameEndScheduler, FunctionAdapter {
        public /* synthetic */ CompositionContext $tmp0;

        public final boolean equals(Object obj) {
            if ((obj instanceof LifecycleRetainedValuesStoreOwner.FrameEndScheduler) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, this.$tmp0, CompositionContext.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.FrameEndScheduler
        public final CancellationHandle scheduleFrameEndCallback(Function0 function0) {
            return this.$tmp0.scheduleFrameEndCallback(function0);
        }
    }

    public static final AbstractApplier createApplier(LayoutNode layoutNode) {
        return new UiApplier(layoutNode);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.runtime.Composition setContent(androidx.compose.ui.platform.AbstractComposeView r4, androidx.compose.ui.platform.ComposeViewContext r5, kotlin.jvm.functions.Function2 r6) {
        /*
            androidx.compose.ui.platform.GlobalSnapshotManager r0 = androidx.compose.ui.platform.GlobalSnapshotManager.INSTANCE
            r0.getClass()
            androidx.compose.ui.platform.GlobalSnapshotManager.ensureStarted()
            int r0 = r4.getChildCount()
            r1 = 0
            if (r0 <= 0) goto L24
            r0 = 0
            android.view.View r0 = r4.getChildAt(r0)
            boolean r2 = r0 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r2 == 0) goto L1b
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L22
            r0.setComposeViewContext(r5)
            goto L28
        L22:
            r0 = r1
            goto L28
        L24:
            r4.removeAllViews()
            goto L22
        L28:
            if (r0 != 0) goto L3c
            androidx.compose.ui.platform.AndroidComposeView r0 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r2 = r4.getContext()
            r0.<init>(r2, r5)
            android.view.View r2 = r0.getView()
            android.view.ViewGroup$LayoutParams r3 = androidx.compose.ui.platform.Wrapper_androidKt.DefaultLayoutParams
            r4.addView(r2, r3)
        L3c:
            r0.setComposeViewContext(r5)
            androidx.compose.ui.platform.ComposeViewContext r4 = r4.getComposeViewContext$ui()
            if (r4 == 0) goto L4c
            r5.incrementViewCount$ui()
            r4 = 1
            r0.setComposeViewContextIncrementedDuringInit$ui(r4)
        L4c:
            boolean r4 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled
            if (r4 == 0) goto L65
            r4 = 2131363476(0x7f0a0694, float:1.8346762E38)
            java.lang.Object r2 = r0.getTag(r4)
            if (r2 != 0) goto L65
            java.util.WeakHashMap r2 = new java.util.WeakHashMap
            r2.<init>()
            java.util.Set r2 = java.util.Collections.newSetFromMap(r2)
            r0.setTag(r4, r2)
        L65:
            r4 = 2131366137(0x7f0a10f9, float:1.835216E38)
            java.lang.Object r2 = r0.getTag(r4)
            boolean r3 = r2 instanceof androidx.compose.ui.platform.WrappedComposition
            if (r3 == 0) goto L73
            r1 = r2
            androidx.compose.ui.platform.WrappedComposition r1 = (androidx.compose.ui.platform.WrappedComposition) r1
        L73:
            if (r1 != 0) goto L8e
            androidx.compose.ui.platform.WrappedComposition r1 = new androidx.compose.ui.platform.WrappedComposition
            androidx.compose.ui.node.UiApplier r2 = new androidx.compose.ui.node.UiApplier
            androidx.compose.ui.node.LayoutNode r3 = r0.getRoot()
            r2.<init>(r3)
            androidx.compose.runtime.CompositionContext r3 = r5.getCompositionContext$ui()
            androidx.compose.runtime.Composition r2 = androidx.compose.runtime.CompositionKt.Composition(r2, r3)
            r1.<init>(r0, r2)
            r0.setTag(r4, r1)
        L8e:
            r1.setContent(r6)
            androidx.compose.runtime.CompositionContext r4 = r5.getCompositionContext$ui()
            androidx.compose.ui.platform.Wrapper_androidKt$setContent$1 r5 = new androidx.compose.ui.platform.Wrapper_androidKt$setContent$1
            r5.<init>()
            r5.$tmp0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.setFrameEndScheduler$ui(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.Wrapper_androidKt.setContent(androidx.compose.ui.platform.AbstractComposeView, androidx.compose.ui.platform.ComposeViewContext, kotlin.jvm.functions.Function2):androidx.compose.runtime.Composition");
    }
}
