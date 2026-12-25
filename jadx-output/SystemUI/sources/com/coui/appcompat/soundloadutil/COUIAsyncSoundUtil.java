package com.coui.appcompat.soundloadutil;

import android.media.SoundPool;
import android.util.Log;
import android.util.SparseIntArray;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class COUIAsyncSoundUtil {
    public static final boolean COUI_DEBUG;
    public static COUIAsyncSoundUtil sInstance;
    public SparseIntArray mSoundMap;
    public volatile SoundPool mSoundPool;

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUIAsyncSoundUtil", 3);
    }
}
