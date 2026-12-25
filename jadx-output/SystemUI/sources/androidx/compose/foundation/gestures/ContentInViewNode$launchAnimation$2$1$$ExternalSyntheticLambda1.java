package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContentInViewNode$launchAnimation$2$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ ContentInViewNode f$0;
    public /* synthetic */ UpdatableAnimationState f$1;
    public /* synthetic */ BringIntoViewSpec f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Rect rect;
        ContentInViewNode contentInViewNode = this.f$0;
        UpdatableAnimationState updatableAnimationState = this.f$1;
        BringIntoViewSpec bringIntoViewSpec = this.f$2;
        BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = contentInViewNode.bringIntoViewRequests;
        while (bringIntoViewRequestPriorityQueue.requests.getSize() != 0) {
            Rect rect2 = (Rect) ((ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.last()).getCurrentBounds().invoke();
            if (!(rect2 == null ? true : ContentInViewNode.m253isMaxVisibleEQwtKw$default(contentInViewNode, rect2, 0L, 0L, 3))) {
                break;
            }
            ((ContentInViewNode.Request) bringIntoViewRequestPriorityQueue.requests.removeAt(bringIntoViewRequestPriorityQueue.requests.getSize() - 1)).getContinuation().resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        }
        if (contentInViewNode.trackingFocusedChild && (rect = (Rect) contentInViewNode.getFocusedRect.invoke()) != null && ContentInViewNode.m253isMaxVisibleEQwtKw$default(contentInViewNode, rect, 0L, 0L, 3)) {
            contentInViewNode.trackingFocusedChild = false;
        }
        updatableAnimationState.setValue(ContentInViewNode.m252access$calculateScrollDeltaI_oMVgE(contentInViewNode, bringIntoViewSpec, IntOffset.Companion.m4554getZeronOccac()));
        return Unit.INSTANCE;
    }
}
