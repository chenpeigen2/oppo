package com.oplus.systemui.viewdialog.ui.binder;

import android.view.ViewGroup;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ViewDialogContainerBinder$collectViewLifecycle$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ViewGroup f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewGroup viewGroup = this.f$0;
        ViewDialogContainerBinder.INSTANCE.getClass();
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", "onDestroy: ", null, 8);
        viewGroup.setOnApplyWindowInsetsListener(null);
        return Unit.INSTANCE;
    }
}
