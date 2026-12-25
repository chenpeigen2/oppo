package com.android.systemui.accessibility.floatingmenu;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuListViewTouchHandler implements RecyclerView.OnItemTouchListener {
    public PointF mDown;
    public DragToInteractAnimationController mDragToInteractAnimationController;
    public boolean mIsDragging;
    public MenuAnimationController mMenuAnimationController;
    public PointF mMenuTranslationDown;
    public Optional mOnActionDownEnd;
    public float mTouchSlop;
    public VelocityTracker mVelocityTracker;

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004c, code lost:
    
        if (r5 != 3) goto L22;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.floatingmenu.MenuListViewTouchHandler.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final void onTouchEvent(MotionEvent motionEvent) {
    }

    public void setOnActionDownEndListener(Runnable runnable) {
        this.mOnActionDownEnd = Optional.ofNullable(runnable);
    }
}
