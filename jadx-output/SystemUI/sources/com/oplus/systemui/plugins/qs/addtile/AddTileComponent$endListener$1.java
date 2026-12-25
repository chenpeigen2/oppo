package com.oplus.systemui.plugins.qs.addtile;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AddTileComponent$endListener$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ AddTileComponent this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        AddTileComponent addTileComponent = this.this$0;
        LogUtil.i$default(LogUtil.TAG_QS, "AddTileComponent", IconProvider$$ExternalSyntheticOutline0.m("[onAnimationEnd]canceled=", ", isAddingMode=", " ", z, addTileComponent.isAddingMode), null, 8);
        if (!addTileComponent.isAddingMode) {
            addTileComponent.addPanelContainer.setVisibility(4);
            addTileComponent.addPanelContainer.setTranslationY(0.0f);
        }
        if (z) {
            return;
        }
        cOUIDynamicAnimation.removeEndListener(this);
    }
}
