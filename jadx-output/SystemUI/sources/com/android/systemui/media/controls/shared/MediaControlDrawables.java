package com.android.systemui.media.controls.shared;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaControlDrawables {
    public static final MediaControlDrawables INSTANCE = new MediaControlDrawables();
    private static Drawable groupDevice;
    private static Drawable homeDevices;
    private static Drawable leAudioSharing;
    private static Drawable nextIcon;
    private static Drawable prevIcon;

    public final Drawable getGroupDevice(Context context) {
        Drawable drawable = groupDevice;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = context.getDrawable(R.drawable.ic_media_group_device);
        groupDevice = drawable2;
        return drawable2;
    }

    public final Drawable getHomeDevices(Context context) {
        Drawable drawable = homeDevices;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = context.getDrawable(R.drawable.ic_media_home_devices);
        homeDevices = drawable2;
        return drawable2;
    }

    public final Drawable getLeAudioSharing(Context context) {
        Drawable drawable = leAudioSharing;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = context.getDrawable(R.drawable.ic_bt_le_audio_sharing);
        leAudioSharing = drawable2;
        return drawable2;
    }

    public final Drawable getNextIcon(Context context) {
        Drawable drawable = nextIcon;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = context.getDrawable(R.drawable.ic_media_next);
        nextIcon = drawable2;
        return drawable2;
    }

    public final Drawable getPrevIcon(Context context) {
        Drawable drawable = prevIcon;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = context.getDrawable(R.drawable.ic_media_prev);
        prevIcon = drawable2;
        return drawable2;
    }
}
