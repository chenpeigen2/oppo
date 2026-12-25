package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaCardViewModel {
    MediaCardActionButtonLayout getActionButtonLayout();

    List<MediaSecondaryActionViewModel> getAdditionalActions();

    Icon getBackground();

    MediaColorScheme getColorScheme();

    String getContentDescription();

    MediaDeviceChipViewModel getDeviceSuggestionChip();

    MediaCardGutsViewModel getGuts();

    Icon getIcon();

    Object getKey();

    MediaNavigationViewModel getNavigation();

    Function1 getOnClick();

    Function0 getOnLongClick();

    MediaDeviceChipViewModel getOutputSwitcherChip();

    MediaSecondaryActionViewModel.Action getOutputSwitcherChipButton();

    MediaPlayPauseActionViewModel getPlayPauseAction();

    String getSubtitle();

    String getTitle();
}
