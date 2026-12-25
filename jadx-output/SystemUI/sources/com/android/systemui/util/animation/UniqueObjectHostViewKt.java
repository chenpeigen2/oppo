package com.android.systemui.util.animation;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class UniqueObjectHostViewKt {
    public static final boolean getRequiresRemeasuring(View view) {
        Object tag = view.getTag(R.id.requires_remeasuring);
        if (tag != null) {
            return tag.equals(Boolean.TRUE);
        }
        return false;
    }

    public static final void setRequiresRemeasuring(View view, boolean z) {
        view.setTag(R.id.requires_remeasuring, Boolean.valueOf(z));
    }
}
