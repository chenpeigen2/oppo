package com.android.systemui.statusbar.systemstatusicons.profile.ui.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.State;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.profile.domain.interactor.ManagedProfileInteractor;
import com.android.systemui.statusbar.policy.profile.shared.model.ProfileInfo;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ManagedProfileIconViewModel extends HydratedActivatable implements SystemStatusIconViewModel.Default {
    private final Context context;
    private final State profileInfo$delegate;
    private final String slotName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        ManagedProfileIconViewModel create(Context context);
    }

    public ManagedProfileIconViewModel(Context context, ManagedProfileInteractor managedProfileInteractor) {
        super(3, null, false);
        this.context = context;
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.status_bar_system_status_icons_in_compose to be enabled.");
        this.slotName = context.getString(17042150);
        this.profileInfo$delegate = hydratedStateOf(managedProfileInteractor.getCurrentProfileInfo(), null, null);
    }

    private final ProfileInfo getProfileInfo() {
        return (ProfileInfo) this.profileInfo$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default
    public Icon getIcon() throws Resources.NotFoundException {
        ProfileInfo profileInfo = getProfileInfo();
        String string = null;
        if (profileInfo == null) {
            return null;
        }
        String contentDescription = profileInfo.getContentDescription();
        if (contentDescription != null && !StringsKt__StringsKt.isBlank(contentDescription)) {
            string = contentDescription;
        }
        if (string == null) {
            string = this.context.getResources().getString(R.string.accessibility_managed_profile);
        }
        return new Icon.Resource(profileInfo.getIconResId(), new ContentDescription.Loaded(string));
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public String getSlotName() {
        return this.slotName;
    }

    @Override // com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel.Default, com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconViewModel
    public boolean getVisible() {
        return getProfileInfo() != null;
    }
}
