package com.android.systemui.keyguard.ui.preview;

import android.os.IBinder;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardPreview {
    private final KeyguardPreviewClockViewModel clockModel;
    private final Pair<IBinder, Integer> id;
    private final KeyguardPreviewInteractor interactor;
    private final KeyguardPreviewRenderer renderer;
    private final KeyguardPreviewRepository repository;
    private final KeyguardPreviewSmartspaceViewModel smartspaceModel;
    private final KeyguardPreviewViewModel viewModel;

    public KeyguardPreview(KeyguardPreviewRepository keyguardPreviewRepository, KeyguardPreviewInteractor keyguardPreviewInteractor, KeyguardPreviewViewModel keyguardPreviewViewModel, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, KeyguardPreviewRenderer keyguardPreviewRenderer) {
        this.repository = keyguardPreviewRepository;
        this.interactor = keyguardPreviewInteractor;
        this.viewModel = keyguardPreviewViewModel;
        this.clockModel = keyguardPreviewClockViewModel;
        this.smartspaceModel = keyguardPreviewSmartspaceViewModel;
        this.renderer = keyguardPreviewRenderer;
        this.id = new Pair<>(keyguardPreviewRepository.getHostToken(), Integer.valueOf(keyguardPreviewRepository.getDisplayId()));
    }

    public final KeyguardPreviewRepository component1() {
        return this.repository;
    }

    public final KeyguardPreviewInteractor component2() {
        return this.interactor;
    }

    public final KeyguardPreviewViewModel component3() {
        return this.viewModel;
    }

    public final KeyguardPreviewClockViewModel component4() {
        return this.clockModel;
    }

    public final KeyguardPreviewSmartspaceViewModel component5() {
        return this.smartspaceModel;
    }

    public final KeyguardPreviewRenderer component6() {
        return this.renderer;
    }

    public final KeyguardPreview copy(KeyguardPreviewRepository keyguardPreviewRepository, KeyguardPreviewInteractor keyguardPreviewInteractor, KeyguardPreviewViewModel keyguardPreviewViewModel, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, KeyguardPreviewRenderer keyguardPreviewRenderer) {
        return new KeyguardPreview(keyguardPreviewRepository, keyguardPreviewInteractor, keyguardPreviewViewModel, keyguardPreviewClockViewModel, keyguardPreviewSmartspaceViewModel, keyguardPreviewRenderer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardPreview)) {
            return false;
        }
        KeyguardPreview keyguardPreview = (KeyguardPreview) obj;
        return Intrinsics.areEqual(this.repository, keyguardPreview.repository) && Intrinsics.areEqual(this.interactor, keyguardPreview.interactor) && Intrinsics.areEqual(this.viewModel, keyguardPreview.viewModel) && Intrinsics.areEqual(this.clockModel, keyguardPreview.clockModel) && Intrinsics.areEqual(this.smartspaceModel, keyguardPreview.smartspaceModel) && Intrinsics.areEqual(this.renderer, keyguardPreview.renderer);
    }

    public final KeyguardPreviewClockViewModel getClockModel() {
        return this.clockModel;
    }

    public final Pair<IBinder, Integer> getId() {
        return this.id;
    }

    public final KeyguardPreviewInteractor getInteractor() {
        return this.interactor;
    }

    public final KeyguardPreviewRenderer getRenderer() {
        return this.renderer;
    }

    public final KeyguardPreviewRepository getRepository() {
        return this.repository;
    }

    public final KeyguardPreviewSmartspaceViewModel getSmartspaceModel() {
        return this.smartspaceModel;
    }

    public final KeyguardPreviewViewModel getViewModel() {
        return this.viewModel;
    }

    public final int hashCode() {
        return this.renderer.hashCode() + ((this.smartspaceModel.hashCode() + ((this.clockModel.hashCode() + ((this.viewModel.hashCode() + ((this.interactor.hashCode() + (this.repository.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "KeyguardPreview(repository=" + this.repository + ", interactor=" + this.interactor + ", viewModel=" + this.viewModel + ", clockModel=" + this.clockModel + ", smartspaceModel=" + this.smartspaceModel + ", renderer=" + this.renderer + ")";
    }
}
