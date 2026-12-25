package com.android.systemui.common.ui.view;

import android.content.Context;
import com.android.systemui.log.TouchHandlingViewLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TouchHandlingView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ TouchHandlingView f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ TouchHandlingViewLogger f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        TouchHandlingView touchHandlingView = this.f$1;
        Function0 function0 = this.f$2;
        int i = this.f$3;
        TouchHandlingViewLogger touchHandlingViewLogger = this.f$4;
        int i2 = TouchHandlingView.$r8$clinit;
        TouchHandlingView$$ExternalSyntheticLambda2 touchHandlingView$$ExternalSyntheticLambda2 = new TouchHandlingView$$ExternalSyntheticLambda2(0);
        touchHandlingView$$ExternalSyntheticLambda2.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$interactionHandler$2$2 touchHandlingView$interactionHandler$2$2 = new TouchHandlingView$interactionHandler$2$2(0, touchHandlingView, TouchHandlingView.class, "isAttachedToWindow", "isAttachedToWindow()Z", 0);
        TouchHandlingView$$ExternalSyntheticLambda2 touchHandlingView$$ExternalSyntheticLambda22 = new TouchHandlingView$$ExternalSyntheticLambda2(1);
        touchHandlingView$$ExternalSyntheticLambda22.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$$ExternalSyntheticLambda2 touchHandlingView$$ExternalSyntheticLambda23 = new TouchHandlingView$$ExternalSyntheticLambda2(2);
        touchHandlingView$$ExternalSyntheticLambda23.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$$ExternalSyntheticLambda5 touchHandlingView$$ExternalSyntheticLambda5 = new TouchHandlingView$$ExternalSyntheticLambda5();
        VarHandle.storeStoreFence();
        return new TouchHandlingViewInteractionHandler(context, touchHandlingView$$ExternalSyntheticLambda2, touchHandlingView$interactionHandler$2$2, touchHandlingView$$ExternalSyntheticLambda22, touchHandlingView$$ExternalSyntheticLambda23, touchHandlingView$$ExternalSyntheticLambda5, function0, i, touchHandlingViewLogger);
    }
}
