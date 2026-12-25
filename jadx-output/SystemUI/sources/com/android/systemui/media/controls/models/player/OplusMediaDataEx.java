package com.android.systemui.media.controls.models.player;

import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.models.player.MediaActionPriority;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataEx {
    private CharSequence artist2;
    private String artworkColor;
    public long duration;
    public int immersiveFullBgMode;
    private OplusMediaLyricData lyricData;
    public boolean lyricSupport;
    private MediaActionPriority mediaActionPriority;
    private MediaActionPriority mediaActionPriorityQs;
    private MediaMetadata metadata;
    public boolean noUpdateTime;
    public volatile int preState;
    private PlaybackState state;

    public OplusMediaDataEx(CharSequence charSequence, boolean z, MediaMetadata mediaMetadata, PlaybackState playbackState, int i, MediaActionPriority mediaActionPriority, MediaActionPriority mediaActionPriority2, long j, String str, OplusMediaLyricData oplusMediaLyricData, boolean z2, int i2) {
        this.artist2 = charSequence;
        this.noUpdateTime = z;
        this.metadata = mediaMetadata;
        this.state = playbackState;
        this.preState = i;
        this.mediaActionPriority = mediaActionPriority;
        this.mediaActionPriorityQs = mediaActionPriority2;
        this.duration = j;
        this.artworkColor = str;
        this.lyricData = oplusMediaLyricData;
        this.lyricSupport = z2;
        this.immersiveFullBgMode = i2;
    }

    public static /* synthetic */ OplusMediaDataEx copy$default(OplusMediaDataEx oplusMediaDataEx, MediaMetadata mediaMetadata, PlaybackState playbackState, int i, long j, boolean z, int i2, int i3) {
        CharSequence charSequence = oplusMediaDataEx.artist2;
        boolean z2 = oplusMediaDataEx.noUpdateTime;
        if ((i3 & 4) != 0) {
            mediaMetadata = oplusMediaDataEx.metadata;
        }
        return oplusMediaDataEx.copy(charSequence, z2, mediaMetadata, (i3 & 8) != 0 ? oplusMediaDataEx.state : playbackState, (i3 & 16) != 0 ? oplusMediaDataEx.preState : i, oplusMediaDataEx.mediaActionPriority, oplusMediaDataEx.mediaActionPriorityQs, (i3 & 128) != 0 ? oplusMediaDataEx.duration : j, oplusMediaDataEx.artworkColor, oplusMediaDataEx.lyricData, (i3 & 1024) != 0 ? oplusMediaDataEx.lyricSupport : z, (i3 & 2048) != 0 ? oplusMediaDataEx.immersiveFullBgMode : i2);
    }

    public final CharSequence component1() {
        return this.artist2;
    }

    public final OplusMediaLyricData component10() {
        return this.lyricData;
    }

    public final MediaMetadata component3() {
        return this.metadata;
    }

    public final PlaybackState component4() {
        return this.state;
    }

    public final MediaActionPriority component6() {
        return this.mediaActionPriority;
    }

    public final MediaActionPriority component7() {
        return this.mediaActionPriorityQs;
    }

    public final String component9() {
        return this.artworkColor;
    }

    public final OplusMediaDataEx copy(CharSequence charSequence, boolean z, MediaMetadata mediaMetadata, PlaybackState playbackState, int i, MediaActionPriority mediaActionPriority, MediaActionPriority mediaActionPriority2, long j, String str, OplusMediaLyricData oplusMediaLyricData, boolean z2, int i2) {
        return new OplusMediaDataEx(charSequence, z, mediaMetadata, playbackState, i, mediaActionPriority, mediaActionPriority2, j, str, oplusMediaLyricData, z2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusMediaDataEx)) {
            return false;
        }
        OplusMediaDataEx oplusMediaDataEx = (OplusMediaDataEx) obj;
        return Intrinsics.areEqual(this.artist2, oplusMediaDataEx.artist2) && this.noUpdateTime == oplusMediaDataEx.noUpdateTime && Intrinsics.areEqual(this.metadata, oplusMediaDataEx.metadata) && Intrinsics.areEqual(this.state, oplusMediaDataEx.state) && this.preState == oplusMediaDataEx.preState && Intrinsics.areEqual(this.mediaActionPriority, oplusMediaDataEx.mediaActionPriority) && Intrinsics.areEqual(this.mediaActionPriorityQs, oplusMediaDataEx.mediaActionPriorityQs) && this.duration == oplusMediaDataEx.duration && Intrinsics.areEqual(this.artworkColor, oplusMediaDataEx.artworkColor) && Intrinsics.areEqual(this.lyricData, oplusMediaDataEx.lyricData) && this.lyricSupport == oplusMediaDataEx.lyricSupport && this.immersiveFullBgMode == oplusMediaDataEx.immersiveFullBgMode;
    }

    public final CharSequence getArtist2() {
        return this.artist2;
    }

    public final String getArtworkColor() {
        return this.artworkColor;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getImmersiveFullBgMode() {
        return this.immersiveFullBgMode;
    }

    public final OplusMediaLyricData getLyricData() {
        return this.lyricData;
    }

    public final boolean getLyricSupport() {
        return this.lyricSupport;
    }

    public final MediaActionPriority getMediaActionPriority() {
        return this.mediaActionPriority;
    }

    public final MediaActionPriority getMediaActionPriorityQs() {
        return this.mediaActionPriorityQs;
    }

    public final MediaMetadata getMetadata() {
        return this.metadata;
    }

    public final boolean getNoUpdateTime() {
        return this.noUpdateTime;
    }

    public final int getPreState() {
        return this.preState;
    }

    public final PlaybackState getState() {
        return this.state;
    }

    public final int hashCode() {
        CharSequence charSequence = this.artist2;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m((charSequence == null ? 0 : charSequence.hashCode()) * 31, 31, this.noUpdateTime);
        MediaMetadata mediaMetadata = this.metadata;
        int iHashCode = (iM + (mediaMetadata == null ? 0 : mediaMetadata.hashCode())) * 31;
        PlaybackState playbackState = this.state;
        return Integer.hashCode(this.immersiveFullBgMode) + ChangeSize$$ExternalSyntheticOutline0.m((this.lyricData.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.mediaActionPriorityQs.hashCode() + ((this.mediaActionPriority.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.preState, (iHashCode + (playbackState != null ? playbackState.hashCode() : 0)) * 31, 31)) * 31)) * 31, 31, this.duration), 31, this.artworkColor)) * 31, 31, this.lyricSupport);
    }

    public final void setArtist2(CharSequence charSequence) {
        this.artist2 = charSequence;
    }

    public final void setArtworkColor(String str) {
        this.artworkColor = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setImmersiveFullBgMode(int i) {
        this.immersiveFullBgMode = i;
    }

    public final void setLyricData(OplusMediaLyricData oplusMediaLyricData) {
        this.lyricData = oplusMediaLyricData;
    }

    public final void setLyricSupport(boolean z) {
        this.lyricSupport = z;
    }

    public final void setMediaActionPriority(MediaActionPriority mediaActionPriority) {
        this.mediaActionPriority = mediaActionPriority;
    }

    public final void setMediaActionPriorityQs(MediaActionPriority mediaActionPriority) {
        this.mediaActionPriorityQs = mediaActionPriority;
    }

    public final void setMetadata(MediaMetadata mediaMetadata) {
        this.metadata = mediaMetadata;
    }

    public final void setNoUpdateTime(boolean z) {
        this.noUpdateTime = z;
    }

    public final void setPreState(int i) {
        this.preState = i;
    }

    public final void setState(PlaybackState playbackState) {
        this.state = playbackState;
    }

    public String toString() {
        CharSequence charSequence = this.artist2;
        return "OplusMediaDataEx(artist2=" + ((Object) charSequence) + ", noUpdateTime=" + this.noUpdateTime + ", metadata=" + this.metadata + ", state=" + this.state + ", preState=" + this.preState + ", mediaActionPriority=" + this.mediaActionPriority + ", mediaActionPriorityQs=" + this.mediaActionPriorityQs + ", duration=" + this.duration + ", artworkColor=" + this.artworkColor + ", lyricData=" + this.lyricData + ", lyricSupport=" + this.lyricSupport + ", immersiveFullBgMode=" + this.immersiveFullBgMode + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OplusMediaDataEx() {
        MediaActionPriority.PreferNotificationActions preferNotificationActions = MediaActionPriority.PreferNotificationActions.INSTANCE;
        this("", false, null, null, 0, preferNotificationActions, preferNotificationActions, 0L, "", new OplusMediaLyricData(0, 15, (String) null, (String) null), true, -1);
    }
}
