package com.android.systemui.dreams.ui.viewmodel;

import com.android.systemui.R;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSetupViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamSetupViewModel f$0;

    public /* synthetic */ DreamSetupViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DreamSetupViewModel dreamSetupViewModel = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(dreamSetupViewModel.resources.getInteger(R.integer.config_dream_setup_max_dismiss_count));
            default:
                return Duration.m11079boximpl(DurationKt.toDuration(dreamSetupViewModel.resources.getInteger(R.integer.config_dream_setup_snooze_duration_minutes), DurationUnit.MINUTES));
        }
    }
}
