package com.oplus.systemui.qs.slider.temporarilytips;

import com.oplus.systemui.qs.slider.temporarilytips.OplusQsDetailTemporarilyTipsManager;
import java.util.ArrayDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IQueueDiscardStrategy {
    void handleDiscard(OplusQsDetailTemporarilyTipsManager.Element element, ArrayDeque<OplusQsDetailTemporarilyTipsManager.Element> arrayDeque);
}
