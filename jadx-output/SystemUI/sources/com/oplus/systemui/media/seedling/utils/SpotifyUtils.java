package com.oplus.systemui.media.seedling.utils;

import android.content.Context;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpotifyUtils {
    public static final SpotifyUtils INSTANCE = new SpotifyUtils();
    public static final String METADATA_EXTRA_KEY_TRACK_ARTWORK_COLOR = "com.spotify.music.extra.EXTRA_EXTRACTED_COLOR_DARK_HIGH_CONTRAST_BACKGROUND_BASE";
    public static final String SPOTIFY_PACKAGE_NAME = "com.spotify.music";
    private static final String TAG = "SpotifyUtils";

    public static final boolean isSpotifyWhichSupportsOplusMediaController(Context context, String str, boolean z) {
        Object objM10817constructorimpl;
        if (!Intrinsics.areEqual(str, "com.spotify.music")) {
            return false;
        }
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Long.valueOf(context.getPackageManager().getPackageInfo(str, 0).getLongVersionCode()));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            OplusNotificationLogger.logMediaSeedling(TAG, str + " getPackageVersionCode onFailure " + thM10818exceptionOrNullimpl.getMessage());
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = -1L;
        }
        boolean z2 = ((Number) objM10817constructorimpl).longValue() >= 116658084;
        if (z) {
            OplusNotificationLogger.logMediaSeedling(TAG, "isSpotifyWhichSupportsOplusMediaController " + z2);
        }
        return z2;
    }
}
