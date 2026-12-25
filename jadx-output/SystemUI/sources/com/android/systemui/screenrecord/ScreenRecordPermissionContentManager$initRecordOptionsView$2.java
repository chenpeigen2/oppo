package com.android.systemui.screenrecord;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordPermissionContentManager$initRecordOptionsView$2 implements View.OnTouchListener {
    public static final ScreenRecordPermissionContentManager$initRecordOptionsView$2 INSTANCE = new ScreenRecordPermissionContentManager$initRecordOptionsView$2();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return motionEvent.getAction() == 2;
    }
}
