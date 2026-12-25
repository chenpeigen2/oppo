package com.android.systemui.keyguard.ui.view.layout.sections;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ClockSectionKt {
    public static final void setVisibility(ConstraintSet constraintSet, Iterable<? extends View> iterable, int i) {
        Iterator<? extends View> it = iterable.iterator();
        while (it.hasNext()) {
            constraintSet.setVisibility(it.next().getId(), i);
        }
    }
}
