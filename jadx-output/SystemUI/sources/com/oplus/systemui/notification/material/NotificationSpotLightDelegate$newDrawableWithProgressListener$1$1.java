package com.oplus.systemui.notification.material;

import com.coui.appcompat.spotlight.COUISpotLightEffect;
import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSpotLightDelegate$newDrawableWithProgressListener$1$1 implements COUISpotLightEffect.OnSpotLightProgressScopeListener {
    public /* synthetic */ COUISpotLightEffectDrawable $d;
    public /* synthetic */ NotificationSpotLightDelegate this$0;

    @Override // com.coui.appcompat.spotlight.COUISpotLightEffect.OnSpotLightProgressScopeListener
    public final void onProgressScopeChanged(float f) {
        NotificationSpotLightDelegate.access$onSpotLightProgress(this.this$0, this.$d, f);
    }
}
