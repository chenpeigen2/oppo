package com.oplus.systemui.statusbar.notification.util;

import android.media.AudioAttributes;
import android.media.SoundPool;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SoundUtil {
    public final HashMap mSoundMap = new HashMap();
    public final SoundPool mSoundPool;

    public SoundUtil() throws IllegalArgumentException {
        SoundPool.Builder builder = new SoundPool.Builder();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setLegacyStreamType(1).build();
        builder.setMaxStreams(1);
        builder.setAudioAttributes(audioAttributesBuild);
        this.mSoundPool = builder.build();
    }

    public void setCompleteListener(SoundPool.OnLoadCompleteListener onLoadCompleteListener) {
        this.mSoundPool.setOnLoadCompleteListener(onLoadCompleteListener);
    }
}
