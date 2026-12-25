package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardMediaViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(KeyguardMediaViewModel.class, "isMediaVisible", "isMediaVisible()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, KeyguardMediaViewModel.class, "shadeMode", "getShadeMode()Lcom/android/systemui/shade/shared/model/ShadeMode;", 0), new PropertyReference1Impl(KeyguardMediaViewModel.class, "isDozing", "isDozing()Z", 0)};
    private final ReadOnlyProperty isDozing$delegate;
    private final ReadOnlyProperty isMediaVisible$delegate;
    private final Flow isMediaVisibleFlow;
    private final KeyguardInteractor keyguardInteractor;
    private final MediaCarouselInteractor mediaCarouselInteractor;
    private final MediaUiBehavior mediaUiBehavior;
    private final MediaViewModel.Factory mediaViewModelFactory;
    private final ReadOnlyProperty shadeMode$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        KeyguardMediaViewModel create();
    }

    public KeyguardMediaViewModel(MediaViewModel.Factory factory, MediaCarouselInteractor mediaCarouselInteractor, KeyguardInteractor keyguardInteractor, ShadeModeInteractor shadeModeInteractor, DeviceEntryBypassInteractor deviceEntryBypassInteractor) {
        super(3, null, false);
        this.mediaViewModelFactory = factory;
        this.mediaCarouselInteractor = mediaCarouselInteractor;
        this.keyguardInteractor = keyguardInteractor;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(mediaCarouselInteractor.getAllowMediaOnLockscreen(), mediaCarouselInteractor.getHasActiveMedia(), deviceEntryBypassInteractor.isBypassEnabled(), new KeyguardMediaViewModel$isMediaVisibleFlow$1(4, null)));
        this.isMediaVisibleFlow = flowDistinctUntilChanged;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(flowDistinctUntilChanged, (Flow) Boolean.FALSE);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.isMediaVisible$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        this.shadeMode$delegate = hydratedStateOf(shadeModeInteractor.getShadeMode()).provideDelegate(this, kPropertyArr[1]);
        this.isDozing$delegate = hydratedStateOf(keyguardInteractor.isDozing()).provideDelegate(this, kPropertyArr[2]);
        this.mediaUiBehavior = new MediaUiBehavior(true, true, MediaCarouselVisibility.WhenAnyCardIsActive, null, 8);
    }

    public final MediaUiBehavior getMediaUiBehavior() {
        return this.mediaUiBehavior;
    }

    public final MediaViewModel.Factory getMediaViewModelFactory() {
        return this.mediaViewModelFactory;
    }

    public final ShadeMode getShadeMode() {
        return (ShadeMode) this.shadeMode$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final boolean isDozing() {
        return ((Boolean) this.isDozing$delegate.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final boolean isMediaVisible() {
        return ((Boolean) this.isMediaVisible$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void onSwipeToDismiss() {
        this.mediaCarouselInteractor.onSwipeToDismiss();
    }
}
