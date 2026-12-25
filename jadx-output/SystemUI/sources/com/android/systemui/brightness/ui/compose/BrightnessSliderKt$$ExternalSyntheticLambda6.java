package com.android.systemui.brightness.ui.compose;

import android.R;
import android.content.Context;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((BrightnessSliderViewModel) this.f$0).showToast((Context) this.f$1, R.string.config_customAdbPublicKeyConfirmationSecondaryUserComponent);
                return Unit.INSTANCE;
            default:
                IntRange intRange = (IntRange) this.f$0;
                return Float.valueOf((((SnapshotMutableIntStateImpl) ((MutableIntState) this.f$1)).getIntValue() - intRange.getFirst()) / (intRange.getLast() - intRange.getFirst()));
        }
    }
}
