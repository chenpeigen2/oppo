package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.smallscreen.domain.interactor.RecordDetailsTargetInteractor;
import com.android.systemui.screencapture.record.smallscreen.shared.model.RecordDetailsTargetModel;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModel;
import com.android.systemui.screencapture.record.smallscreen.shared.model.SmallScreenRecordTargetsModelKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsTargetViewModel extends HydratedActivatable {
    private final State canChangeTarget$delegate;
    private final State canShowTouches$delegate;
    private final RecordDetailsTargetInteractor interactor;
    private final State items$delegate;
    private final State model$delegate;
    private final State selectedAppLabel$delegate;
    private final State selectedIndex$delegate;
    private final State shouldShowAppSelector$delegate;
    private final State warningMessageRes$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        RecordDetailsTargetViewModel create();
    }

    public static boolean $r8$lambda$eq9FyWjr5ANTOVuP8HBm2nHXpO8(RecordDetailsTargetViewModel recordDetailsTargetViewModel) {
        return SmallScreenRecordTargetsModelKt.getCurrentTargetModel(recordDetailsTargetViewModel.getModel()).getShouldShowAppSelector() && recordDetailsTargetViewModel.getCanChangeTarget();
    }

    /* renamed from: $r8$lambda$jpKpyQcM8Aou-oZBMfDwck29FW8, reason: not valid java name */
    public static CharSequence m6619$r8$lambda$jpKpyQcM8AouoZBMfDwck29FW8(RecordDetailsTargetViewModel recordDetailsTargetViewModel) {
        RecordDetailsTargetModel currentTargetModel = SmallScreenRecordTargetsModelKt.getCurrentTargetModel(recordDetailsTargetViewModel.getModel());
        RecordDetailsTargetModel.SingleApp singleApp = currentTargetModel instanceof RecordDetailsTargetModel.SingleApp ? (RecordDetailsTargetModel.SingleApp) currentTargetModel : null;
        if (singleApp != null) {
            return singleApp.getAppLabel();
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RecordDetailsTargetViewModel(RecordDetailsTargetInteractor recordDetailsTargetInteractor) {
        int i = 3;
        super(i, null, false);
        this.interactor = recordDetailsTargetInteractor;
        this.model$delegate = hydratedStateOf(recordDetailsTargetInteractor.getModel(), "RecordDetailsTargetViewModel#model");
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda0 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.items$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda0);
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda02 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(1);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.selectedIndex$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda02);
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda03 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(2);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.shouldShowAppSelector$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda03);
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda04 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(i);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.canShowTouches$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda04);
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda05 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(4);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.selectedAppLabel$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda05);
        RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 recordDetailsTargetViewModel$$ExternalSyntheticLambda06 = new RecordDetailsTargetViewModel$$ExternalSyntheticLambda0(5);
        recordDetailsTargetViewModel$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.warningMessageRes$delegate = SnapshotStateKt.derivedStateOf(recordDetailsTargetViewModel$$ExternalSyntheticLambda06);
        this.canChangeTarget$delegate = hydratedStateOf(recordDetailsTargetInteractor.getCanChangeTarget(), "RecordDetailsTargetViewModel#canChangeTarget");
    }

    private final SmallScreenRecordTargetsModel getModel() {
        return (SmallScreenRecordTargetsModel) this.model$delegate.getValue();
    }

    public final boolean getCanChangeTarget() {
        return ((Boolean) this.canChangeTarget$delegate.getValue()).booleanValue();
    }

    public final boolean getCanShowTouches() {
        return ((Boolean) this.canShowTouches$delegate.getValue()).booleanValue();
    }

    public final List<RecordDetailsTargetModel> getItems() {
        return (List) this.items$delegate.getValue();
    }

    public final CharSequence getSelectedAppLabel() {
        return (CharSequence) this.selectedAppLabel$delegate.getValue();
    }

    public final int getSelectedIndex() {
        return ((Number) this.selectedIndex$delegate.getValue()).intValue();
    }

    public final boolean getShouldShowAppSelector() {
        return ((Boolean) this.shouldShowAppSelector$delegate.getValue()).booleanValue();
    }

    public final int getWarningMessageRes() {
        return ((Number) this.warningMessageRes$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public Object onActivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final void select$1(int i) {
        this.interactor.selectItem(i);
    }

    public final void selectTask(ScreenCaptureRecentTask screenCaptureRecentTask) {
        this.interactor.selectTask(screenCaptureRecentTask);
    }
}
