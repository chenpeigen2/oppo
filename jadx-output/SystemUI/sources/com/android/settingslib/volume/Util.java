package com.android.settingslib.volume;

import android.media.AudioAttributes;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Util {
    public static final int[] AUDIO_MANAGER_FLAGS = {1, 16, 4, 2, 8, 2048, 128, 4096, 1024};
    public static final String[] AUDIO_MANAGER_FLAG_NAMES = {"SHOW_UI", "VIBRATE", "PLAY_SOUND", "ALLOW_RINGER_MODES", "REMOVE_SOUND_AND_VIBRATE", "SHOW_VIBRATE_HINT", "SHOW_SILENT_HINT", "FROM_KEY", "SHOW_UI_WARNINGS"};

    public static String audioManagerFlagsToString(int i) {
        if (i == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 9; i2++) {
            int[] iArr = AUDIO_MANAGER_FLAGS;
            if ((iArr[i2] & i) != 0) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(AUDIO_MANAGER_FLAG_NAMES[i2]);
            }
            i &= ~iArr[i2];
        }
        if (i != 0) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append("UNKNOWN_");
            sb.append(i);
        }
        return sb.toString();
    }

    public static String playbackInfoToString(MediaController.PlaybackInfo playbackInfo) {
        if (playbackInfo == null) {
            return null;
        }
        int playbackType = playbackInfo.getPlaybackType();
        String strM = playbackType != 1 ? playbackType != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(playbackType, "UNKNOWN_") : "REMOTE" : "LOCAL";
        int volumeControl = playbackInfo.getVolumeControl();
        String strM2 = volumeControl != 0 ? volumeControl != 1 ? volumeControl != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(volumeControl, "VOLUME_CONTROL_UNKNOWN_") : "VOLUME_CONTROL_ABSOLUTE" : "VOLUME_CONTROL_RELATIVE" : "VOLUME_CONTROL_FIXED";
        int currentVolume = playbackInfo.getCurrentVolume();
        int maxVolume = playbackInfo.getMaxVolume();
        AudioAttributes audioAttributes = playbackInfo.getAudioAttributes();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("PlaybackInfo[vol=", currentVolume, maxVolume, ",max=", ",type=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM, ",vc=", strM2, "],atts=");
        sbM.append(audioAttributes);
        return sbM.toString();
    }

    public static String playbackStateToString(PlaybackState playbackState) {
        if (playbackState == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int state = playbackState.getState();
        sb.append(state != 0 ? state != 1 ? state != 2 ? state != 3 ? ListPopupWindow$$ExternalSyntheticOutline0.m(state, "UNKNOWN_") : "STATE_PLAYING" : "STATE_PAUSED" : "STATE_STOPPED" : "STATE_NONE");
        sb.append(" ");
        sb.append(playbackState);
        return sb.toString();
    }

    public static boolean setText(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        CharSequence charSequence2 = null;
        if (text == null || text.length() == 0) {
            text = null;
        }
        if (charSequence != null && charSequence.length() != 0) {
            charSequence2 = charSequence;
        }
        if (Objects.equals(text, charSequence2)) {
            return false;
        }
        textView.setText(charSequence);
        return true;
    }
}
