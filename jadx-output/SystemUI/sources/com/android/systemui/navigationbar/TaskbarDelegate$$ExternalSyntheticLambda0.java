package com.android.systemui.navigationbar;

import android.graphics.Rect;
import com.android.wm.shell.pip.Pip;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TaskbarDelegate$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskbarDelegate f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        TaskbarDelegate taskbarDelegate = this.f$0;
        switch (i) {
            case 0:
                taskbarDelegate.mEdgeBackGestureHandler.setPipStashExclusionBounds((Rect) obj);
                break;
            case 1:
                ((Pip) obj).removePipExclusionBoundsChangeListener(taskbarDelegate.mPipListener);
                break;
            default:
                ((Pip) obj).addPipExclusionBoundsChangeListener(taskbarDelegate.mContext.getMainExecutor(), taskbarDelegate.mPipListener);
                break;
        }
    }
}
