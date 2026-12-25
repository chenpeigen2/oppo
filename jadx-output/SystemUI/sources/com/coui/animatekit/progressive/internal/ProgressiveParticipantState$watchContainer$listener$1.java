package com.coui.animatekit.progressive.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProgressiveParticipantState$watchContainer$listener$1 implements ViewGroup.OnHierarchyChangeListener {
    public /* synthetic */ ProgressiveParticipantState this$0;

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        if (((Boolean) this.this$0.getHasActiveSession().invoke()).booleanValue()) {
            this.this$0.markDirty();
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            progressiveDebugLog.d(((Boolean) this.this$0.logEnabled.invoke()).booleanValue(), CursorUtil$$ExternalSyntheticOutline0.m("onDynamicChildAdded child=", progressiveDebugLog.viewTag(view2), " parent=", progressiveDebugLog.viewTag(view)));
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        if (((Boolean) this.this$0.getHasActiveSession().invoke()).booleanValue()) {
            this.this$0.markDirty();
            ProgressiveDebugLog progressiveDebugLog = ProgressiveDebugLog.INSTANCE;
            progressiveDebugLog.d(((Boolean) this.this$0.logEnabled.invoke()).booleanValue(), CursorUtil$$ExternalSyntheticOutline0.m("onDynamicChildRemoved child=", progressiveDebugLog.viewTag(view2), " parent=", progressiveDebugLog.viewTag(view)));
        }
    }
}
