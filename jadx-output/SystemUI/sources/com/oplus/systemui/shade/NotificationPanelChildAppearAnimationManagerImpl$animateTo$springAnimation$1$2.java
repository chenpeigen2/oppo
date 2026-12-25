package com.oplus.systemui.shade;

import android.view.View;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ boolean $isShow;
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelChildAppearAnimationManagerImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        boolean z2 = this.$isShow;
        View view = this.$view;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("[animateTo] animationEnd  isShow=", ", canceled=", ", ", z2, z);
        sbM.append(view);
        sbM.append(" ");
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelChildAppearAnimationManager", sbM.toString(), null, 8);
        NotificationPanelChildAppearAnimationManagerImpl.cancelAllAnimation(this.$view);
    }
}
