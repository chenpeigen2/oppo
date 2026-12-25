package com.android.systemui.navigationbar.views;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.navigationbar.views.buttons.DeadZone;
import com.android.systemui.util.MessageQueueDumpUtilEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavigationBarFrame extends FrameLayout {
    public DeadZone mDeadZone;

    public NavigationBarFrame(@NonNull Context context) {
        super(context);
        this.mDeadZone = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DeadZone deadZone;
        return (motionEvent.getAction() != 4 || (deadZone = this.mDeadZone) == null) ? super.dispatchTouchEvent(motionEvent) : deadZone.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (ThreadUtils.isMainThread() || Looper.getMainLooper() == null || Looper.getMainLooper().getThread() == null) {
            return;
        }
        ((MessageQueueDumpUtilEx) DependencyEx.sDependency.getDependency(MessageQueueDumpUtilEx.class)).printStackTrace(Looper.getMainLooper().getThread().getName());
    }

    public void setDeadZone(@NonNull DeadZone deadZone) {
        this.mDeadZone = deadZone;
    }

    public NavigationBarFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDeadZone = null;
    }

    public NavigationBarFrame(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDeadZone = null;
    }
}
