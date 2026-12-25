package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterViewBinder$sam$android_view_View_OnClickListener$0 implements View.OnClickListener {
    public final /* synthetic */ Function1 function;

    public FooterViewBinder$sam$android_view_View_OnClickListener$0(Function1 function1) {
        this.function = function1;
    }

    @Override // android.view.View.OnClickListener
    public final /* synthetic */ void onClick(View view) {
        this.function.invoke(view);
    }
}
