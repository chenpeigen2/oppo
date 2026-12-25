package com.coui.appcompat.soundloadutil;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.util.Log;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class COUIAsyncSoundUtil$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WeakReference f$0;
    public /* synthetic */ int[] f$1;

    @Override // java.lang.Runnable
    public final void run() throws IllegalArgumentException {
        WeakReference weakReference = this.f$0;
        int[] iArr = this.f$1;
        Context context = (Context) weakReference.get();
        if (context != null) {
            if (COUIAsyncSoundUtil.sInstance.mSoundPool == null) {
                boolean z = COUIAsyncSoundUtil.COUI_DEBUG;
                if (z) {
                    Log.d("COUIAsyncSoundUtil", "init sound pool");
                }
                COUIAsyncSoundUtil cOUIAsyncSoundUtil = COUIAsyncSoundUtil.sInstance;
                cOUIAsyncSoundUtil.getClass();
                if (z) {
                    Log.d("COUIAsyncSoundUtil", "init sound pool begin");
                }
                SoundPool.Builder builder = new SoundPool.Builder();
                AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setFlags(128).setLegacyStreamType(1).build();
                builder.setMaxStreams(10);
                builder.setAudioAttributes(audioAttributesBuild);
                cOUIAsyncSoundUtil.mSoundPool = builder.build();
                if (z) {
                    Log.d("COUIAsyncSoundUtil", "init sound pool end");
                }
            }
            if (COUIAsyncSoundUtil.COUI_DEBUG) {
                Log.d("COUIAsyncSoundUtil", "sound pool initialized, load sound file");
            }
            for (int i : iArr) {
                COUIAsyncSoundUtil cOUIAsyncSoundUtil2 = COUIAsyncSoundUtil.sInstance;
                boolean z2 = COUIAsyncSoundUtil.COUI_DEBUG;
                if (z2) {
                    cOUIAsyncSoundUtil2.getClass();
                    Log.d("COUIAsyncSoundUtil", "load sound file id = " + i);
                }
                if (cOUIAsyncSoundUtil2.mSoundMap.indexOfKey(i) < 0 || cOUIAsyncSoundUtil2.mSoundMap.get(i) == 0) {
                    cOUIAsyncSoundUtil2.mSoundMap.put(i, cOUIAsyncSoundUtil2.mSoundPool.load(context, i, 0));
                } else if (z2) {
                    Log.d("COUIAsyncSoundUtil", i + " already loaded");
                }
            }
        }
    }
}
