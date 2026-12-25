package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.util.kotlin.WithPrev;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityLegacy$1 extends AdaptedFunctionReference implements Function5 {
    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        Utils.Companion companion = (Utils.Companion) this.receiver;
        WindowManagerLockscreenVisibilityInteractor.Companion companion2 = WindowManagerLockscreenVisibilityInteractor.Companion;
        return companion.toQuad((KeyguardState) obj, (WithPrev) obj2, Boxing.boxBoolean(zBooleanValue), Boxing.boxBoolean(zBooleanValue2));
    }
}
