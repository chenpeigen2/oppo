package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SmallScreenPostRecordingActivity$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return SmallScreenPostRecordingActivity.m6610$r8$lambda$i0iwUcA5paNgVHEqUqnWyoGZGY((SmallScreenPostRecordingActivity) obj);
            default:
                SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
                ((MutableState) obj).setValue(Boolean.valueOf(!((Boolean) r1.getValue()).booleanValue()));
                return Unit.INSTANCE;
        }
    }
}
