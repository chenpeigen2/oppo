package com.android.systemui.screencapture.common.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureAppContentInteractor;
import com.android.systemui.screencapture.common.domain.interactor.SingleAppContent;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureAppContent;
import com.android.systemui.screencapture.common.domain.model.TargetModel;
import com.android.systemui.screencapture.common.ui.viewmodel.AppContentViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppContentsViewModelImpl extends HydratedActivatable implements AppContentsViewModel, DrawableLoaderViewModel, AudioSwitchViewModel {
    public final /* synthetic */ DrawableLoaderViewModel $$delegate_0;
    public final /* synthetic */ AudioSwitchViewModel $$delegate_1;
    private final MutableState _selectedTarget;
    private final State appContent;
    private final AppContentViewModel.Factory appContentViewModelFactory;
    private final String hostPackageName;
    private final State projectionCallback;
    private final State selectedTarget;
    private final State targets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends AppContentsViewModel.Factory {
        @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel.Factory
        /* synthetic */ AppContentsViewModel create(String str, int i, int i2, int i3);

        @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel.Factory
        AppContentsViewModelImpl create(String str, int i, int i2, int i3);
    }

    public static List $r8$lambda$07aWfZi0akchrz3YuvNdNPfME1g(AppContentsViewModelImpl appContentsViewModelImpl) {
        Result result = (Result) appContentsViewModelImpl.appContent.getValue();
        if (result != null) {
            Object objM10820unboximpl = result.m10820unboximpl();
            if (objM10820unboximpl instanceof Result.Failure) {
                objM10820unboximpl = null;
            }
            SingleAppContent singleAppContent = (SingleAppContent) objM10820unboximpl;
            if (singleAppContent != null) {
                return singleAppContent.getContents();
            }
        }
        return null;
    }

    public static WeakReference $r8$lambda$6D1irP8rxCbk01SjYvEHHHf1A88(AppContentsViewModelImpl appContentsViewModelImpl) {
        Result result;
        if (((AppContentViewModel) appContentsViewModelImpl.getSelectedTarget().getValue()) != null && (result = (Result) appContentsViewModelImpl.appContent.getValue()) != null) {
            Object objM10820unboximpl = result.m10820unboximpl();
            if (objM10820unboximpl instanceof Result.Failure) {
                objM10820unboximpl = null;
            }
            SingleAppContent singleAppContent = (SingleAppContent) objM10820unboximpl;
            if (singleAppContent != null) {
                return singleAppContent.getProjectionCallback();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppContentsViewModelImpl(ScreenCaptureAppContentInteractor screenCaptureAppContentInteractor, AppContentViewModel.Factory factory, DrawableLoaderViewModel drawableLoaderViewModel, AudioSwitchViewModel audioSwitchViewModel, String str, int i, int i2, int i3) {
        super(3, null, false);
        this.$$delegate_0 = drawableLoaderViewModel;
        this.$$delegate_1 = audioSwitchViewModel;
        this.appContentViewModelFactory = factory;
        this.hostPackageName = str;
        this.appContent = hydratedStateOf(screenCaptureAppContentInteractor.appContentsFor(str, i, i2, i3), "AppContentsViewModel#getAppContents", null);
        AppContentsViewModelImpl$$ExternalSyntheticLambda0 appContentsViewModelImpl$$ExternalSyntheticLambda0 = new AppContentsViewModelImpl$$ExternalSyntheticLambda0(0 == true ? 1 : 0);
        appContentsViewModelImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.projectionCallback = SnapshotStateKt.derivedStateOf(appContentsViewModelImpl$$ExternalSyntheticLambda0);
        AppContentsViewModelImpl$$ExternalSyntheticLambda0 appContentsViewModelImpl$$ExternalSyntheticLambda02 = new AppContentsViewModelImpl$$ExternalSyntheticLambda0(1);
        appContentsViewModelImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.targets = SnapshotStateKt.derivedStateOf(appContentsViewModelImpl$$ExternalSyntheticLambda02);
        MutableState mutableStateMutableStateOf = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        this._selectedTarget = mutableStateMutableStateOf;
        this.selectedTarget = mutableStateMutableStateOf;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public AppContentViewModel createViewModelFor(TargetModel targetModel) {
        return this.appContentViewModelFactory.create((ScreenCaptureAppContent) targetModel);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public State getCaptureAudio() {
        return this.$$delegate_1.getCaptureAudio();
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel
    public State getProjectionCallback() {
        return this.projectionCallback;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public State getSelectedTarget() {
        return this.selectedTarget;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public State getTargets() {
        return this.targets;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public Object loadDrawable(Context context, int i, Continuation continuation) {
        return this.$$delegate_0.loadDrawable(context, i, continuation);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.AudioSwitchViewModel
    public void setCaptureAudio(boolean z) {
        this.$$delegate_1.setCaptureAudio(z);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.AppContentsViewModel, com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel
    public void setSelectedTarget(TargetViewModel targetViewModel) {
        this._selectedTarget.setValue((AppContentViewModel) targetViewModel);
    }
}
