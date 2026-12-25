package com.android.settingslib.widget;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CardPreference$onBindViewHolder$1$1 implements View.OnClickListener {
    public /* synthetic */ CardPreference this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 function1 = this.this$0.action;
        if (function1 != null) {
            function1.invoke(this.this$0);
        }
    }
}
