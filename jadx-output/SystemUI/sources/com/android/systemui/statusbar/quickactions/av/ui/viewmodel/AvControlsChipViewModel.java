package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import com.android.systemui.statusbar.quickactions.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPopupViewModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.ChipIcon;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.quickactions.ui.compose.ChipColors;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsChipViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final int CAMERA_DRAWABLE;
    public static final Companion Companion;
    public static final int MICROPHONE_DRAWABLE;
    private final ReadOnlyProperty chip$delegate;
    private final AvControlsPopupViewModel.Factory popupViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getCAMERA_DRAWABLE() {
            return AvControlsChipViewModel.CAMERA_DRAWABLE;
        }

        public final int getMICROPHONE_DRAWABLE() {
            return AvControlsChipViewModel.MICROPHONE_DRAWABLE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AvControlsChipViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AvControlsChipViewModel.class, "chip", "getChip()Lcom/android/systemui/statusbar/quickactions/shared/model/QuickActionChipModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Companion();
        CAMERA_DRAWABLE = R.drawable.av_controls_chip_camera;
        MICROPHONE_DRAWABLE = R.drawable.av_controls_chip_mic;
    }

    public AvControlsChipViewModel(AvControlsChipInteractor avControlsChipInteractor, AvControlsPopupViewModel.Factory factory) {
        super(3, null, false);
        this.popupViewModelFactory = factory;
        StateFlow model = avControlsChipInteractor.getModel();
        AvControlsChipViewModel$special$$inlined$map$1 avControlsChipViewModel$special$$inlined$map$1 = new AvControlsChipViewModel$special$$inlined$map$1();
        avControlsChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = model;
        avControlsChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chip$delegate = hydratedStateOf((Flow) avControlsChipViewModel$special$$inlined$map$1, (AvControlsChipViewModel$special$$inlined$map$1) new QuickActionChipModel.Hidden(QuickActionChipId.AvControlsIndicator.INSTANCE, true)).provideDelegate(this, $$delegatedProperties[0]);
    }

    public static final QuickActionChipModel access$toPopupChipModel(AvControlsChipViewModel avControlsChipViewModel, AvControlsChipModel avControlsChipModel) {
        List listListOf;
        ContentDescription.Resource resource;
        QuickActionChipId.AvControlsIndicator avControlsIndicator = QuickActionChipId.AvControlsIndicator.INSTANCE;
        SensorActivityModel sensorActivityModel = avControlsChipModel.getSensorActivityModel();
        if (sensorActivityModel instanceof SensorActivityModel.Inactive) {
            return new QuickActionChipModel.Hidden(avControlsIndicator, true);
        }
        if (!(sensorActivityModel instanceof SensorActivityModel.Active)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        SensorActivityModel.Active active = (SensorActivityModel.Active) sensorActivityModel;
        int iOrdinal = active.getSensors().ordinal();
        int i = CAMERA_DRAWABLE;
        if (iOrdinal != 0) {
            int i2 = MICROPHONE_DRAWABLE;
            if (iOrdinal == 1) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i2));
            } else {
                if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(i2)});
            }
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i));
        }
        List list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ChipIcon(new Icon.Resource(((Number) it.next()).intValue(), null)));
        }
        ChipColors.AvControlsTheme avControlsTheme = ChipColors.AvControlsTheme.INSTANCE;
        int iOrdinal2 = active.getSensors().ordinal();
        if (iOrdinal2 == 0) {
            resource = new ContentDescription.Resource(R.string.accessibility_camera_in_use);
        } else if (iOrdinal2 == 1) {
            resource = new ContentDescription.Resource(R.string.accessibility_microphone_in_use);
        } else {
            if (iOrdinal2 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            resource = new ContentDescription.Resource(R.string.accessibility_camera_and_microphone_in_use);
        }
        return new QuickActionChipModel.PopupChip(avControlsIndicator, arrayList, null, avControlsTheme, resource, avControlsChipViewModel.popupViewModelFactory, 48);
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue(this, $$delegatedProperties[0]);
    }
}
