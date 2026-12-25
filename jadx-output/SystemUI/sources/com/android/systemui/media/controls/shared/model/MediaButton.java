package com.android.systemui.media.controls.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.models.player.OplusMediaButtonEx;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaButton {
    private final MediaAction custom0;
    private final MediaAction custom1;
    private final OplusMediaButtonEx mediaButtonEx;
    private final MediaAction nextOrCustom;
    private final MediaAction playOrPause;
    private final MediaAction prevOrCustom;
    public final boolean reserveNext;
    public final boolean reservePrev;

    public /* synthetic */ MediaButton(MediaAction mediaAction, MediaAction mediaAction2, MediaAction mediaAction3, MediaAction mediaAction4, MediaAction mediaAction5, boolean z, boolean z2, int i) {
        this(mediaAction, (i & 2) != 0 ? null : mediaAction2, (i & 4) != 0 ? null : mediaAction3, (i & 8) != 0 ? null : mediaAction4, (i & 16) != 0 ? null : mediaAction5, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, new OplusMediaButtonEx(false, null, null));
    }

    public final MediaAction component1() {
        return this.playOrPause;
    }

    public final MediaAction component2() {
        return this.nextOrCustom;
    }

    public final MediaAction component3() {
        return this.prevOrCustom;
    }

    public final MediaAction component4() {
        return this.custom0;
    }

    public final MediaAction component5() {
        return this.custom1;
    }

    public final OplusMediaButtonEx component8() {
        return this.mediaButtonEx;
    }

    public final MediaButton copy(MediaAction mediaAction, MediaAction mediaAction2, MediaAction mediaAction3, MediaAction mediaAction4, MediaAction mediaAction5, boolean z, boolean z2, OplusMediaButtonEx oplusMediaButtonEx) {
        return new MediaButton(mediaAction, mediaAction2, mediaAction3, mediaAction4, mediaAction5, z, z2, oplusMediaButtonEx);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaButton)) {
            return false;
        }
        MediaButton mediaButton = (MediaButton) obj;
        return Intrinsics.areEqual(this.playOrPause, mediaButton.playOrPause) && Intrinsics.areEqual(this.nextOrCustom, mediaButton.nextOrCustom) && Intrinsics.areEqual(this.prevOrCustom, mediaButton.prevOrCustom) && Intrinsics.areEqual(this.custom0, mediaButton.custom0) && Intrinsics.areEqual(this.custom1, mediaButton.custom1) && this.reserveNext == mediaButton.reserveNext && this.reservePrev == mediaButton.reservePrev && Intrinsics.areEqual(this.mediaButtonEx, mediaButton.mediaButtonEx);
    }

    public final MediaAction getActionById(int i) {
        if (i == R.id.actionPlayPause) {
            return this.playOrPause;
        }
        if (i == R.id.actionNext) {
            return this.nextOrCustom;
        }
        if (i == R.id.actionPrev) {
            return this.prevOrCustom;
        }
        if (i == R.id.action0) {
            return this.custom0;
        }
        if (i == R.id.action1) {
            return this.custom1;
        }
        return null;
    }

    public final MediaAction getCustom0() {
        return this.custom0;
    }

    public final MediaAction getCustom1() {
        return this.custom1;
    }

    public final OplusMediaButtonEx getMediaButtonEx() {
        return this.mediaButtonEx;
    }

    public final MediaAction getNextOrCustom() {
        return this.nextOrCustom;
    }

    public final MediaAction getPlayOrPause() {
        return this.playOrPause;
    }

    public final MediaAction getPrevOrCustom() {
        return this.prevOrCustom;
    }

    public final boolean getReserveNext() {
        return this.reserveNext;
    }

    public final boolean getReservePrev() {
        return this.reservePrev;
    }

    public final int hashCode() {
        MediaAction mediaAction = this.playOrPause;
        int iHashCode = (mediaAction == null ? 0 : mediaAction.hashCode()) * 31;
        MediaAction mediaAction2 = this.nextOrCustom;
        int iHashCode2 = (iHashCode + (mediaAction2 == null ? 0 : mediaAction2.hashCode())) * 31;
        MediaAction mediaAction3 = this.prevOrCustom;
        int iHashCode3 = (iHashCode2 + (mediaAction3 == null ? 0 : mediaAction3.hashCode())) * 31;
        MediaAction mediaAction4 = this.custom0;
        int iHashCode4 = (iHashCode3 + (mediaAction4 == null ? 0 : mediaAction4.hashCode())) * 31;
        MediaAction mediaAction5 = this.custom1;
        return this.mediaButtonEx.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode4 + (mediaAction5 != null ? mediaAction5.hashCode() : 0)) * 31, 31, this.reserveNext), 31, this.reservePrev);
    }

    public String toString() {
        return "MediaButton(playOrPause=" + this.playOrPause + ", nextOrCustom=" + this.nextOrCustom + ", prevOrCustom=" + this.prevOrCustom + ", custom0=" + this.custom0 + ", custom1=" + this.custom1 + ", reserveNext=" + this.reserveNext + ", reservePrev=" + this.reservePrev + ", mediaButtonEx=" + this.mediaButtonEx + ")";
    }

    public MediaButton(MediaAction mediaAction, MediaAction mediaAction2, MediaAction mediaAction3, MediaAction mediaAction4, MediaAction mediaAction5, boolean z, boolean z2, OplusMediaButtonEx oplusMediaButtonEx) {
        this.playOrPause = mediaAction;
        this.nextOrCustom = mediaAction2;
        this.prevOrCustom = mediaAction3;
        this.custom0 = mediaAction4;
        this.custom1 = mediaAction5;
        this.reserveNext = z;
        this.reservePrev = z2;
        this.mediaButtonEx = oplusMediaButtonEx;
    }
}
