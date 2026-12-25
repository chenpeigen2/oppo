package com.android.systemui.volume.dialog.ui.utils;

import android.animation.ValueAnimator;
import androidx.dynamicanimation.animation.SpringAnimation;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$4$1 implements Function1 {
    public /* synthetic */ Object $listener;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_suspendAnimate;
    public /* synthetic */ Object $updateListener;

    public /* synthetic */ SuspendAnimatorsKt$suspendAnimate$4$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((ValueAnimator) this.$this_suspendAnimate).removeUpdateListener((SuspendAnimatorsKt$suspendAnimate$4$updateListener$1) this.$updateListener);
                ((ValueAnimator) this.$this_suspendAnimate).removeListener((SuspendAnimatorsKt$suspendAnimate$4$listener$1) this.$listener);
                ((ValueAnimator) this.$this_suspendAnimate).cancel();
                break;
            default:
                SpringAnimation springAnimation = (SpringAnimation) this.$this_suspendAnimate;
                SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 suspendAnimatorsKt$suspendAnimate$7$updateListener$1 = (SuspendAnimatorsKt$suspendAnimate$7$updateListener$1) this.$updateListener;
                ArrayList arrayList = springAnimation.mUpdateListeners;
                int iIndexOf = arrayList.indexOf(suspendAnimatorsKt$suspendAnimate$7$updateListener$1);
                if (iIndexOf >= 0) {
                    arrayList.set(iIndexOf, null);
                }
                SuspendAnimatorsKt$suspendAnimate$7$endListener$1 suspendAnimatorsKt$suspendAnimate$7$endListener$1 = (SuspendAnimatorsKt$suspendAnimate$7$endListener$1) this.$listener;
                ArrayList arrayList2 = springAnimation.mEndListeners;
                int iIndexOf2 = arrayList2.indexOf(suspendAnimatorsKt$suspendAnimate$7$endListener$1);
                if (iIndexOf2 >= 0) {
                    arrayList2.set(iIndexOf2, null);
                }
                springAnimation.cancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
