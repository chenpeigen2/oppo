package com.android.systemui.media.remedia.data.model;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import com.android.systemui.media.controls.shared.model.SuggestionData;
import com.android.systemui.media.remedia.shared.model.MediaColorScheme;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.oplus.transition.OplusAnimationController;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaDataModel {
    private final Icon appIcon;
    private final String appName;
    public final int appUid;
    private final Icon background;
    public final boolean canBeDismissed;
    public final boolean canBeScrubbed;
    public final boolean canShowSeekbar;
    private final PendingIntent clickIntent;
    private final MediaColorScheme colorScheme;
    public final long durationMs;
    private final InstanceId instanceId;
    public final boolean isActive;
    public final boolean isExplicit;
    public final boolean isResume;
    public final boolean needsImmediateRemoval;
    private final List<MediaNotificationAction> notificationActions;
    private final List<Integer> notificationActionsCompressed;
    private final MediaDeviceData outputDevice;
    private final String packageName;
    private final MediaButton playbackStateActions;
    public final long positionMs;
    private final Runnable resumeAction;
    private final MediaSessionState state;
    private final String subtitle;
    private final SuggestionData suggestionData;
    private final String title;
    private final MediaSession.Token token;

    public MediaDataModel(InstanceId instanceId, int i, String str, String str2, Icon icon, Icon icon2, String str3, String str4, MediaColorScheme mediaColorScheme, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, MediaDeviceData mediaDeviceData, PendingIntent pendingIntent, MediaSessionState mediaSessionState, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Runnable runnable, boolean z6, SuggestionData suggestionData, MediaSession.Token token, boolean z7) {
        this.instanceId = instanceId;
        this.appUid = i;
        this.packageName = str;
        this.appName = str2;
        this.appIcon = icon;
        this.background = icon2;
        this.title = str3;
        this.subtitle = str4;
        this.colorScheme = mediaColorScheme;
        this.notificationActions = list;
        this.notificationActionsCompressed = list2;
        this.playbackStateActions = mediaButton;
        this.outputDevice = mediaDeviceData;
        this.clickIntent = pendingIntent;
        this.state = mediaSessionState;
        this.durationMs = j;
        this.positionMs = j2;
        this.canShowSeekbar = z;
        this.canBeScrubbed = z2;
        this.canBeDismissed = z3;
        this.isActive = z4;
        this.isResume = z5;
        this.resumeAction = runnable;
        this.isExplicit = z6;
        this.suggestionData = suggestionData;
        this.token = token;
        this.needsImmediateRemoval = z7;
    }

    public static /* synthetic */ MediaDataModel copy$default(MediaDataModel mediaDataModel, long j, long j2, boolean z, boolean z2, int i) {
        InstanceId instanceId;
        int i2;
        long j3;
        InstanceId instanceId2 = mediaDataModel.instanceId;
        int i3 = mediaDataModel.appUid;
        String str = mediaDataModel.packageName;
        String str2 = mediaDataModel.appName;
        Icon icon = mediaDataModel.appIcon;
        Icon icon2 = mediaDataModel.background;
        String str3 = mediaDataModel.title;
        String str4 = mediaDataModel.subtitle;
        MediaColorScheme mediaColorScheme = mediaDataModel.colorScheme;
        List<MediaNotificationAction> list = mediaDataModel.notificationActions;
        List<Integer> list2 = mediaDataModel.notificationActionsCompressed;
        MediaButton mediaButton = mediaDataModel.playbackStateActions;
        MediaDeviceData mediaDeviceData = mediaDataModel.outputDevice;
        PendingIntent pendingIntent = mediaDataModel.clickIntent;
        MediaSessionState mediaSessionState = mediaDataModel.state;
        if ((i & 32768) != 0) {
            instanceId = instanceId2;
            i2 = i3;
            j3 = mediaDataModel.durationMs;
        } else {
            instanceId = instanceId2;
            i2 = i3;
            j3 = j;
        }
        return mediaDataModel.copy(instanceId, i2, str, str2, icon, icon2, str3, str4, mediaColorScheme, list, list2, mediaButton, mediaDeviceData, pendingIntent, mediaSessionState, j3, (i & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? mediaDataModel.positionMs : j2, (i & 131072) != 0 ? mediaDataModel.canShowSeekbar : z, (i & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? mediaDataModel.canBeScrubbed : z2, mediaDataModel.canBeDismissed, mediaDataModel.isActive, mediaDataModel.isResume, mediaDataModel.resumeAction, mediaDataModel.isExplicit, mediaDataModel.suggestionData, mediaDataModel.token, mediaDataModel.needsImmediateRemoval);
    }

    public final InstanceId component1() {
        return this.instanceId;
    }

    public final List<MediaNotificationAction> component10() {
        return this.notificationActions;
    }

    public final List<Integer> component11() {
        return this.notificationActionsCompressed;
    }

    public final MediaButton component12() {
        return this.playbackStateActions;
    }

    public final MediaDeviceData component13() {
        return this.outputDevice;
    }

    public final PendingIntent component14() {
        return this.clickIntent;
    }

    public final MediaSessionState component15() {
        return this.state;
    }

    public final Runnable component23() {
        return this.resumeAction;
    }

    public final SuggestionData component25() {
        return this.suggestionData;
    }

    public final MediaSession.Token component26() {
        return this.token;
    }

    public final String component3() {
        return this.packageName;
    }

    public final String component4() {
        return this.appName;
    }

    public final Icon component5() {
        return this.appIcon;
    }

    public final Icon component6() {
        return this.background;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.subtitle;
    }

    public final MediaColorScheme component9() {
        return this.colorScheme;
    }

    public final MediaDataModel copy(InstanceId instanceId, int i, String str, String str2, Icon icon, Icon icon2, String str3, String str4, MediaColorScheme mediaColorScheme, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, MediaDeviceData mediaDeviceData, PendingIntent pendingIntent, MediaSessionState mediaSessionState, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Runnable runnable, boolean z6, SuggestionData suggestionData, MediaSession.Token token, boolean z7) {
        return new MediaDataModel(instanceId, i, str, str2, icon, icon2, str3, str4, mediaColorScheme, list, list2, mediaButton, mediaDeviceData, pendingIntent, mediaSessionState, j, j2, z, z2, z3, z4, z5, runnable, z6, suggestionData, token, z7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDataModel)) {
            return false;
        }
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        return Intrinsics.areEqual(this.instanceId, mediaDataModel.instanceId) && this.appUid == mediaDataModel.appUid && Intrinsics.areEqual(this.packageName, mediaDataModel.packageName) && Intrinsics.areEqual(this.appName, mediaDataModel.appName) && Intrinsics.areEqual(this.appIcon, mediaDataModel.appIcon) && Intrinsics.areEqual(this.background, mediaDataModel.background) && Intrinsics.areEqual(this.title, mediaDataModel.title) && Intrinsics.areEqual(this.subtitle, mediaDataModel.subtitle) && Intrinsics.areEqual(this.colorScheme, mediaDataModel.colorScheme) && Intrinsics.areEqual(this.notificationActions, mediaDataModel.notificationActions) && Intrinsics.areEqual(this.notificationActionsCompressed, mediaDataModel.notificationActionsCompressed) && Intrinsics.areEqual(this.playbackStateActions, mediaDataModel.playbackStateActions) && Intrinsics.areEqual(this.outputDevice, mediaDataModel.outputDevice) && Intrinsics.areEqual(this.clickIntent, mediaDataModel.clickIntent) && Intrinsics.areEqual(this.state, mediaDataModel.state) && this.durationMs == mediaDataModel.durationMs && this.positionMs == mediaDataModel.positionMs && this.canShowSeekbar == mediaDataModel.canShowSeekbar && this.canBeScrubbed == mediaDataModel.canBeScrubbed && this.canBeDismissed == mediaDataModel.canBeDismissed && this.isActive == mediaDataModel.isActive && this.isResume == mediaDataModel.isResume && Intrinsics.areEqual(this.resumeAction, mediaDataModel.resumeAction) && this.isExplicit == mediaDataModel.isExplicit && Intrinsics.areEqual(this.suggestionData, mediaDataModel.suggestionData) && Intrinsics.areEqual(this.token, mediaDataModel.token) && this.needsImmediateRemoval == mediaDataModel.needsImmediateRemoval;
    }

    public final Icon getAppIcon() {
        return this.appIcon;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final int getAppUid() {
        return this.appUid;
    }

    public final Icon getBackground() {
        return this.background;
    }

    public final boolean getCanBeDismissed() {
        return this.canBeDismissed;
    }

    public final boolean getCanBeScrubbed() {
        return this.canBeScrubbed;
    }

    public final boolean getCanShowSeekbar() {
        return this.canShowSeekbar;
    }

    public final PendingIntent getClickIntent() {
        return this.clickIntent;
    }

    public final MediaColorScheme getColorScheme() {
        return this.colorScheme;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final boolean getNeedsImmediateRemoval() {
        return this.needsImmediateRemoval;
    }

    public final List<MediaNotificationAction> getNotificationActions() {
        return this.notificationActions;
    }

    public final List<Integer> getNotificationActionsCompressed() {
        return this.notificationActionsCompressed;
    }

    public final MediaDeviceData getOutputDevice() {
        return this.outputDevice;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final MediaButton getPlaybackStateActions() {
        return this.playbackStateActions;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final Runnable getResumeAction() {
        return this.resumeAction;
    }

    public final MediaSessionState getState() {
        return this.state;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final SuggestionData getSuggestionData() {
        return this.suggestionData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final MediaSession.Token getToken() {
        return this.token;
    }

    public final int hashCode() {
        int iHashCode = (this.appIcon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.appUid, this.instanceId.hashCode() * 31, 31), 31, this.packageName), 31, this.appName)) * 31;
        Icon icon = this.background;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (icon == null ? 0 : icon.hashCode())) * 31, 31, this.title), 31, this.subtitle);
        MediaColorScheme mediaColorScheme = this.colorScheme;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM + (mediaColorScheme == null ? 0 : mediaColorScheme.hashCode())) * 31, 31, this.notificationActions), 31, this.notificationActionsCompressed);
        MediaButton mediaButton = this.playbackStateActions;
        int iHashCode2 = (iM2 + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31;
        MediaDeviceData mediaDeviceData = this.outputDevice;
        int iHashCode3 = (iHashCode2 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31;
        PendingIntent pendingIntent = this.clickIntent;
        int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.state.hashCode() + ((iHashCode3 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31)) * 31, 31, this.durationMs), 31, this.positionMs), 31, this.canShowSeekbar), 31, this.canBeScrubbed), 31, this.canBeDismissed), 31, this.isActive), 31, this.isResume);
        Runnable runnable = this.resumeAction;
        int iM4 = ChangeSize$$ExternalSyntheticOutline0.m((iM3 + (runnable == null ? 0 : runnable.hashCode())) * 31, 31, this.isExplicit);
        SuggestionData suggestionData = this.suggestionData;
        int iHashCode4 = (iM4 + (suggestionData == null ? 0 : suggestionData.hashCode())) * 31;
        MediaSession.Token token = this.token;
        return Boolean.hashCode(this.needsImmediateRemoval) + ((iHashCode4 + (token != null ? token.hashCode() : 0)) * 31);
    }

    public String toString() {
        InstanceId instanceId = this.instanceId;
        String str = this.packageName;
        String str2 = this.appName;
        Icon icon = this.appIcon;
        Icon icon2 = this.background;
        String str3 = this.title;
        String str4 = this.subtitle;
        MediaColorScheme mediaColorScheme = this.colorScheme;
        List<MediaNotificationAction> list = this.notificationActions;
        List<Integer> list2 = this.notificationActionsCompressed;
        MediaButton mediaButton = this.playbackStateActions;
        MediaDeviceData mediaDeviceData = this.outputDevice;
        PendingIntent pendingIntent = this.clickIntent;
        MediaSessionState mediaSessionState = this.state;
        Runnable runnable = this.resumeAction;
        SuggestionData suggestionData = this.suggestionData;
        MediaSession.Token token = this.token;
        StringBuilder sb = new StringBuilder("MediaDataModel(instanceId=");
        sb.append(instanceId);
        sb.append(", appUid=");
        sb.append(this.appUid);
        sb.append(", packageName=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", appName=", str2, ", appIcon=");
        sb.append(icon);
        sb.append(", background=");
        sb.append(icon2);
        sb.append(", title=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str3, ", subtitle=", str4, ", colorScheme=");
        sb.append(mediaColorScheme);
        sb.append(", notificationActions=");
        sb.append(list);
        sb.append(", notificationActionsCompressed=");
        sb.append(list2);
        sb.append(", playbackStateActions=");
        sb.append(mediaButton);
        sb.append(", outputDevice=");
        sb.append(mediaDeviceData);
        sb.append(", clickIntent=");
        sb.append(pendingIntent);
        sb.append(", state=");
        sb.append(mediaSessionState);
        sb.append(", durationMs=");
        sb.append(this.durationMs);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", positionMs=", this.positionMs, ", canShowSeekbar=");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", canBeScrubbed=", ", canBeDismissed=", sb, this.canShowSeekbar, this.canBeScrubbed);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isActive=", ", isResume=", sb, this.canBeDismissed, this.isActive);
        sb.append(this.isResume);
        sb.append(", resumeAction=");
        sb.append(runnable);
        sb.append(", isExplicit=");
        sb.append(this.isExplicit);
        sb.append(", suggestionData=");
        sb.append(suggestionData);
        sb.append(", token=");
        sb.append(token);
        sb.append(", needsImmediateRemoval=");
        sb.append(this.needsImmediateRemoval);
        sb.append(")");
        return sb.toString();
    }
}
