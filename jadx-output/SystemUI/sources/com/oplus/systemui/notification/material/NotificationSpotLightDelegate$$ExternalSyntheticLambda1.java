package com.oplus.systemui.notification.material;

import com.coui.appcompat.spotlight.COUISpotLightEffectDrawable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationSpotLightDelegate$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationSpotLightDelegate f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationSpotLightDelegate notificationSpotLightDelegate = this.f$0;
        COUISpotLightEffectDrawable cOUISpotLightEffectDrawable = new COUISpotLightEffectDrawable();
        NotificationSpotLightDelegate$newDrawableWithProgressListener$1$1 notificationSpotLightDelegate$newDrawableWithProgressListener$1$1 = new NotificationSpotLightDelegate$newDrawableWithProgressListener$1$1();
        notificationSpotLightDelegate$newDrawableWithProgressListener$1$1.this$0 = notificationSpotLightDelegate;
        notificationSpotLightDelegate$newDrawableWithProgressListener$1$1.$d = cOUISpotLightEffectDrawable;
        VarHandle.storeStoreFence();
        cOUISpotLightEffectDrawable.setSpotLightProgressScopeListener(notificationSpotLightDelegate$newDrawableWithProgressListener$1$1);
        return cOUISpotLightEffectDrawable;
    }
}
