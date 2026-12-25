package com.android.systemui.media;

import android.graphics.drawable.Icon;
import android.media.session.MediaSession;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlin.text.StringsKt___StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MediaDataExtKt {
    public static final String printInfo(MediaData mediaData, boolean z) {
        if (mediaData == null) {
            return "null";
        }
        int userId = mediaData.getUserId();
        boolean initialized = mediaData.getInitialized();
        String app = mediaData.getApp();
        String simpleInfo = toSimpleInfo(mediaData.getArtist());
        String simpleInfo2 = toSimpleInfo(mediaData.getSong());
        Icon artwork = mediaData.getArtwork();
        String packageName = mediaData.getPackageName();
        MediaSession.Token token = mediaData.getToken();
        long duration = mediaData.getMediaDataEx().getDuration();
        boolean active = mediaData.getActive();
        int playbackLocation = mediaData.getPlaybackLocation();
        boolean resumption = mediaData.getResumption();
        String notificationKey = mediaData.getNotificationKey();
        Boolean boolIsPlaying = mediaData.isPlaying();
        boolean mediaCustNotification = mediaData.getMediaCustNotification();
        boolean lyricSupport = mediaData.getMediaDataEx().getLyricSupport();
        int immersiveFullBgMode = mediaData.getMediaDataEx().getImmersiveFullBgMode();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("MediaDataExt{userId=", userId, ", initialized=", ", app=", initialized);
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, app, ", artist=", simpleInfo, ", song=");
        sbM.append(simpleInfo2);
        sbM.append(", artwork=");
        sbM.append(artwork);
        sbM.append(", packageName=");
        sbM.append(packageName);
        sbM.append(", token=");
        sbM.append(token);
        sbM.append(", duration=");
        sbM.append(duration);
        sbM.append(", active=");
        sbM.append(active);
        sbM.append(", playbackLocation=");
        sbM.append(playbackLocation);
        sbM.append(", resumption=");
        sbM.append(resumption);
        sbM.append(", notificationKey=");
        sbM.append(notificationKey);
        sbM.append(", isPlaying=");
        sbM.append(boolIsPlaying);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", mediaCustNotification=", ", lyricSupport=", sbM, mediaCustNotification, lyricSupport);
        sbM.append(", immersiveFullBgMode=");
        sbM.append(immersiveFullBgMode);
        String string = sbM.toString();
        if (z) {
            return string.concat("}");
        }
        return string + " actions=" + mediaData.getActions() + ", semanticActions=" + mediaData.getSemanticActions() + "}";
    }

    public static final String toSimpleInfo(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return "EMPTY";
        }
        return StringsKt___StringsKt.first(charSequence) + "***";
    }
}
