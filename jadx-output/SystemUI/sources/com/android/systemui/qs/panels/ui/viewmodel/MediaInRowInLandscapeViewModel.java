package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaInRowInLandscapeViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(MediaInRowInLandscapeViewModel.class, "inSingleShade", "getInSingleShade()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, MediaInRowInLandscapeViewModel.class, "isLandscapeAndLong", "isLandscapeAndLong()Z", 0), new PropertyReference1Impl(MediaInRowInLandscapeViewModel.class, "isMediaVisible", "isMediaVisible()Z", 0)};
    public final int inLocation;
    private final ReadOnlyProperty inSingleShade$delegate;
    private final ReadOnlyProperty isLandscapeAndLong$delegate;
    private final ReadOnlyProperty isMediaVisible$delegate;
    private final MediaHostStatesManager mediaHostStatesManager;
    private final MediaUiBehavior mediaUiBehavior;
    public final boolean usingMedia;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        MediaInRowInLandscapeViewModel create(int i, MediaUiBehavior mediaUiBehavior);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaInRowInLandscapeViewModel(Resources resources, ConfigurationInteractor configurationInteractor, ShadeModeInteractor shadeModeInteractor, MediaHostStatesManager mediaHostStatesManager, boolean z, MediaCarouselInteractor mediaCarouselInteractor, int i, MediaUiBehavior mediaUiBehavior) {
        int i2 = 1;
        boolean z2 = false;
        z2 = false;
        super(i2, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "MediaInRowInLandscapeViewModel - "), z2);
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.usingMedia = z;
        this.inLocation = i;
        this.mediaUiBehavior = mediaUiBehavior;
        StateFlow shadeMode = shadeModeInteractor.getShadeMode();
        MediaInRowInLandscapeViewModel$special$$inlined$map$1 mediaInRowInLandscapeViewModel$special$$inlined$map$1 = new MediaInRowInLandscapeViewModel$special$$inlined$map$1(z2 ? 1 : 0);
        mediaInRowInLandscapeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) mediaInRowInLandscapeViewModel$special$$inlined$map$1, (MediaInRowInLandscapeViewModel$special$$inlined$map$1) Boolean.valueOf(Intrinsics.areEqual(shadeModeInteractor.getShadeMode().getValue(), ShadeMode.Single.INSTANCE)));
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.inSingleShade$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow configurationValues = configurationInteractor.getConfigurationValues();
        MediaInRowInLandscapeViewModel$special$$inlined$map$1 mediaInRowInLandscapeViewModel$special$$inlined$map$12 = new MediaInRowInLandscapeViewModel$special$$inlined$map$1(i2);
        mediaInRowInLandscapeViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = configurationValues;
        VarHandle.storeStoreFence();
        Configuration configuration = resources.getConfiguration();
        if (configuration.orientation == 2 && (configuration.screenLayout & 48) == 32) {
            z2 = true;
        }
        this.isLandscapeAndLong$delegate = hydratedStateOf((Flow) mediaInRowInLandscapeViewModel$special$$inlined$map$12, (MediaInRowInLandscapeViewModel$special$$inlined$map$1) Boolean.valueOf(z2)).provideDelegate(this, kPropertyArr[1]);
        this.isMediaVisible$delegate = hydratedStateOf(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new MediaInRowInLandscapeViewModel$isMediaVisible$2(this, null)), new MediaInRowInLandscapeViewModel$isMediaVisible$3(this, null)), (Flow) Boolean.FALSE).provideDelegate(this, kPropertyArr[2]);
    }

    private final boolean getInSingleShade() {
        return ((Boolean) this.inSingleShade$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean getShouldMediaShowInRow() {
        if (!this.usingMedia || !getInSingleShade()) {
            return false;
        }
        ReadOnlyProperty readOnlyProperty = this.isLandscapeAndLong$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Boolean) readOnlyProperty.getValue(this, kPropertyArr[1])).booleanValue() && ((Boolean) this.isMediaVisible$delegate.getValue(this, kPropertyArr[2])).booleanValue();
    }
}
