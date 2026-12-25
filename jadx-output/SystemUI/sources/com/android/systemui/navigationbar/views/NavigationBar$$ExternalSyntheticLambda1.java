package com.android.systemui.navigationbar.views;

import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.pip.Pip;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                NavigationBar navigationBar = (NavigationBar) obj2;
                navigationBar.repositionNavigationBar(navigationBar.mCurrentRotation);
                break;
            case 1:
                NavigationBarView navigationBarView = (NavigationBarView) obj2;
                ((Pip) obj).addPipExclusionBoundsChangeListener(navigationBarView.getContext().getMainExecutor(), navigationBarView.mPipListener);
                break;
            case 2:
                ((NavigationBarView) obj2).mEdgeBackGestureHandler.setBackAnimation((BackAnimation) obj);
                break;
            default:
                ((Pip) obj).removePipExclusionBoundsChangeListener(((NavigationBarView) obj2).mPipListener);
                break;
        }
    }
}
