package com.android.systemui.accessibility.floatingmenu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MoreOptionsTarget extends AccessibilityTarget {
    public static final Companion Companion = new Companion();
    public static final String ID = "more_options_target_id";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MoreOptionsTarget(Context context) {
        super(context, 1, 3, false, ID, -1, context.getString(R.string.floating_menu_more_options_label), context.getDrawable(R.drawable.ic_more_vert_themed), ID);
        this.context = context;
    }

    public Drawable getIcon() {
        return this.context.getDrawable(R.drawable.ic_more_vert_themed);
    }
}
