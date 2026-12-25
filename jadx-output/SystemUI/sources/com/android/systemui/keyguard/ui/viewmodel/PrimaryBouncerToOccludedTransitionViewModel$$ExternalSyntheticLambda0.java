package com.android.systemui.keyguard.ui.viewmodel;

import android.util.Log;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ShadeModeInteractor f$0;
    public /* synthetic */ ShadeInteractor f$1;
    public /* synthetic */ HeadsUpManager f$2;
    public /* synthetic */ BlurConfig f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShadeModeInteractor shadeModeInteractor = this.f$0;
        ShadeInteractor shadeInteractor = this.f$1;
        HeadsUpManager headsUpManager = this.f$2;
        BlurConfig blurConfig = this.f$3;
        ((Float) obj).getClass();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean z = shadeModeInteractor.isSplitShade() && !((Boolean) shadeInteractor.isNotificationsExpanded().getValue()).booleanValue() && ((Boolean) shadeInteractor.isQsExpanded().getValue()).booleanValue() && headsUpManager.hasPinnedHeadsUp() && headsUpManager.hasNotifications();
        if (z) {
            Log.w("PrimaryBouncerToOccludedTransitionViewModel", "QsExpansion incorrect with splitShade + a pinned heads-up notification");
        }
        return (!zBooleanValue || z) ? Float.valueOf(blurConfig.getMinBlurRadiusPx()) : Float.valueOf(blurConfig.getMaxBlurRadiusPx());
    }
}
