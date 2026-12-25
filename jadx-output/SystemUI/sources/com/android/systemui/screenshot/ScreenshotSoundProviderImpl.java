package com.android.systemui.screenshot;

import android.R;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioSystem;
import android.media.MediaActionSound;
import android.media.MediaPlayer;
import android.net.Uri;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotSoundProviderImpl implements ScreenshotSoundProvider {
    private final Context context;

    public ScreenshotSoundProviderImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.screenshot.ScreenshotSoundProvider
    public MediaActionSound getForcedShutterSound() {
        MediaActionSound mediaActionSound = new MediaActionSound();
        mediaActionSound.load(0);
        return mediaActionSound;
    }

    @Override // com.android.systemui.screenshot.ScreenshotSoundProvider
    public MediaPlayer getScreenshotSound() {
        return MediaPlayer.create(this.context, Uri.fromFile(new File(this.context.getResources().getString(R.string.config_headlineFontFamily))), null, new AudioAttributes.Builder().setUsage(13).setContentType(4).build(), AudioSystem.newAudioSessionId());
    }
}
