package com.android.systemui.recordissue;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.content.FileProvider;
import com.android.systemui.settings.UserTracker;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingStartTimeStore {
    private final SparseArray<JSONObject> userIdToScreenRecordingStartTime = new SparseArray<>();
    private final UserTracker userTracker;

    public ScreenRecordingStartTimeStore(UserTracker userTracker) {
        this.userTracker = userTracker;
    }

    public static /* synthetic */ void getUserIdToScreenRecordingStartTime$annotations() {
    }

    public final Uri getFileUri(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            externalCacheDir.mkdirs();
            try {
                File file = new File(externalCacheDir, "screen_recording_metadata.json");
                JSONObject jSONObject = this.userIdToScreenRecordingStartTime.get(this.userTracker.getUserId());
                if (jSONObject != null) {
                    FilesKt__FileReadWriteKt.writeText(file, jSONObject.toString(), Charsets.UTF_8);
                    return FileProvider.getUriForFile(context, "com.android.systemui.fileprovider", file);
                }
            } catch (Exception e) {
                Log.e("ScreenRecordingStartTimeStore", "failed to get screen recording start time metadata via file uri", e);
            }
        }
        return null;
    }

    public final SparseArray<JSONObject> getUserIdToScreenRecordingStartTime() {
        return this.userIdToScreenRecordingStartTime;
    }

    public final void markStartTime() throws JSONException {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.userIdToScreenRecordingStartTime.put(this.userTracker.getUserId(), new JSONObject().put("elapsedRealTimeNanos", jElapsedRealtimeNanos).put("realToElapsedTimeOffsetNanos", TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()) - SystemClock.elapsedRealtimeNanos()));
    }
}
