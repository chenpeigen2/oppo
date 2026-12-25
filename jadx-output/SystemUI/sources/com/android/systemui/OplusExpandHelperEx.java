package com.android.systemui;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusExpandHelperEx {
    public static final Companion Companion = new Companion();
    public static final String TRIGGER_SOURCE_BLINDS_DRAG = "blinds_drag";
    public static final String TRIGGER_SOURCE_BLINDS_OVERSCROLL = "blinds_overscroll";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public int getKeepRowExpandDifferenceSize() {
        return 0;
    }

    public void init(Context context) {
    }

    public void initDimens(Context context) {
    }

    public boolean isExpandTriggered() {
        return false;
    }

    public void resetExpandTriggerFlag() {
    }

    public void triggerExpand(ExpandableView expandableView, MotionEvent motionEvent, float f, float f2, float f3, String str) {
    }
}
