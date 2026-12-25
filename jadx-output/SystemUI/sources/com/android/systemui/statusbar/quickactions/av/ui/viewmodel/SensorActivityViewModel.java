package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import android.graphics.drawable.Drawable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SensorActivityViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(SensorActivityViewModel.class, "showSensorAccessSection", "getShowSensorAccessSection()Z", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, SensorActivityViewModel.class, "activeAppsSensorSectionSummary", "getActiveAppsSensorSectionSummary()Lcom/android/systemui/statusbar/quickactions/av/ui/viewmodel/SensorAccessSummary;", 0), new PropertyReference1Impl(SensorActivityViewModel.class, "activeAppsSensorSectionSupportText", "getActiveAppsSensorSectionSupportText()Ljava/lang/Integer;", 0), new PropertyReference1Impl(SensorActivityViewModel.class, "activeAppsIconDrawable", "getActiveAppsIconDrawable()Landroid/graphics/drawable/Drawable;", 0), new PropertyReference1Impl(SensorActivityViewModel.class, "appDetails", "getAppDetails()Ljava/util/List;", 0)};
    private final ReadOnlyProperty activeAppsIconDrawable$delegate;
    private final ReadOnlyProperty activeAppsSensorSectionSummary$delegate;
    private final ReadOnlyProperty activeAppsSensorSectionSupportText$delegate;
    private final ReadOnlyProperty appDetails$delegate;
    private final AvControlsChipInteractor avControlsChipInteractor;
    private final Flow sensorAccessList;
    private final Function1 setCurrentPage;
    private final ReadOnlyProperty showSensorAccessSection$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        SensorActivityViewModel create(Function1 function1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SensorActivityViewModel(AvControlsChipInteractor avControlsChipInteractor, Function1 function1) {
        int i = 3;
        super(i, null, false);
        this.avControlsChipInteractor = avControlsChipInteractor;
        this.setCurrentPage = function1;
        StateFlow model = avControlsChipInteractor.getModel();
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$2 = new SensorActivityViewModel$special$$inlined$map$2(5);
        sensorActivityViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = model;
        VarHandle.storeStoreFence();
        this.sensorAccessList = sensorActivityViewModel$special$$inlined$map$2;
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$22 = new SensorActivityViewModel$special$$inlined$map$2(0 == true ? 1 : 0);
        sensorActivityViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = sensorActivityViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf((Flow) sensorActivityViewModel$special$$inlined$map$22, (SensorActivityViewModel$special$$inlined$map$2) Boolean.FALSE);
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.showSensorAccessSection$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$23 = new SensorActivityViewModel$special$$inlined$map$2(1);
        sensorActivityViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = sensorActivityViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.activeAppsSensorSectionSummary$delegate = hydratedStateOf(sensorActivityViewModel$special$$inlined$map$23, (SensorActivityViewModel$special$$inlined$map$2) null).provideDelegate(this, kPropertyArr[1]);
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$24 = new SensorActivityViewModel$special$$inlined$map$2(2);
        sensorActivityViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = sensorActivityViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.activeAppsSensorSectionSupportText$delegate = hydratedStateOf(sensorActivityViewModel$special$$inlined$map$24, (SensorActivityViewModel$special$$inlined$map$2) null).provideDelegate(this, kPropertyArr[2]);
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$25 = new SensorActivityViewModel$special$$inlined$map$2(i);
        sensorActivityViewModel$special$$inlined$map$25.$this_unsafeTransform$inlined = sensorActivityViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.activeAppsIconDrawable$delegate = hydratedStateOf(sensorActivityViewModel$special$$inlined$map$25, (SensorActivityViewModel$special$$inlined$map$2) null).provideDelegate(this, kPropertyArr[3]);
        SensorActivityViewModel$special$$inlined$map$2 sensorActivityViewModel$special$$inlined$map$26 = new SensorActivityViewModel$special$$inlined$map$2(4);
        sensorActivityViewModel$special$$inlined$map$26.$this_unsafeTransform$inlined = sensorActivityViewModel$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.appDetails$delegate = hydratedStateOf((Flow) sensorActivityViewModel$special$$inlined$map$26, (SensorActivityViewModel$special$$inlined$map$2) CollectionsKt__CollectionsKt.emptyList()).provideDelegate(this, kPropertyArr[4]);
    }

    public final void closeApp(String str) {
        this.avControlsChipInteractor.closeApp(str);
    }

    public final void enterDedicatedPage() {
        this.setCurrentPage.invoke(PageType.SENSOR_ACTIVITY);
    }

    public final Drawable getActiveAppsIconDrawable() {
        return (Drawable) this.activeAppsIconDrawable$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final SensorAccessSummary getActiveAppsSensorSectionSummary() {
        return (SensorAccessSummary) this.activeAppsSensorSectionSummary$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Integer getActiveAppsSensorSectionSupportText() {
        return (Integer) this.activeAppsSensorSectionSupportText$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final List<AppDetailUiState> getAppDetails() {
        return (List) this.appDetails$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final boolean getShowSensorAccessSection() {
        return ((Boolean) this.showSensorAccessSection$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void manageApp(String str) {
        this.avControlsChipInteractor.manageApp(str);
    }

    public final void openPrivacyDashboard() {
        this.avControlsChipInteractor.openPrivacyDashboard();
    }
}
