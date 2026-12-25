package androidx.compose.foundation.gestures;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.MeasuredSizeAwareModifierNode;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContentInViewNode extends Modifier.Node implements BringIntoViewResponder, CompositionLocalConsumerModifierNode, MeasuredSizeAwareModifierNode {
    private BringIntoViewSpec bringIntoViewSpec;
    private Function0 getFocusedRect;
    public boolean isAnimationRunning;
    private Orientation orientation;
    public boolean reverseDirection;
    private final ScrollingLogic scrollingLogic;
    public boolean trackingFocusedChild;
    private final BringIntoViewRequestPriorityQueue bringIntoViewRequests = new BringIntoViewRequestPriorityQueue();
    public long viewportSize = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Request {
        private final CancellableContinuation continuation;
        private final Function0 currentBounds;

        public Request(Function0 function0, CancellableContinuation cancellableContinuation) {
            this.currentBounds = function0;
            this.continuation = cancellableContinuation;
        }

        public final CancellableContinuation getContinuation() {
            return this.continuation;
        }

        public final Function0 getCurrentBounds() {
            return this.currentBounds;
        }

        public String toString() {
            CoroutineName coroutineName = (CoroutineName) this.continuation.getContext().get(CoroutineName.Key);
            String name = coroutineName != null ? coroutineName.getName() : null;
            StringBuilder sb = new StringBuilder("Request@");
            int iHashCode = hashCode();
            CharsKt__CharJVMKt.checkRadix(16);
            sb.append(Integer.toString(iHashCode, 16));
            sb.append(name != null ? Bundler$$ExternalSyntheticOutline0.m("[", name, "](") : "(");
            sb.append("currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(this.continuation);
            sb.append(')');
            return sb.toString();
        }
    }

    public ContentInViewNode(Orientation orientation, ScrollingLogic scrollingLogic, boolean z, BringIntoViewSpec bringIntoViewSpec, Function0 function0) {
        this.orientation = orientation;
        this.scrollingLogic = scrollingLogic;
        this.reverseDirection = z;
        this.bringIntoViewSpec = bringIntoViewSpec;
        this.getFocusedRect = function0;
    }

    /* renamed from: access$calculateScrollDelta-I_oMVgE, reason: not valid java name */
    public static final float m252access$calculateScrollDeltaI_oMVgE(ContentInViewNode contentInViewNode, BringIntoViewSpec bringIntoViewSpec, long j) {
        float f;
        Rect rect;
        int iCompare;
        long j2 = contentInViewNode.viewportSize;
        MutableVector mutableVector = contentInViewNode.bringIntoViewRequests.requests;
        int size = mutableVector.getSize() - 1;
        Object[] objArr = mutableVector.content;
        if (size < objArr.length) {
            rect = null;
            while (true) {
                if (size < 0) {
                    f = 0.0f;
                    break;
                }
                Rect rect2 = (Rect) ((Request) objArr[size]).getCurrentBounds().invoke();
                if (rect2 != null) {
                    long jM2854getSizeNHjbRc = rect2.m2854getSizeNHjbRc();
                    long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(contentInViewNode.m255getViewportSizeOrZeroYbymL2g$foundation());
                    f = 0.0f;
                    int iOrdinal = contentInViewNode.orientation.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM2854getSizeNHjbRc & 4294967295L)), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jM2854getSizeNHjbRc >> 32)), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI >> 32)));
                    }
                    if (iCompare <= 0) {
                        rect = rect2;
                    } else if (rect == null) {
                        rect = rect2;
                    }
                }
                size--;
            }
        } else {
            f = 0.0f;
            rect = null;
        }
        if (rect == null) {
            Rect rect3 = contentInViewNode.trackingFocusedChild ? (Rect) contentInViewNode.getFocusedRect.invoke() : null;
            if (rect3 == null) {
                return f;
            }
            rect = rect3;
        }
        long jM4581toSizeozmzZPI2 = IntSizeKt.m4581toSizeozmzZPI(j2);
        int iOrdinal2 = contentInViewNode.orientation.ordinal();
        if (iOrdinal2 == 0) {
            return bringIntoViewSpec.calculateScrollDistance(rect.getTop() - ((int) (j & 4294967295L)), rect.getBottom() - rect.getTop(), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            return bringIntoViewSpec.calculateScrollDistance(rect.getLeft() - ((int) (j >> 32)), rect.getRight() - rect.getLeft(), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI2 >> 32)));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return f;
    }

    /* renamed from: isMaxVisible--EQwtKw$default, reason: not valid java name */
    public static boolean m253isMaxVisibleEQwtKw$default(ContentInViewNode contentInViewNode, Rect rect, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = contentInViewNode.m255getViewportSizeOrZeroYbymL2g$foundation();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = IntOffset.Companion.m4554getZeronOccac();
        }
        long jM257relocationOffsetfbGrOKE = contentInViewNode.m257relocationOffsetfbGrOKE(rect, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jM257relocationOffsetfbGrOKE >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jM257relocationOffsetfbGrOKE & 4294967295L))) <= 0.5f;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public Object bringChildIntoView(Function0 function0, Continuation continuation) {
        Rect rect = (Rect) function0.invoke();
        if (rect == null || m253isMaxVisibleEQwtKw$default(this, rect, 0L, 0L, 3)) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (this.bringIntoViewRequests.enqueue(new Request(function0, cancellableContinuationImpl)) && !this.isAnimationRunning) {
            m256launchAnimationgyyYBs(IntOffset.Companion.m4554getZeronOccac());
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public Rect calculateRectForParent(Rect rect) {
        if (IntSize.m4575equalsimpl0(this.viewportSize, -1L)) {
            InlineClassHelperKt.throwIllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return rect.m2858translatek4lQ0M(m257relocationOffsetfbGrOKE(rect, m255getViewportSizeOrZeroYbymL2g$foundation(), IntOffset.Companion.m4554getZeronOccac()) ^ (-9223372034707292160L));
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* renamed from: getViewportSize-YbymL2g$foundation, reason: not valid java name */
    public final long m254getViewportSizeYbymL2g$foundation() {
        return this.viewportSize;
    }

    /* renamed from: getViewportSizeOrZero-YbymL2g$foundation, reason: not valid java name */
    public final long m255getViewportSizeOrZeroYbymL2g$foundation() {
        long j = this.viewportSize;
        return IntSize.m4575equalsimpl0(j, -1L) ? IntSize.Companion.m4577getZeroYbymL2g() : j;
    }

    /* renamed from: launchAnimation--gyyYBs, reason: not valid java name */
    public final void m256launchAnimationgyyYBs(long j) {
        BringIntoViewSpec bringIntoViewSpecRequireBringIntoViewSpec = requireBringIntoViewSpec();
        if (this.isAnimationRunning) {
            InlineClassHelperKt.throwIllegalStateException("launchAnimation called when previous animation was running");
        }
        BuildersKt.launch$default(getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new ContentInViewNode$launchAnimation$2(this, new UpdatableAnimationState(requireBringIntoViewSpec().getScrollAnimationSpec()), bringIntoViewSpecRequireBringIntoViewSpec, j, null), 1);
    }

    @Override // androidx.compose.ui.node.MeasuredSizeAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public final void mo231onRemeasuredozmzZPI(long j) {
        int iCompare;
        long jM255getViewportSizeOrZeroYbymL2g$foundation = m255getViewportSizeOrZeroYbymL2g$foundation();
        this.viewportSize = j;
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            iCompare = Intrinsics.compare((int) (j & 4294967295L), (int) (jM255getViewportSizeOrZeroYbymL2g$foundation & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            iCompare = Intrinsics.compare((int) (j >> 32), (int) (jM255getViewportSizeOrZeroYbymL2g$foundation >> 32));
        }
        if (iCompare >= 0) {
            return;
        }
        long jM4554getZeronOccac = !this.reverseDirection ? this.orientation == Orientation.Vertical ? (((int) (jM255getViewportSizeOrZeroYbymL2g$foundation & 4294967295L)) - ((int) (j & 4294967295L))) & 4294967295L : (((int) (jM255getViewportSizeOrZeroYbymL2g$foundation >> 32)) - ((int) (j >> 32))) << 32 : IntOffset.Companion.m4554getZeronOccac();
        Rect rect = (Rect) this.getFocusedRect.invoke();
        if (rect == null || this.isAnimationRunning || this.trackingFocusedChild || !m253isMaxVisibleEQwtKw$default(this, rect, jM255getViewportSizeOrZeroYbymL2g$foundation, 0L, 2) || m253isMaxVisibleEQwtKw$default(this, rect, 0L, jM4554getZeronOccac, 1)) {
            return;
        }
        this.trackingFocusedChild = true;
        m256launchAnimationgyyYBs(jM4554getZeronOccac);
    }

    /* renamed from: relocationOffset-fbGrOKE, reason: not valid java name */
    public final long m257relocationOffsetfbGrOKE(Rect rect, long j, long j2) {
        long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(j);
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            float fCalculateScrollDistance = requireBringIntoViewSpec().calculateScrollDistance(rect.getTop() - ((int) (j2 & 4294967295L)), rect.getBottom() - rect.getTop(), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI & 4294967295L)));
            return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fCalculateScrollDistance) & 4294967295L);
        }
        if (iOrdinal == 1) {
            return (Float.floatToRawIntBits(requireBringIntoViewSpec().calculateScrollDistance(rect.getLeft() - ((int) (j2 >> 32)), rect.getRight() - rect.getLeft(), Float.intBitsToFloat((int) (jM4581toSizeozmzZPI >> 32)))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    public final BringIntoViewSpec requireBringIntoViewSpec() {
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        return bringIntoViewSpec == null ? (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec()) : bringIntoViewSpec;
    }

    public final void update(Orientation orientation, boolean z, BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = z;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }
}
