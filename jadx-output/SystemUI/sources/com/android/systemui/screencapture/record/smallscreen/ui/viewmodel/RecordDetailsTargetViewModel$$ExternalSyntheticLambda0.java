package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModelKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecordDetailsTargetViewModel f$0;

    public /* synthetic */ RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.f$0;
        switch (i) {
            case 0:
                return recordDetailsTargetViewModel.getModel().getItems();
            case 1:
                return Integer.valueOf(recordDetailsTargetViewModel.getModel().getSelectedIndex());
            case 2:
                return Boolean.valueOf(RecordDetailsTargetViewModel.$r8$lambda$eq9FyWjr5ANTOVuP8HBm2nHXpO8(recordDetailsTargetViewModel));
            case 3:
                return Boolean.valueOf(SmallScreenRecordTargetsModelKt.getCurrentTargetModel(recordDetailsTargetViewModel.getModel()).getCanShowTouches());
            case 4:
                return RecordDetailsTargetViewModel.m6619$r8$lambda$jpKpyQcM8AouoZBMfDwck29FW8(recordDetailsTargetViewModel);
            default:
                return Integer.valueOf(SmallScreenRecordTargetsModelKt.getCurrentTargetModel(recordDetailsTargetViewModel.getModel()).getWarningMessageRes());
        }
    }
}
