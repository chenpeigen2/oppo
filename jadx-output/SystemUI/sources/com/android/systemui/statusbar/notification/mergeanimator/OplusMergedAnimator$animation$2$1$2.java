package com.android.systemui.statusbar.notification.mergeanimator;

import android.view.View;
import androidx.collection.ArrayMap;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimatorKt;
import com.android.systemui.statusbar.notification.OplusPropertyData;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusMergedAnimator$animation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusMergedAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        OplusMergedAnimator oplusMergedAnimator = this.this$0;
        Iterator it = ((ArrayMap.EntrySet) oplusMergedAnimator.getAttachedProperties().entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int tag = ((OplusPhysicsProperty) entry.getKey()).getTag();
            Iterator it2 = ((Iterable) entry.getValue()).iterator();
            while (it2.hasNext()) {
                OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData((View) it2.next(), tag);
                if (propertyData != null) {
                    propertyData.setMergedAnimator(null);
                    propertyData.setOffset(0.0f);
                }
            }
        }
        oplusMergedAnimator.getAttachedProperties().clear();
        oplusMergedAnimator.setAnimationType(-1);
    }
}
