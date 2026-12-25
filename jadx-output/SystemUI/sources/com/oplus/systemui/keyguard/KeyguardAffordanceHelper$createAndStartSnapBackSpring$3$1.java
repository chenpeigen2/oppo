package com.oplus.systemui.keyguard;

import android.util.Log;
import android.view.View;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1;
import com.oplus.systemui.keyguard.anim.RtCOUIPropertyTransX;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$createAndStartSnapBackSpring$3$1 implements COUIDynamicAnimation.OnLogicallyCompleteListener {
    public /* synthetic */ COUIProperty $property;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnLogicallyCompleteListener
    public final void onLogicallyComplete(float f, float f2, boolean z) {
        KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
        long j = this.$sessionId;
        if (keyguardAffordanceHelper.isActiveQuickAffordanceSession(j, this.$view)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("Animation visually complete,", z, ",", f, ","), f2, "KeyguardAffordanceHelper-->", "SystemUi--Keyguard");
            }
            int i = 1;
            if (Intrinsics.areEqual(this.$property, RtCOUIPropertyTransX.Companion.getInstance())) {
                keyguardAffordanceHelper.snapBackCompleteX = true;
            } else {
                keyguardAffordanceHelper.snapBackCompleteY = true;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("Animation visually complete,mSnapBackCompleteX:", ",mSnapBackCompleteY:", "KeyguardAffordanceHelper-->", keyguardAffordanceHelper.snapBackCompleteX, keyguardAffordanceHelper.snapBackCompleteY));
            }
            if (keyguardAffordanceHelper.snapBackCompleteX && keyguardAffordanceHelper.snapBackCompleteY) {
                keyguardAffordanceHelper.startSnapBackSurfaceCrossFade();
                return;
            }
            if (z) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                View view = this.$view;
                KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.AnonymousClass1 anonymousClass1 = new KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1.AnonymousClass1(i);
                anonymousClass1.this$0 = keyguardAffordanceHelper;
                anonymousClass1.$sessionId = j;
                anonymousClass1.$view = view;
                VarHandle.storeStoreFence();
                companion.postOnMainThread(anonymousClass1);
                keyguardAffordanceHelper.releaseQuickAffordanceSurface(false);
            }
        }
    }
}
