package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BringIntoViewRequestPriorityQueue {
    private final MutableVector requests = new MutableVector(new ContentInViewNode.Request[16], 0);

    public static Unit $r8$lambda$fNx42UdxfEe1Y5tltA_FXWSo4TM(BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue, ContentInViewNode.Request request) {
        bringIntoViewRequestPriorityQueue.requests.remove(request);
        return Unit.INSTANCE;
    }

    public final void cancelAndRemoveAll(Throwable th) {
        MutableVector mutableVector = this.requests;
        int size = mutableVector.getSize();
        CancellableContinuation[] cancellableContinuationArr = new CancellableContinuation[size];
        for (int i = 0; i < size; i++) {
            cancellableContinuationArr[i] = ((ContentInViewNode.Request) mutableVector.content[i]).getContinuation();
        }
        for (int i2 = 0; i2 < size; i2++) {
            cancellableContinuationArr[i2].cancel(th);
        }
        if (this.requests.getSize() == 0) {
            return;
        }
        InlineClassHelperKt.throwIllegalStateException("uncancelled requests present");
    }

    public final boolean enqueue(ContentInViewNode.Request request) {
        Rect rect = (Rect) request.getCurrentBounds().invoke();
        if (rect == null) {
            request.getContinuation().resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
            return false;
        }
        CancellableContinuation continuation = request.getContinuation();
        BringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1 bringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1 = new BringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1();
        bringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1.f$0 = this;
        bringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1.f$1 = request;
        VarHandle.storeStoreFence();
        continuation.invokeOnCancellation(bringIntoViewRequestPriorityQueue$$ExternalSyntheticLambda1);
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, this.requests.getSize());
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first <= last) {
            while (true) {
                Rect rect2 = (Rect) ((ContentInViewNode.Request) this.requests.content[last]).getCurrentBounds().invoke();
                if (rect2 != null) {
                    Rect rectIntersect = rect.intersect(rect2);
                    if (Intrinsics.areEqual(rectIntersect, rect)) {
                        this.requests.add(last + 1, request);
                        return true;
                    }
                    if (!Intrinsics.areEqual(rectIntersect, rect2)) {
                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int size = this.requests.getSize() - 1;
                        if (size <= last) {
                            while (true) {
                                ((ContentInViewNode.Request) this.requests.content[last]).getContinuation().cancel(cancellationException);
                                if (size == last) {
                                    break;
                                }
                                size++;
                            }
                        }
                    }
                }
                if (last == first) {
                    break;
                }
                last--;
            }
        }
        this.requests.add(0, request);
        return true;
    }

    public final void forEachFromSmallest(Function1 function1) {
        MutableVector mutableVector = this.requests;
        int size = mutableVector.getSize() - 1;
        Object[] objArr = mutableVector.content;
        if (size < objArr.length) {
            while (size >= 0) {
                function1.invoke(((ContentInViewNode.Request) objArr[size]).getCurrentBounds().invoke());
                size--;
            }
        }
    }

    public final int getSize() {
        return this.requests.getSize();
    }

    public final void resumeAndRemoveAll() {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, this.requests.getSize());
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first <= last) {
            while (true) {
                ((ContentInViewNode.Request) this.requests.content[first]).getContinuation().resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.requests.clear();
    }

    public final void resumeAndRemoveWhile(Function1 function1) {
        while (this.requests.getSize() != 0 && ((Boolean) function1.invoke(((ContentInViewNode.Request) this.requests.last()).getCurrentBounds().invoke())).booleanValue()) {
            ((ContentInViewNode.Request) DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(1, this.requests)).getContinuation().resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        }
    }
}
