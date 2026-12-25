package com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel;
import com.android.systemui.statusbar.quickactions.shared.model.ChipIcon;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipId;
import com.android.systemui.statusbar.quickactions.shared.model.QuickActionChipModel;
import com.android.systemui.statusbar.quickactions.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel;
import com.android.systemui.statusbar.quickactions.ui.compose.ChipColors;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShareScreenPrivacyIndicatorViewModel extends HydratedActivatable implements StatusBarPopupChipViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReadOnlyProperty chip$delegate;
    private final ShareScreenPrivacyIndicatorPopupViewModel.Factory popupViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ShareScreenPrivacyIndicatorViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ShareScreenPrivacyIndicatorViewModel.class, "chip", "getChip()Lcom/android/systemui/statusbar/quickactions/shared/model/QuickActionChipModel;", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public ShareScreenPrivacyIndicatorViewModel(ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor, ShareScreenPrivacyIndicatorPopupViewModel.Factory factory) {
        super(3, null, false);
        this.popupViewModelFactory = factory;
        StateFlow stateFlowIsChipVisible = shareScreenPrivacyIndicatorInteractor.isChipVisible();
        ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1 shareScreenPrivacyIndicatorViewModel$special$$inlined$map$1 = new ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1();
        shareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowIsChipVisible;
        shareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chip$delegate = hydratedStateOf((Flow) shareScreenPrivacyIndicatorViewModel$special$$inlined$map$1, (ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1) new QuickActionChipModel.Hidden(QuickActionChipId.ShareScreenPrivacyIndicator.INSTANCE, true)).provideDelegate(this, $$delegatedProperties[0]);
    }

    public static final QuickActionChipModel access$toPopupChipModel(ShareScreenPrivacyIndicatorViewModel shareScreenPrivacyIndicatorViewModel, boolean z) {
        return z ? new QuickActionChipModel.PopupChip(QuickActionChipId.ShareScreenPrivacyIndicator.INSTANCE, CollectionsKt__CollectionsJVMKt.listOf(new ChipIcon(new Icon.Resource(R.drawable.ic_share_screen, null))), null, ChipColors.AvControlsTheme.INSTANCE, new ContentDescription.Resource(R.string.share_screen_privacy_indicator_accessibility_label), shareScreenPrivacyIndicatorViewModel.popupViewModelFactory, 48) : new QuickActionChipModel.Hidden(QuickActionChipId.ShareScreenPrivacyIndicator.INSTANCE, true);
    }

    @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupChipViewModel
    public QuickActionChipModel getChip() {
        return (QuickActionChipModel) this.chip$delegate.getValue(this, $$delegatedProperties[0]);
    }
}
