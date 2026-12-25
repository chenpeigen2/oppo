package com.android.systemui.navigationbar;

import android.graphics.Rect;
import android.view.ISystemGestureExclusionListener;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.navigationbar.gestural.DisplayBackGestureHandler;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.wm.shell.back.BackAnimation;
import java.io.PrintWriter;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SideGestureDetectorEx {
    public void dump(PrintWriter printWriter) {
    }

    public ISystemGestureExclusionListener getGestureExclusionListener() {
        return null;
    }

    public TaskStackChangeListener getTaskStackListener() {
        return null;
    }

    public void onConfigChanged(int i) {
    }

    public void onMotionEventImpl(MotionEvent motionEvent, Map<Integer, ? extends DisplayBackGestureHandler> map) {
    }

    public void registerDeviceStateListener() {
    }

    public void registerGestureProgressListener() {
    }

    public void registerQuickNotesRegion() {
    }

    public void registerSmartSideBarRegion() {
    }

    public void resetEventInterceptInjectState() {
    }

    public void setBackAnimation(BackAnimation backAnimation) {
    }

    public void setHomeButton(View view) {
    }

    public void setIsBackGestureAllowed(boolean z) {
    }

    public void setPipStashExclusionBounds(Rect rect) {
    }

    public void setSideGestureViewManager(SideGestureViewManagerEx sideGestureViewManagerEx) {
    }

    public void unRegisterDeviceStateListener() {
    }

    public void unRegisterGestureProgressListener() {
    }

    public void unregisterQuickNotesRegion() {
    }

    public void unregisterSmartSideBarRegion() {
    }

    public void updateDisplaySize(int i) {
    }

    public void updateNavigationBarOverlayExcludeRegion(Rect rect) {
    }

    public void updateSysUiFlags(long j) {
    }

    public void updateTouchSlop(float f) {
    }
}
