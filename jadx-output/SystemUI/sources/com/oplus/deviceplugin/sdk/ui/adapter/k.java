package com.oplus.deviceplugin.sdk.ui.adapter;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.deviceplugin.sdk.ui.panel.h$$ExternalSyntheticLambda2;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class k implements GestureDetector.OnGestureListener {
    public /* synthetic */ RecyclerView a;
    public /* synthetic */ h$$ExternalSyntheticLambda2 b;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        PluginLog.INSTANCE.d("RecyclerViewClickHelper", "view is onDown");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        PluginLog.INSTANCE.d("RecyclerViewClickHelper", "view is onFling");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        PluginLog.INSTANCE.d("RecyclerViewClickHelper", "view is onLongPress");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        PluginLog.INSTANCE.d("RecyclerViewClickHelper", "view is onScroll");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        PluginLog.INSTANCE.d("RecyclerViewClickHelper", "view is onShowPress");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("RecyclerViewClickHelper", "view is onSingleTapUp,e:" + motionEvent);
        if (this.a.getScrollState() == 1) {
            pluginLog.d("RecyclerViewClickHelper", "discard onClick events in SCROLL_STATE_DRAGGING state");
            return false;
        }
        this.b.onClick(this.a);
        return false;
    }
}
