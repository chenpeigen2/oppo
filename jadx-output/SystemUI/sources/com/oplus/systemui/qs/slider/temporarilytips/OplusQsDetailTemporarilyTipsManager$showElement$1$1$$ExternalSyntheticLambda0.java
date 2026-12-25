package com.oplus.systemui.qs.slider.temporarilytips;

import android.content.res.Resources;
import com.oplus.systemui.qs.slider.temporarilytips.OplusQsDetailTemporarilyTipsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusQsDetailTemporarilyTipsManager f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Resources.NotFoundException {
        OplusQsDetailTemporarilyTipsManager oplusQsDetailTemporarilyTipsManager = this.f$0;
        oplusQsDetailTemporarilyTipsManager.isShowing = false;
        if (oplusQsDetailTemporarilyTipsManager.getElements().isEmpty()) {
            oplusQsDetailTemporarilyTipsManager.temporarilyTipsContainer.removeAllViews();
        } else {
            OplusQsDetailTemporarilyTipsManager.Element element = oplusQsDetailTemporarilyTipsManager.showingElement;
            oplusQsDetailTemporarilyTipsManager.showingElement = null;
            oplusQsDetailTemporarilyTipsManager.trigger("showAfterHideFully", element);
        }
        return Unit.INSTANCE;
    }
}
