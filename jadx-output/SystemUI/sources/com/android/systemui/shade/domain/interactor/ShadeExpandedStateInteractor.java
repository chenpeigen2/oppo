package com.android.systemui.shade.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ShadeExpandedStateInteractor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class ShadeElement {
        public abstract Object collapse(String str, Continuation continuation);

        public abstract Object expand(String str, Continuation continuation);
    }

    StateFlow getCurrentlyExpandedElement();
}
