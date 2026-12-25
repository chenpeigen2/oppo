package com.android.systemui.theme;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ KeyguardState.Companion f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(this.f$0.deviceIsAsleepInState((KeyguardState) obj, (ContentKey) obj2));
    }
}
