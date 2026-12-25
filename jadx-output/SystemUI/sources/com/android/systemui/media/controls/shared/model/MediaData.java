package com.android.systemui.media.controls.shared.model;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.models.player.OplusMediaDataEx;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaData {
    public static final Companion Companion = new Companion();
    private final List<MediaNotificationAction> actions;
    private final List<Integer> actionsToShowInCompact;
    public boolean active;
    private final String app;
    private final Icon appIcon;
    public final int appUid;
    private final CharSequence artist;
    private final Icon artwork;
    private final PendingIntent clickIntent;
    public long createdTimestampMillis;
    private final MediaDeviceData device;
    public boolean hasCheckedForResume;
    public final boolean initialized;
    private final InstanceId instanceId;
    public final boolean isClearable;
    public final boolean isExplicit;
    private final Boolean isPlaying;
    public long lastActive;
    public boolean mediaCustNotification;
    private final OplusMediaDataEx mediaDataEx;
    private final String notificationKey;
    private final String packageName;
    public int playbackLocation;
    private Runnable resumeAction;
    private final Double resumeProgress;
    public boolean resumption;
    private final MediaButton semanticActions;
    private final CharSequence song;
    private final SuggestionData suggestionData;
    private final MediaSession.Token token;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ MediaData(int i, boolean z, String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List list, List list2, MediaButton mediaButton, String str2, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, boolean z2, Runnable runnable, int i2, String str3, boolean z3, Boolean bool, boolean z4, long j, long j2, InstanceId instanceId, int i3, boolean z5, Double d, OplusMediaDataEx oplusMediaDataEx, int i4) {
        this((i4 & 1) != 0 ? -1 : i, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? null : str, (i4 & 8) != 0 ? null : icon, (i4 & 16) != 0 ? null : charSequence, (i4 & 32) != 0 ? null : charSequence2, (i4 & 64) != 0 ? null : icon2, (i4 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i4 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i4 & 512) != 0 ? null : mediaButton, (i4 & 1024) != 0 ? "INVALID" : str2, (i4 & 2048) != 0 ? null : token, (i4 & 4096) != 0 ? null : pendingIntent, (i4 & 8192) != 0 ? null : mediaDeviceData, null, (32768 & i4) != 0 ? true : z2, (65536 & i4) != 0 ? null : runnable, (131072 & i4) != 0 ? 0 : i2, (262144 & i4) == 0, (524288 & i4) != 0 ? null : str3, (1048576 & i4) != 0 ? false : z3, (2097152 & i4) != 0 ? null : bool, (4194304 & i4) != 0 ? true : z4, (8388608 & i4) != 0 ? 0L : j, (16777216 & i4) == 0 ? j2 : 0L, false, (67108864 & i4) != 0 ? InstanceId.fakeInstanceId(-1) : instanceId, (134217728 & i4) != 0 ? -1 : i3, (268435456 & i4) != 0 ? false : z5, (536870912 & i4) != 0 ? null : d, (i4 & 1073741824) != 0 ? new OplusMediaDataEx() : oplusMediaDataEx);
    }

    public static /* synthetic */ MediaData copy$default(MediaData mediaData, int i, CharSequence charSequence, CharSequence charSequence2, Icon icon, List list, List list2, MediaButton mediaButton, String str, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, SuggestionData suggestionData, Runnable runnable, String str2, Boolean bool, long j, long j2, InstanceId instanceId, int i2, OplusMediaDataEx oplusMediaDataEx, int i3) {
        boolean z;
        long j3;
        OplusMediaDataEx oplusMediaDataEx2;
        Double d;
        int i4 = (i3 & 1) != 0 ? mediaData.userId : i;
        boolean z2 = mediaData.initialized;
        String str3 = mediaData.app;
        Icon icon2 = mediaData.appIcon;
        CharSequence charSequence3 = (i3 & 16) != 0 ? mediaData.artist : charSequence;
        CharSequence charSequence4 = (i3 & 32) != 0 ? mediaData.song : charSequence2;
        Icon icon3 = (i3 & 64) != 0 ? mediaData.artwork : icon;
        List list3 = (i3 & 128) != 0 ? mediaData.actions : list;
        List list4 = (i3 & 256) != 0 ? mediaData.actionsToShowInCompact : list2;
        MediaButton mediaButton2 = (i3 & 512) != 0 ? mediaData.semanticActions : mediaButton;
        String str4 = (i3 & 1024) != 0 ? mediaData.packageName : str;
        MediaSession.Token token = (i3 & 2048) != 0 ? mediaData.token : null;
        PendingIntent pendingIntent2 = (i3 & 4096) != 0 ? mediaData.clickIntent : pendingIntent;
        MediaDeviceData mediaDeviceData2 = (i3 & 8192) != 0 ? mediaData.device : mediaDeviceData;
        int i5 = i4;
        SuggestionData suggestionData2 = (i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? mediaData.suggestionData : suggestionData;
        boolean z3 = (32768 & i3) != 0 ? mediaData.active : false;
        Runnable runnable2 = (65536 & i3) != 0 ? mediaData.resumeAction : runnable;
        int i6 = mediaData.playbackLocation;
        boolean z4 = (i3 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? mediaData.resumption : true;
        String str5 = (i3 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? mediaData.notificationKey : str2;
        boolean z5 = (i3 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? mediaData.hasCheckedForResume : true;
        Boolean bool2 = (i3 & 2097152) != 0 ? mediaData.isPlaying : bool;
        boolean z6 = (i3 & 4194304) != 0 ? mediaData.isClearable : true;
        if ((i3 & 8388608) != 0) {
            z = z2;
            j3 = mediaData.lastActive;
        } else {
            z = z2;
            j3 = j;
        }
        long j4 = (i3 & 16777216) != 0 ? mediaData.createdTimestampMillis : j2;
        boolean z7 = mediaData.mediaCustNotification;
        InstanceId instanceId2 = (i3 & 67108864) != 0 ? mediaData.instanceId : instanceId;
        int i7 = (i3 & 134217728) != 0 ? mediaData.appUid : i2;
        boolean z8 = mediaData.isExplicit;
        boolean z9 = z;
        Double d2 = mediaData.resumeProgress;
        if ((i3 & 1073741824) != 0) {
            d = d2;
            oplusMediaDataEx2 = mediaData.mediaDataEx;
        } else {
            oplusMediaDataEx2 = oplusMediaDataEx;
            d = d2;
        }
        return mediaData.copy(i5, z9, str3, icon2, charSequence3, charSequence4, icon3, list3, list4, mediaButton2, str4, token, pendingIntent2, mediaDeviceData2, suggestionData2, z3, runnable2, i6, z4, str5, z5, bool2, z6, j3, j4, z7, instanceId2, i7, z8, d, oplusMediaDataEx2);
    }

    public final MediaButton component10() {
        return this.semanticActions;
    }

    public final String component11() {
        return this.packageName;
    }

    public final MediaSession.Token component12() {
        return this.token;
    }

    public final PendingIntent component13() {
        return this.clickIntent;
    }

    public final MediaDeviceData component14() {
        return this.device;
    }

    public final SuggestionData component15() {
        return this.suggestionData;
    }

    public final Runnable component17() {
        return this.resumeAction;
    }

    public final String component20() {
        return this.notificationKey;
    }

    public final Boolean component22() {
        return this.isPlaying;
    }

    public final InstanceId component27() {
        return this.instanceId;
    }

    public final String component3() {
        return this.app;
    }

    public final Double component30() {
        return this.resumeProgress;
    }

    public final OplusMediaDataEx component31() {
        return this.mediaDataEx;
    }

    public final Icon component4() {
        return this.appIcon;
    }

    public final CharSequence component5() {
        return this.artist;
    }

    public final CharSequence component6() {
        return this.song;
    }

    public final Icon component7() {
        return this.artwork;
    }

    public final List<MediaNotificationAction> component8() {
        return this.actions;
    }

    public final List<Integer> component9() {
        return this.actionsToShowInCompact;
    }

    public final MediaData copy(int i, boolean z, String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, String str2, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, SuggestionData suggestionData, boolean z2, Runnable runnable, int i2, boolean z3, String str3, boolean z4, Boolean bool, boolean z5, long j, long j2, boolean z6, InstanceId instanceId, int i3, boolean z7, Double d, OplusMediaDataEx oplusMediaDataEx) {
        return new MediaData(i, z, str, icon, charSequence, charSequence2, icon2, list, list2, mediaButton, str2, token, pendingIntent, mediaDeviceData, suggestionData, z2, runnable, i2, z3, str3, z4, bool, z5, j, j2, z6, instanceId, i3, z7, d, oplusMediaDataEx);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaData)) {
            return false;
        }
        MediaData mediaData = (MediaData) obj;
        return this.userId == mediaData.userId && this.initialized == mediaData.initialized && Intrinsics.areEqual(this.app, mediaData.app) && Intrinsics.areEqual(this.appIcon, mediaData.appIcon) && Intrinsics.areEqual(this.artist, mediaData.artist) && Intrinsics.areEqual(this.song, mediaData.song) && Intrinsics.areEqual(this.artwork, mediaData.artwork) && Intrinsics.areEqual(this.actions, mediaData.actions) && Intrinsics.areEqual(this.actionsToShowInCompact, mediaData.actionsToShowInCompact) && Intrinsics.areEqual(this.semanticActions, mediaData.semanticActions) && Intrinsics.areEqual(this.packageName, mediaData.packageName) && Intrinsics.areEqual(this.token, mediaData.token) && Intrinsics.areEqual(this.clickIntent, mediaData.clickIntent) && Intrinsics.areEqual(this.device, mediaData.device) && Intrinsics.areEqual(this.suggestionData, mediaData.suggestionData) && this.active == mediaData.active && Intrinsics.areEqual(this.resumeAction, mediaData.resumeAction) && this.playbackLocation == mediaData.playbackLocation && this.resumption == mediaData.resumption && Intrinsics.areEqual(this.notificationKey, mediaData.notificationKey) && this.hasCheckedForResume == mediaData.hasCheckedForResume && Intrinsics.areEqual(this.isPlaying, mediaData.isPlaying) && this.isClearable == mediaData.isClearable && this.lastActive == mediaData.lastActive && this.createdTimestampMillis == mediaData.createdTimestampMillis && this.mediaCustNotification == mediaData.mediaCustNotification && Intrinsics.areEqual(this.instanceId, mediaData.instanceId) && this.appUid == mediaData.appUid && this.isExplicit == mediaData.isExplicit && Intrinsics.areEqual(this.resumeProgress, mediaData.resumeProgress) && Intrinsics.areEqual(this.mediaDataEx, mediaData.mediaDataEx);
    }

    public final List<MediaNotificationAction> getActions() {
        return this.actions;
    }

    public final List<Integer> getActionsToShowInCompact() {
        return this.actionsToShowInCompact;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getApp() {
        return this.app;
    }

    public final Icon getAppIcon() {
        return this.appIcon;
    }

    public final int getAppUid() {
        return this.appUid;
    }

    public final CharSequence getArtist() {
        return this.artist;
    }

    public final Icon getArtwork() {
        return this.artwork;
    }

    public final PendingIntent getClickIntent() {
        return this.clickIntent;
    }

    public final long getCreatedTimestampMillis() {
        return this.createdTimestampMillis;
    }

    public final MediaDeviceData getDevice() {
        return this.device;
    }

    public final boolean getHasCheckedForResume() {
        return this.hasCheckedForResume;
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    public final InstanceId getInstanceId() {
        return this.instanceId;
    }

    public final long getLastActive() {
        return this.lastActive;
    }

    public final boolean getMediaCustNotification() {
        return this.mediaCustNotification;
    }

    public final OplusMediaDataEx getMediaDataEx() {
        return this.mediaDataEx;
    }

    public final String getNotificationKey() {
        return this.notificationKey;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final int getPlaybackLocation() {
        return this.playbackLocation;
    }

    public final Runnable getResumeAction() {
        return this.resumeAction;
    }

    public final Double getResumeProgress() {
        return this.resumeProgress;
    }

    public final boolean getResumption() {
        return this.resumption;
    }

    public final MediaButton getSemanticActions() {
        return this.semanticActions;
    }

    public final CharSequence getSong() {
        return this.song;
    }

    public final SuggestionData getSuggestionData() {
        return this.suggestionData;
    }

    public final MediaSession.Token getToken() {
        return this.token;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.initialized);
        String str = this.app;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Icon icon = this.appIcon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        CharSequence charSequence = this.artist;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.song;
        int iHashCode4 = (iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        Icon icon2 = this.artwork;
        int iM2 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode4 + (icon2 == null ? 0 : icon2.hashCode())) * 31, 31, this.actions), 31, this.actionsToShowInCompact);
        MediaButton mediaButton = this.semanticActions;
        int iM3 = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iM2 + (mediaButton == null ? 0 : mediaButton.hashCode())) * 31, 31, this.packageName);
        MediaSession.Token token = this.token;
        int iHashCode5 = (iM3 + (token == null ? 0 : token.hashCode())) * 31;
        PendingIntent pendingIntent = this.clickIntent;
        int iHashCode6 = (iHashCode5 + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        MediaDeviceData mediaDeviceData = this.device;
        int iHashCode7 = (iHashCode6 + (mediaDeviceData == null ? 0 : mediaDeviceData.hashCode())) * 31;
        SuggestionData suggestionData = this.suggestionData;
        int iM4 = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode7 + (suggestionData == null ? 0 : suggestionData.hashCode())) * 31, 31, this.active);
        Runnable runnable = this.resumeAction;
        int iM5 = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.playbackLocation, (iM4 + (runnable == null ? 0 : runnable.hashCode())) * 31, 31), 31, this.resumption);
        String str2 = this.notificationKey;
        int iM6 = ChangeSize$$ExternalSyntheticOutline0.m((iM5 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.hasCheckedForResume);
        Boolean bool = this.isPlaying;
        int iM7 = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.appUid, (this.instanceId.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM6 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.isClearable), 31, this.lastActive), 31, this.createdTimestampMillis), 31, this.mediaCustNotification)) * 31, 31), 31, this.isExplicit);
        Double d = this.resumeProgress;
        return this.mediaDataEx.hashCode() + ((iM7 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final Boolean isPlaying() {
        return this.isPlaying;
    }

    public final void setActive(boolean z) {
        this.active = z;
    }

    public final void setCreatedTimestampMillis(long j) {
        this.createdTimestampMillis = j;
    }

    public final void setHasCheckedForResume(boolean z) {
        this.hasCheckedForResume = z;
    }

    public final void setLastActive(long j) {
        this.lastActive = j;
    }

    public final void setMediaCustNotification(boolean z) {
        this.mediaCustNotification = z;
    }

    public final void setPlaybackLocation(int i) {
        this.playbackLocation = i;
    }

    public final void setResumeAction(Runnable runnable) {
        this.resumeAction = runnable;
    }

    public final void setResumption(boolean z) {
        this.resumption = z;
    }

    public String toString() {
        String str = this.app;
        Icon icon = this.appIcon;
        CharSequence charSequence = this.artist;
        CharSequence charSequence2 = this.song;
        Icon icon2 = this.artwork;
        List<MediaNotificationAction> list = this.actions;
        List<Integer> list2 = this.actionsToShowInCompact;
        MediaButton mediaButton = this.semanticActions;
        String str2 = this.packageName;
        MediaSession.Token token = this.token;
        PendingIntent pendingIntent = this.clickIntent;
        MediaDeviceData mediaDeviceData = this.device;
        SuggestionData suggestionData = this.suggestionData;
        boolean z = this.active;
        Runnable runnable = this.resumeAction;
        int i = this.playbackLocation;
        boolean z2 = this.resumption;
        String str3 = this.notificationKey;
        boolean z3 = this.hasCheckedForResume;
        Boolean bool = this.isPlaying;
        long j = this.lastActive;
        long j2 = this.createdTimestampMillis;
        boolean z4 = this.mediaCustNotification;
        InstanceId instanceId = this.instanceId;
        Double d = this.resumeProgress;
        OplusMediaDataEx oplusMediaDataEx = this.mediaDataEx;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("MediaData(userId=", this.userId, ", initialized=", ", app=", this.initialized);
        sbM.append(str);
        sbM.append(", appIcon=");
        sbM.append(icon);
        sbM.append(", artist=");
        sbM.append((Object) charSequence);
        sbM.append(", song=");
        sbM.append((Object) charSequence2);
        sbM.append(", artwork=");
        sbM.append(icon2);
        sbM.append(", actions=");
        sbM.append(list);
        sbM.append(", actionsToShowInCompact=");
        sbM.append(list2);
        sbM.append(", semanticActions=");
        sbM.append(mediaButton);
        sbM.append(", packageName=");
        sbM.append(str2);
        sbM.append(", token=");
        sbM.append(token);
        sbM.append(", clickIntent=");
        sbM.append(pendingIntent);
        sbM.append(", device=");
        sbM.append(mediaDeviceData);
        sbM.append(", suggestionData=");
        sbM.append(suggestionData);
        sbM.append(", active=");
        sbM.append(z);
        sbM.append(", resumeAction=");
        sbM.append(runnable);
        sbM.append(", playbackLocation=");
        sbM.append(i);
        sbM.append(", resumption=");
        DeviceItem$$ExternalSyntheticOutline0.m(", notificationKey=", str3, ", hasCheckedForResume=", sbM, z2);
        sbM.append(z3);
        sbM.append(", isPlaying=");
        sbM.append(bool);
        sbM.append(", isClearable=");
        sbM.append(this.isClearable);
        sbM.append(", lastActive=");
        sbM.append(j);
        DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ", createdTimestampMillis=", j2, ", mediaCustNotification=");
        sbM.append(z4);
        sbM.append(", instanceId=");
        sbM.append(instanceId);
        sbM.append(", appUid=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.appUid, ", isExplicit=", ", resumeProgress=", sbM, this.isExplicit);
        sbM.append(d);
        sbM.append(", mediaDataEx=");
        sbM.append(oplusMediaDataEx);
        sbM.append(")");
        return sbM.toString();
    }

    public MediaData(int i, boolean z, String str, Icon icon, CharSequence charSequence, CharSequence charSequence2, Icon icon2, List<MediaNotificationAction> list, List<Integer> list2, MediaButton mediaButton, String str2, MediaSession.Token token, PendingIntent pendingIntent, MediaDeviceData mediaDeviceData, SuggestionData suggestionData, boolean z2, Runnable runnable, int i2, boolean z3, String str3, boolean z4, Boolean bool, boolean z5, long j, long j2, boolean z6, InstanceId instanceId, int i3, boolean z7, Double d, OplusMediaDataEx oplusMediaDataEx) {
        this.userId = i;
        this.initialized = z;
        this.app = str;
        this.appIcon = icon;
        this.artist = charSequence;
        this.song = charSequence2;
        this.artwork = icon2;
        this.actions = list;
        this.actionsToShowInCompact = list2;
        this.semanticActions = mediaButton;
        this.packageName = str2;
        this.token = token;
        this.clickIntent = pendingIntent;
        this.device = mediaDeviceData;
        this.suggestionData = suggestionData;
        this.active = z2;
        this.resumeAction = runnable;
        this.playbackLocation = i2;
        this.resumption = z3;
        this.notificationKey = str3;
        this.hasCheckedForResume = z4;
        this.isPlaying = bool;
        this.isClearable = z5;
        this.lastActive = j;
        this.createdTimestampMillis = j2;
        this.mediaCustNotification = z6;
        this.instanceId = instanceId;
        this.appUid = i3;
        this.isExplicit = z7;
        this.resumeProgress = d;
        this.mediaDataEx = oplusMediaDataEx;
    }
}
