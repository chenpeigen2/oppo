package com.android.systemui.media.remedia.domain.model;

import com.android.internal.logging.InstanceId;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.shared.model.MediaCardActionButtonLayout;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaSessionModel {
    MediaCardActionButtonLayout getActionButtonLayout();

    List<MediaActionModel.Action> getAdditionalActions();

    Icon getAppIcon();

    String getAppName();

    Icon getBackground();

    boolean getCanBeHidden();

    boolean getCanBeScrubbed();

    boolean getCanShowSeekbar();

    MediaColorScheme getColorScheme();

    long getDurationMs();

    InstanceId getKey();

    MediaActionModel getLeftAction();

    Function1 getOnClick();

    Function1 getOnSessionVisible();

    MediaOutputDeviceModel getOutputDevice();

    String getPackageName();

    MediaActionModel getPlayPauseAction();

    long getPositionMs();

    MediaActionModel getRightAction();

    MediaSessionState getState();

    String getSubtitle();

    MediaOutputDeviceModel getSuggestedOutputDevice();

    String getTitle();

    int getUid();
}
