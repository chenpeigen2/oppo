package com.oplus.flashback.manager;

import android.view.View;
import com.oplus.flashback.model.data.FlashViewsImpl;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ View f$0;
    public /* synthetic */ Ref$ObjectRef f$1;

    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.oplus.flashback.model.data.ViewState] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        View view = this.f$0;
        Ref$ObjectRef ref$ObjectRef = this.f$1;
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
        if (Intrinsics.areEqual(view, flashViewsImpl.getViewState().view)) {
            ref$ObjectRef.element = flashViewsImpl.getViewState();
        }
    }
}
