package com.google.android.material.textfield;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DropdownMenuEndIconDelegate$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ DropdownMenuEndIconDelegate f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate = this.f$0;
        if (motionEvent.getAction() == 1) {
            long jUptimeMillis = SystemClock.uptimeMillis() - dropdownMenuEndIconDelegate.dropdownPopupActivatedAt;
            if (jUptimeMillis < 0 || jUptimeMillis > 300) {
                dropdownMenuEndIconDelegate.dropdownPopupDirty = false;
            }
            dropdownMenuEndIconDelegate.showHideDropdown();
            dropdownMenuEndIconDelegate.dropdownPopupDirty = true;
            dropdownMenuEndIconDelegate.dropdownPopupActivatedAt = SystemClock.uptimeMillis();
        }
        return false;
    }
}
