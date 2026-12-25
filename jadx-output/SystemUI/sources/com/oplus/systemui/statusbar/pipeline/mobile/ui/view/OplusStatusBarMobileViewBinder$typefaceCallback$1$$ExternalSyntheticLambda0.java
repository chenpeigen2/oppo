package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusStatusBarMobileViewBinder$typefaceCallback$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ OplusStatusBarMobileViewBinder$typefaceCallback$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        SystemTypefaceHelper.Companion.getInstance(context).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
