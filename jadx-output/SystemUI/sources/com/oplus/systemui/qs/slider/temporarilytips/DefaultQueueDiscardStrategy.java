package com.oplus.systemui.qs.slider.temporarilytips;

import com.oplus.systemui.qs.slider.temporarilytips.OplusQsDetailTemporarilyTipsManager;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DefaultQueueDiscardStrategy implements IQueueDiscardStrategy {
    public static final DefaultQueueDiscardStrategy INSTANCE = new DefaultQueueDiscardStrategy();

    @Override // com.oplus.systemui.qs.slider.temporarilytips.IQueueDiscardStrategy
    public void handleDiscard(OplusQsDetailTemporarilyTipsManager.Element element, ArrayDeque<OplusQsDetailTemporarilyTipsManager.Element> arrayDeque) {
        String groupId;
        OplusQsDetailTemporarilyTipsManager.Element element2;
        if (element != null && !OplusQsDetailTemporarilyTipsManager.GROUP_NONE.equals(element.getGroupId())) {
            OplusQsDetailTemporarilyTipsManager.Element elementPoll = null;
            while (true) {
                OplusQsDetailTemporarilyTipsManager.Element elementPeek = arrayDeque.peek();
                if (!Intrinsics.areEqual(elementPeek != null ? elementPeek.getGroupId() : null, element.getGroupId())) {
                    break;
                } else {
                    elementPoll = arrayDeque.poll();
                }
            }
            if (elementPoll != null && !Intrinsics.areEqual(elementPoll.getTips(), element.getTips())) {
                arrayDeque.offerFirst(elementPoll);
            }
        }
        OplusQsDetailTemporarilyTipsManager.Element elementPeek2 = arrayDeque.peek();
        if (elementPeek2 == null || (groupId = elementPeek2.getGroupId()) == null || OplusQsDetailTemporarilyTipsManager.GROUP_NONE.equals(groupId)) {
            return;
        }
        OplusQsDetailTemporarilyTipsManager.Element elementPoll2 = arrayDeque.poll();
        while (true) {
            element2 = elementPoll2;
            OplusQsDetailTemporarilyTipsManager.Element elementPeek3 = arrayDeque.peek();
            if (!Intrinsics.areEqual(elementPeek3 != null ? elementPeek3.getGroupId() : null, groupId)) {
                break;
            } else {
                elementPoll2 = arrayDeque.poll();
            }
        }
        if (element2 != null) {
            arrayDeque.offerFirst(element2);
        }
    }
}
