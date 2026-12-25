package com.oplus.systemui.media.controls.pipeline;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.text.TextUtils;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.models.player.OplusMediaActionEx;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SpotifyMediaDataManagerStrategy implements BaseMediaDataManagerStrategy {
    private static final String ACTION_ADD_TO = "ADD_TO";
    private static final String ACTION_ADD_TO_YOUR_EPISODES = "ADD_TO_YOUR_EPISODES";
    private static final String ACTION_CHECK_FILL = "CHECK_FILL";
    private static final String ACTION_REMOVE_FROM_YOUR_EPISODES = "REMOVE_FROM_YOUR_EPISODES";
    private static final String ACTION_SEEK_15_SECONDS_BACK = "SEEK_15_SECONDS_BACK";
    private static final String ACTION_SEEK_15_SECONDS_FORWARD = "SEEK_15_SECONDS_FORWARD";
    private static final String CONTEXT_URI_METADATA_KEY = "com.spotify.music.extra.CONTEXT_URI";
    public static final Companion Companion = new Companion();
    private static final String SPOTIFY_LIVE_STREAM_CODE_FORMAT = "spotify:room:";
    public static final String SPOTIFY_PKG = "com.spotify.music";
    private static final String TAG = "SpotifyMediaDataManager";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isSpotify(String str) {
            return "com.spotify.music".equals(str);
        }
    }

    public SpotifyMediaDataManagerStrategy(Context context) {
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public MediaButton createActionsFromState(String str, MediaData mediaData, MediaController mediaController) {
        String string;
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0;
        MediaAction mediaAction;
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02;
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03;
        MediaAction prevAction;
        MediaAction nextAction;
        MediaAction customAction;
        MediaAction customAction2;
        PlaybackState playbackState = mediaController.getPlaybackState();
        if (playbackState == null) {
            return null;
        }
        MediaMetadata metadata = mediaController.getMetadata();
        if (metadata == null || (string = metadata.getString(CONTEXT_URI_METADATA_KEY)) == null) {
            string = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (playbackState.getCustomActions() != null) {
            for (PlaybackState.CustomAction customAction3 : playbackState.getCustomActions()) {
                if (customAction3 != null) {
                }
            }
        }
        if (LogUtil.getSInternal()) {
            OplusNotificationLogger.logAodMediaPanel(TAG, "createActionsFromState contextUri: ".concat(string));
        }
        if (NotificationMediaManager.CONNECTING_MEDIA_STATES.contains(Integer.valueOf(playbackState.getState()))) {
            Icon iconCreateWithResource = Icon.createWithResource(this.context, R.drawable.spinner_ab_pressed_holo_dark);
            Drawable drawableLoadDrawable = iconCreateWithResource.loadDrawable(this.context);
            if (drawableLoadDrawable instanceof Animatable) {
                ((Animatable) drawableLoadDrawable).start();
            }
            mediaAction = new MediaAction(drawableLoadDrawable, null, this.context.getString(com.android.systemui.R.string.controls_media_button_connecting), null, Integer.valueOf(R.drawable.spinner_ab_pressed_holo_dark), new OplusMediaActionEx(false, iconCreateWithResource, null, null, false, null, false, null, 253));
        } else if (!NotificationMediaManager.isPlayingState(playbackState.getState())) {
            boolean z = (playbackState.getActions() & 4) != 0;
            Icon iconCreateWithResource2 = Icon.createWithResource(this.context, z ? com.android.systemui.R.drawable.ic_spotify_media_play : com.android.systemui.R.drawable.ic_spotify_media_play_disable);
            if (z) {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0(4);
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0.f$0 = mediaController;
                VarHandle.storeStoreFence();
            } else {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = null;
            }
            mediaAction = new MediaAction(null, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0) : null, this.context.getString(com.android.systemui.R.string.controls_media_button_play), null, null, new OplusMediaActionEx(z, iconCreateWithResource2, null, null, false, null, true, null, 188), 16);
        } else if (StringsKt__StringsJVMKt.startsWith(string, SPOTIFY_LIVE_STREAM_CODE_FORMAT, false)) {
            boolean z2 = (playbackState.getActions() & 1) != 0;
            Icon iconCreateWithResource3 = Icon.createWithResource(this.context, z2 ? com.android.systemui.R.drawable.ic_spotify_media_stop : com.android.systemui.R.drawable.ic_spotify_media_stop_disable);
            Drawable drawableLoadDrawable2 = iconCreateWithResource3.loadDrawable(this.context);
            if (z2) {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0(3);
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03.f$0 = mediaController;
                VarHandle.storeStoreFence();
            } else {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03 = null;
            }
            mediaAction = new MediaAction(drawableLoadDrawable2, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda03) : null, this.context.getString(com.android.systemui.R.string.keyboard_key_media_stop), null, null, new OplusMediaActionEx(z2, iconCreateWithResource3, null, null, false, null, false, null, 252), 16);
        } else {
            boolean z3 = (playbackState.getActions() & 2) != 0;
            Icon iconCreateWithResource4 = Icon.createWithResource(this.context, z3 ? com.android.systemui.R.drawable.ic_spotify_media_pause : com.android.systemui.R.drawable.ic_spotify_media_pause_disable);
            if (z3) {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0(1);
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02.f$0 = mediaController;
                VarHandle.storeStoreFence();
            } else {
                spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02 = null;
            }
            mediaAction = new MediaAction(null, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda02) : null, this.context.getString(com.android.systemui.R.string.controls_media_button_pause), null, null, new OplusMediaActionEx(z3, iconCreateWithResource4, null, null, false, null, true, null, 188), 16);
        }
        MediaAction mediaAction2 = mediaAction;
        boolean z4 = (playbackState.getActions() & 16) != 0;
        boolean z5 = (playbackState.getActions() & 32) != 0;
        if (z4 || z5) {
            prevAction = getPrevAction(mediaController, z4);
            nextAction = getNextAction(mediaController, z5);
        } else {
            prevAction = null;
            nextAction = null;
        }
        if (!linkedHashMap.containsKey(ACTION_SEEK_15_SECONDS_FORWARD) && !linkedHashMap.containsKey(ACTION_SEEK_15_SECONDS_BACK)) {
            customAction2 = null;
            customAction = linkedHashMap.containsKey(ACTION_CHECK_FILL) ? getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_CHECK_FILL), mediaController, com.android.systemui.R.drawable.ic_spotify_media_remove_from_collection, com.android.systemui.R.drawable.ic_spotify_media_remove_from_collection_disable) : linkedHashMap.containsKey(ACTION_ADD_TO) ? getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_ADD_TO), mediaController, com.android.systemui.R.drawable.ic_spotify_media_add_to_collection, com.android.systemui.R.drawable.ic_spotify_media_add_to_collection_disable) : linkedHashMap.containsKey(ACTION_ADD_TO_YOUR_EPISODES) ? getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_ADD_TO_YOUR_EPISODES), mediaController, com.android.systemui.R.drawable.ic_spotify_media_add_to_collection, com.android.systemui.R.drawable.ic_spotify_media_add_to_collection_disable) : linkedHashMap.containsKey(ACTION_REMOVE_FROM_YOUR_EPISODES) ? getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_REMOVE_FROM_YOUR_EPISODES), mediaController, com.android.systemui.R.drawable.ic_spotify_media_remove_from_collection, com.android.systemui.R.drawable.ic_spotify_media_remove_from_collection_disable) : null;
        } else if (prevAction == null && nextAction == null) {
            prevAction = getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_SEEK_15_SECONDS_BACK), mediaController, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_back, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_back_disable);
            nextAction = getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_SEEK_15_SECONDS_FORWARD), mediaController, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_forward, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_forward_disable);
            customAction = null;
            customAction2 = null;
        } else {
            customAction = getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_SEEK_15_SECONDS_FORWARD), mediaController, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_forward, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_forward_disable);
            customAction2 = getCustomAction((PlaybackState.CustomAction) linkedHashMap.get(ACTION_SEEK_15_SECONDS_BACK), mediaController, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_back, com.android.systemui.R.drawable.ic_spotify_media_seek_15_seconds_back_disable);
        }
        if (prevAction == null) {
            prevAction = getPrevAction(mediaController, z4);
        }
        MediaAction mediaAction3 = prevAction;
        if (nextAction == null) {
            nextAction = getNextAction(mediaController, z5);
        }
        return new MediaButton(mediaAction2, nextAction, mediaAction3, customAction, customAction2, false, false, 224);
    }

    public final MediaAction getCustomAction(PlaybackState.CustomAction customAction, MediaController mediaController, int i, int i2) {
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5;
        if (customAction == null) {
            Icon iconCreateWithResource = Icon.createWithResource(this.context, i2);
            return new MediaAction(iconCreateWithResource.loadDrawable(this.context), null, "", null, null, new OplusMediaActionEx(false, iconCreateWithResource, null, null, false, null, false, null, 252), 16);
        }
        boolean zIsEmpty = TextUtils.isEmpty(customAction.getAction());
        boolean z = !zIsEmpty;
        Icon iconCreateWithResource2 = Icon.createWithResource(this.context, i);
        Drawable drawableLoadDrawable = iconCreateWithResource2.loadDrawable(this.context);
        if (zIsEmpty) {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5 = null;
        } else {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5();
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5.f$0 = customAction;
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5.f$1 = mediaController;
            VarHandle.storeStoreFence();
        }
        return new MediaAction(drawableLoadDrawable, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda5) : null, customAction.getName(), null, null, new OplusMediaActionEx(z, iconCreateWithResource2, null, null, false, null, false, null, 252), 16);
    }

    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    public /* bridge */ /* synthetic */ MediaAction getHeartAction(MediaController mediaController, String str) {
        return super.getHeartAction(mediaController, str);
    }

    public final MediaAction getNextAction(MediaController mediaController, boolean z) {
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0;
        Icon iconCreateWithResource = Icon.createWithResource(this.context, z ? com.android.systemui.R.drawable.ic_spotify_media_next : com.android.systemui.R.drawable.ic_spotify_media_next_disable);
        if (z) {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0(2);
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0.f$0 = mediaController;
            VarHandle.storeStoreFence();
        } else {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = null;
        }
        return new MediaAction(null, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0) : null, this.context.getString(com.android.systemui.R.string.controls_media_button_next), null, null, new OplusMediaActionEx(z, iconCreateWithResource, null, null, false, null, true, null, 188), 16);
    }

    public final MediaAction getPrevAction(MediaController mediaController, boolean z) {
        SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0;
        Icon iconCreateWithResource = Icon.createWithResource(this.context, z ? com.android.systemui.R.drawable.ic_spotify_media_prev : com.android.systemui.R.drawable.ic_spotify_media_prev_disable);
        if (z) {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = new SpotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0(0);
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0.f$0 = mediaController;
            VarHandle.storeStoreFence();
        } else {
            spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 = null;
        }
        return new MediaAction(null, spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0 != null ? new SpotifyMediaDataManagerStrategy$sam$java_lang_Runnable$0(spotifyMediaDataManagerStrategy$$ExternalSyntheticLambda0) : null, this.context.getString(com.android.systemui.R.string.controls_media_button_prev), null, null, new OplusMediaActionEx(z, iconCreateWithResource, null, null, false, null, true, null, 188), 16);
    }

    @Override // com.oplus.systemui.media.controls.pipeline.BaseMediaDataManagerStrategy
    public boolean onMatching(String str) {
        return Companion.isSpotify(str);
    }
}
