package com.android.systemui.screenshot.ui.binder;

import android.view.View;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewBinder$bind$2$1$1$5$1$1 implements View.OnClickListener {
    public /* synthetic */ PreviewAction $action;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function0 onClick;
        PreviewAction previewAction = this.$action;
        if (previewAction == null || (onClick = previewAction.getOnClick()) == null) {
            return;
        }
        onClick.invoke();
    }
}
