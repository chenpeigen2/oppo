package com.oplus.deviceplugin.sdk.ui.adapter;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class l$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ com.oplus.deviceplugin.sdk.ui.panel.c f$0;
    public /* synthetic */ GestureDetector f$1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        com.oplus.deviceplugin.sdk.ui.panel.c cVar = this.f$0;
        GestureDetector gestureDetector = this.f$1;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("RecyclerViewClickHelper", "setOnTouchListener,motionEvent: " + motionEvent + " ");
        motionEvent.getClass();
        cVar.invoke(motionEvent);
        if (view instanceof RecyclerView) {
            pluginLog.d("RecyclerViewClickHelper", "view is RecyclerView");
            return gestureDetector.onTouchEvent(motionEvent);
        }
        pluginLog.d("RecyclerViewClickHelper", "view is not RecyclerView Continue to distribute events");
        return false;
    }
}
