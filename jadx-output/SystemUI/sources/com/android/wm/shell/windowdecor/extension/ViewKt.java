package com.android.wm.shell.windowdecor.extension;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewKt {
    public static final void throttleFirstClicks(final View view, final long j, final Function1 function1) {
        view.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.windowdecor.extension.ViewKt.throttleFirstClicks.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                function1.invoke(view);
                view.setClickable(false);
                final View view3 = view;
                view3.postDelayed(new Runnable() { // from class: com.android.wm.shell.windowdecor.extension.ViewKt.throttleFirstClicks.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        view3.setClickable(true);
                    }
                }, j);
            }
        });
    }
}
