package com.oplus.systemui.notification.mediapanel;

import android.widget.ImageView;
import com.oplusos.systemui.aod.mediapanel.AodMediaViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpotifyMediaControl {
    public static final Companion Companion = new Companion();
    private static final String RECOMMENDATION_KEY = "com.spotify.music.extra.IS_RECOMMENDATION";
    private static final String TAG = "SpotifyMediaControl";
    private final AodMediaPromptController aodMediaPromptController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SpotifyMediaControl(AodMediaPromptController aodMediaPromptController) {
        this.aodMediaPromptController = aodMediaPromptController;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindRecommendIconToSpotifyIfNeed(com.oplusos.systemui.aod.mediapanel.AodMediaViewHolder r4, android.media.session.MediaController r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L65
            android.widget.ImageView r0 = r4.getRecommendIcon()
            if (r0 != 0) goto L9
            goto L65
        L9:
            int r1 = r0.getVisibility()
            if (r1 != 0) goto L14
            r1 = 8
            r0.setVisibility(r1)
        L14:
            r0.clearColorFilter()
            com.oplus.systemui.notification.mediapanel.AodMediaPromptController r3 = r3.aodMediaPromptController
            boolean r3 = r3.isSpotifyActive()
            if (r3 == 0) goto L65
            r3 = 0
            if (r5 == 0) goto L38
            android.media.session.PlaybackState r5 = r5.getPlaybackState()
            if (r5 == 0) goto L38
            android.os.Bundle r5 = r5.getExtras()
            if (r5 != 0) goto L2f
            r5 = 0
        L2f:
            if (r5 == 0) goto L38
            java.lang.String r1 = "com.spotify.music.extra.IS_RECOMMENDATION"
            boolean r5 = r5.getBoolean(r1)
            goto L39
        L38:
            r5 = r3
        L39:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "spotify playing and this item is recommendation = "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "SpotifyMediaControl"
            com.oplusos.systemui.notification.logger.OplusNotificationLogger.logAodMediaPanel(r2, r1)
            if (r5 == 0) goto L65
            r0.setVisibility(r3)
            android.widget.TextView r3 = r4.getArtistText()
            if (r3 == 0) goto L65
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            r5 = 4
            r4.setMarginStart(r5)
            r3.setLayoutParams(r4)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.mediapanel.SpotifyMediaControl.bindRecommendIconToSpotifyIfNeed(com.oplusos.systemui.aod.mediapanel.AodMediaViewHolder, android.media.session.MediaController):void");
    }

    public final void cancelBindIcGuideToSpotifyIfNeed(AodMediaViewHolder aodMediaViewHolder) {
        ImageView icGuideView;
        if (aodMediaViewHolder == null || (icGuideView = aodMediaViewHolder.getIcGuideView()) == null) {
            return;
        }
        if (icGuideView.getVisibility() == 8) {
            icGuideView.setVisibility(0);
        }
        if (this.aodMediaPromptController.isSpotifyActive()) {
            icGuideView.setVisibility(8);
        }
    }
}
