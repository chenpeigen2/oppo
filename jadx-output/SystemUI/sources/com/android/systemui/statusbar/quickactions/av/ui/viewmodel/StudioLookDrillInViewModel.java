package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.FaceRetouchButtonViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.PortraitRelightButtonViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class StudioLookDrillInViewModel {
    private final FaceRetouchButtonViewModel.Factory faceRetouchButtonViewModelFactory;
    private final PortraitRelightButtonViewModel.Factory portraitRelightButtonViewModelFactory;
    private final Function0 returnToMainPage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StudioLookDrillInViewModel create(Function0 function0);
    }

    public StudioLookDrillInViewModel(PortraitRelightButtonViewModel.Factory factory, FaceRetouchButtonViewModel.Factory factory2, Function0 function0) {
        this.portraitRelightButtonViewModelFactory = factory;
        this.faceRetouchButtonViewModelFactory = factory2;
        this.returnToMainPage = function0;
    }

    public final int getDrillInTitle() {
        return R.string.av_studio_look;
    }

    public final FaceRetouchButtonViewModel.Factory getFaceRetouchButtonViewModelFactory() {
        return this.faceRetouchButtonViewModelFactory;
    }

    public final PortraitRelightButtonViewModel.Factory getPortraitRelightButtonViewModelFactory() {
        return this.portraitRelightButtonViewModelFactory;
    }

    public final Function0 getReturnToMainPage() {
        return this.returnToMainPage;
    }
}
