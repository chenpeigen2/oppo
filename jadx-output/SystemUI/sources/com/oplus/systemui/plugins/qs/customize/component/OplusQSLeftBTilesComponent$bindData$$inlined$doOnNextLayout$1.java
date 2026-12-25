package com.oplus.systemui.plugins.qs.customize.component;

import android.view.View;
import com.oplus.systemui.plugins.qs.animator.IQSExpandOrCollapseAnimation;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSLeftBTilesComponent$bindData$$inlined$doOnNextLayout$1 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSLeftBTilesComponent this$0;

    public /* synthetic */ OplusQSLeftBTilesComponent$bindData$$inlined$doOnNextLayout$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                IQSExpandOrCollapseAnimation.QSNodeChangeListener qSNodeChangeListener = this.this$0.nodeChangedListener;
                if (qSNodeChangeListener != null) {
                    ((QSPanelAnimatorManager.AnonymousClass1) qSNodeChangeListener).onNodeNumChanged();
                    break;
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                IQSExpandOrCollapseAnimation.QSNodeChangeListener qSNodeChangeListener2 = this.this$0.nodeChangedListener;
                if (qSNodeChangeListener2 != null) {
                    ((QSPanelAnimatorManager.AnonymousClass1) qSNodeChangeListener2).onNodeNumChanged();
                    break;
                }
                break;
        }
    }
}
