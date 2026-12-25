package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MoveAnim;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoveAnim$layoutChangeListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ MoveAnim this$0;

    public static final void onLayoutChange$updateLayoutChange(MoveAnim moveAnim, int i, int i2, View view) {
        int[] iArr = (int[]) moveAnim.getIntArray().clone();
        moveAnim.initLocation(view);
        MoveAnim.updateTranslation((view.getTranslationX() + i) - view.getLeft(), (view.getTranslationY() + i2) - view.getTop(), view);
        if (moveAnim.followLayoutChange && moveAnim.type == MoveAnim.Type.DRAG) {
            LogUtil.i$default(LogUtil.TAG_QS, "MoveAnim", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onLayoutChange, xAnimation.isRunning: ", ", yAnimation.isRunning: ", moveAnim.xAnimation.mRunning, moveAnim.yAnimation.mRunning), null, 8);
            if (moveAnim.xAnimation.mRunning) {
                moveAnim.finalPosition[0] = moveAnim.finalPosition[0] - (iArr[0] - moveAnim.getIntArray()[0]);
                moveAnim.xAnimation.setStartValue(view.getTranslationX() + moveAnim.getIntArray()[0]);
                moveAnim.xAnimation.animateToFinalPosition(moveAnim.finalPosition[0]);
            }
            if (moveAnim.yAnimation.mRunning) {
                moveAnim.finalPosition[1] = moveAnim.finalPosition[1] - (iArr[1] - moveAnim.getIntArray()[1]);
                moveAnim.yAnimation.setStartValue(view.getTranslationY() + moveAnim.getIntArray()[1]);
                moveAnim.yAnimation.animateToFinalPosition(moveAnim.finalPosition[1]);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onLayoutChange, left: ", i, i2, ", top: ", ", right: ");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", bottom: ", ", oldLeft: ", sbM);
        RectList$$ExternalSyntheticOutline0.m(i5, i6, ", oldTop: ", ", oldRight: ", sbM);
        LogUtil.i$default(LogUtil.TAG_QS, "MoveAnim", Fragment$5$$ExternalSyntheticOutline0.m(sbM, i7, i8, ", oldBottom: "), null, 8);
        if (this.this$0.type == MoveAnim.Type.SWAP) {
            MoveAnim moveAnim = this.this$0;
            view.getClass();
            onLayoutChange$updateLayoutChange(moveAnim, i5, i6, view);
            return;
        }
        view.getClass();
        MoveAnim moveAnim2 = this.this$0;
        MoveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1 moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1 = new MoveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1();
        moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1.$this_doOnPreDraw = view;
        moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1.this$0 = moveAnim2;
        moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1.$oldLeft$inlined = i5;
        moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1.$oldTop$inlined = i6;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(view, moveAnim$layoutChangeListener$1$onLayoutChange$$inlined$doOnPreDraw$1);
    }
}
