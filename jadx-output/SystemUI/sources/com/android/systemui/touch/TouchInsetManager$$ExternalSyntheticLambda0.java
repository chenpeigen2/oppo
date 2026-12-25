package com.android.systemui.touch;

import android.view.View;
import com.android.systemui.touch.TouchInsetManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchInsetManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TouchInsetManager touchInsetManager = (TouchInsetManager) this.f$0;
                TouchInsetManager.TouchInsetSession touchInsetSession = this.f$1;
                touchInsetManager.recycleRegions(touchInsetSession);
                touchInsetManager.mSessionRegions.remove(touchInsetSession);
                touchInsetManager.updateTouchInsets();
                break;
            case 1:
                TouchInsetManager.TouchInsetSession touchInsetSession2 = this.f$1;
                View view = (View) this.f$0;
                touchInsetSession2.mTrackedViews.remove(view);
                view.removeOnLayoutChangeListener(touchInsetSession2.mOnLayoutChangeListener);
                view.removeOnAttachStateChangeListener(touchInsetSession2.mAttachListener);
                touchInsetSession2.updateTouchRegions();
                break;
            default:
                TouchInsetManager.TouchInsetSession touchInsetSession3 = this.f$1;
                View view2 = (View) this.f$0;
                touchInsetSession3.mTrackedViews.add(view2);
                view2.addOnAttachStateChangeListener(touchInsetSession3.mAttachListener);
                view2.addOnLayoutChangeListener(touchInsetSession3.mOnLayoutChangeListener);
                touchInsetSession3.updateTouchRegions();
                break;
        }
    }
}
