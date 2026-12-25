package com.android.systemui.screencapture.record.smallscreen.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SmallScreenRecordTargetsModelKt {
    public static final RecordDetailsTargetModel getCurrentTargetModel(SmallScreenRecordTargetsModel smallScreenRecordTargetsModel) {
        return smallScreenRecordTargetsModel.getItems().get(smallScreenRecordTargetsModel.getSelectedIndex());
    }
}
