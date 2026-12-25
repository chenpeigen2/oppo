package com.android.systemui.screencapture.record.ui.viewmodel;

import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureRecordViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadOnlyProperty isLargeScreen$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ScreenCaptureRecordViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScreenCaptureRecordViewModel.class, "isLargeScreen", "isLargeScreen()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public ScreenCaptureRecordViewModel(ScreenCaptureUiInteractor screenCaptureUiInteractor) {
        super(3, null, false);
        this.isLargeScreen$delegate = hydratedStateOf(screenCaptureUiInteractor.isLargeScreen()).provideDelegate(this, $$delegatedProperties[0]);
    }

    public final boolean isLargeScreen$2() {
        return ((Boolean) this.isLargeScreen$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }
}
