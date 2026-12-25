package com.oplus.systemui.statusbar.seeding.anim;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class StatusBarViewProviderKt {
    public static final boolean access$iconRecognizer(View view) {
        return (view instanceof CoordAnimIcon) && view.getVisibility() == 0 && view.getAlpha() > 0.0f && view.getWidth() > 0 && view.getHeight() > 0 && view.isShown();
    }

    public static final void dfsTraverse(View view, Function1 function1, List list) {
        if (((Boolean) function1.invoke(view)).booleanValue()) {
            list.add(view);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                dfsTraverse(childAt, function1, list);
            }
        }
    }
}
