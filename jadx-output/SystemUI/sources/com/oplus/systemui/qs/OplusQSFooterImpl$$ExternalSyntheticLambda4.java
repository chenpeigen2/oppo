package com.oplus.systemui.qs;

import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import com.android.internal.util.UserIcons;
import com.oplus.systemui.qs.widget.CircleDrawable;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterImpl$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ OplusQSFooterImpl f$0;
    public /* synthetic */ Drawable f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusQSFooterImpl oplusQSFooterImpl = this.f$0;
        Drawable drawable = this.f$1;
        Interpolator interpolator = OplusQSFooterImpl.DATE_X_EXPAND;
        CircleDrawable circleDrawable = new CircleDrawable(oplusQSFooterImpl.getResources(), UserIcons.convertToBitmap(drawable));
        ThreadManager threadManager = ThreadManager.getInstance();
        OplusQSFooterImpl$$ExternalSyntheticLambda5 oplusQSFooterImpl$$ExternalSyntheticLambda5 = new OplusQSFooterImpl$$ExternalSyntheticLambda5();
        oplusQSFooterImpl$$ExternalSyntheticLambda5.f$0 = oplusQSFooterImpl;
        oplusQSFooterImpl$$ExternalSyntheticLambda5.f$1 = circleDrawable;
        VarHandle.storeStoreFence();
        threadManager.postInMainThread(oplusQSFooterImpl$$ExternalSyntheticLambda5);
        return Unit.INSTANCE;
    }
}
