package com.oplus.systemui.qs.widget;

import android.content.Intent;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.ActivityStarter;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.qs.pipeline.data.repository.WellBeingAssistantRepositoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusToggleSliderView$$ExternalSyntheticLambda2 implements View.OnLongClickListener {
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        Interpolator interpolator = OplusToggleSliderView.ICON_COLOR_TRANSITION_INTERPOLATOR;
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
            return true;
        }
        WellBeingAssistantRepositoryImpl.Companion.getClass();
        if (WellBeingAssistantRepositoryImpl.isWellBeingAssistantState) {
            return true;
        }
        ((ActivityStarter) DependencyEx.sDependency.getDependency(ActivityStarter.class)).postStartActivityDismissingKeyguard(new Intent("android.settings.DISPLAY_SETTINGS"), 0);
        return true;
    }
}
