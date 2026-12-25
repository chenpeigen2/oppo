package com.android.systemui.shade.domain.interactor;

import com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationShadeElement extends ShadeExpandedStateInteractor.ShadeElement {
    private final CoroutineContext bgContext;
    private final ShadeInteractor shadeInteractor;

    public NotificationShadeElement(ShadeInteractor shadeInteractor, CoroutineContext coroutineContext) {
        this.shadeInteractor = shadeInteractor;
        this.bgContext = coroutineContext;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor.ShadeElement
    public Object collapse(String str, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeExpandedStateInteractor.ShadeElement
    public Object expand(String str, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
