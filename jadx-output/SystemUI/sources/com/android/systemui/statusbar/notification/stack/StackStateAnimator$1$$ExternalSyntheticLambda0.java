package com.android.systemui.statusbar.notification.stack;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.HashSet;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StackStateAnimator$1$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HashSet f$0;

    public /* synthetic */ StackStateAnimator$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        COUIDynamicAnimation cOUIDynamicAnimation;
        int i = this.$r8$classId;
        HashSet hashSet = this.f$0;
        switch (i) {
            case 0:
                cOUIDynamicAnimation = (DynamicAnimation) obj;
                break;
            default:
                cOUIDynamicAnimation = (COUIDynamicAnimation) obj;
                break;
        }
        hashSet.add(cOUIDynamicAnimation);
    }
}
