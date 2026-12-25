package com.android.systemui.statusbar.notification.row;

import android.R;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.tracing.TraceUtilsKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationCustomContentMemoryVerifier {
    public static final NotificationCustomContentMemoryVerifier INSTANCE = new NotificationCustomContentMemoryVerifier();
    private static final String NOTIFICATION_SERVICE_TAG = "NotificationService";

    public static int computeDrawableSize(Drawable drawable) {
        if (drawable == null) {
            return 0;
        }
        if (drawable instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            return computeDrawableSize(adaptiveIconDrawable.getMonochrome()) + computeDrawableSize(adaptiveIconDrawable.getBackground()) + computeDrawableSize(adaptiveIconDrawable.getForeground());
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        if (bitmap != null) {
            return bitmap.getAllocationByteCount();
        }
        return 0;
    }

    public static final int computeViewHierarchyImageViewSize(View view) {
        if (!(view instanceof ViewGroup)) {
            if (!(view instanceof ImageView)) {
                return 0;
            }
            INSTANCE.getClass();
            return computeDrawableSize(((ImageView) view).getDrawable());
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        int iComputeViewHierarchyImageViewSize = 0;
        for (int i = 0; i < childCount; i++) {
            iComputeViewHierarchyImageViewSize += computeViewHierarchyImageViewSize(viewGroup.getChildAt(i));
        }
        return iComputeViewHierarchyImageViewSize;
    }

    public static final boolean requiresImageViewMemorySizeCheck(NotificationEntry notificationEntry) {
        return notificationEntry.containsCustomViews();
    }

    public static final boolean satisfiesMemoryLimits(View view, NotificationEntry notificationEntry) {
        if (view.findViewById(R.id.qwerty) == null) {
            Log.e(NOTIFICATION_SERVICE_TAG, "R.id.notification_main_column view should not be null!");
            return true;
        }
        String str = Trace.isTagEnabled(4096L) ? "computeViewHiearchyImageViewSize" : null;
        boolean zIsChangeEnabled = false;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            int iComputeViewHierarchyImageViewSize = computeViewHierarchyImageViewSize(view);
            NotificationCustomContentMemoryVerifier notificationCustomContentMemoryVerifier = INSTANCE;
            if (iComputeViewHierarchyImageViewSize <= notificationCustomContentMemoryVerifier.getStripViewSizeLimit(view.getContext())) {
                if (iComputeViewHierarchyImageViewSize > notificationCustomContentMemoryVerifier.getWarnViewSizeLimit(view.getContext())) {
                    String packageName = notificationEntry.getSbn().getPackageName();
                    String tag = notificationEntry.getSbn().getTag();
                    int id = notificationEntry.getSbn().getId();
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("RemoteViews too large on pkg: ", packageName, " tag: ", tag, " id: ");
                    sbM.append(id);
                    sbM.append(" this notifications might be dropped in a future release");
                    Log.w(NOTIFICATION_SERVICE_TAG, sbM.toString());
                }
                return true;
            }
            int uid = notificationEntry.getSbn().getUid();
            notificationCustomContentMemoryVerifier.getClass();
            try {
                zIsChangeEnabled = CompatChanges.isChangeEnabled(270553691L, uid);
            } catch (RuntimeException unused) {
                Log.wtf(NOTIFICATION_SERVICE_TAG, "Failed to contact system_server for compat change.");
            }
            if (zIsChangeEnabled) {
                String packageName2 = notificationEntry.getSbn().getPackageName();
                String tag2 = notificationEntry.getSbn().getTag();
                int id2 = notificationEntry.getSbn().getId();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(iComputeViewHierarchyImageViewSize, "Dropped notification due to too large RemoteViews (", " bytes) on pkg: ", packageName2, " tag: ");
                sbM2.append(tag2);
                sbM2.append(" id: ");
                sbM2.append(id2);
                Log.w(NOTIFICATION_SERVICE_TAG, sbM2.toString());
            } else {
                String packageName3 = notificationEntry.getSbn().getPackageName();
                String tag3 = notificationEntry.getSbn().getTag();
                int id3 = notificationEntry.getSbn().getId();
                StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iComputeViewHierarchyImageViewSize, "RemoteViews too large on pkg: ", packageName3, " (", " bytes)tag: ");
                sbM4621m.append(tag3);
                sbM4621m.append(" id: ");
                sbM4621m.append(id3);
                sbM4621m.append(" this WILL notification WILL be dropped when targetSdk is set to 37!");
                Log.w(NOTIFICATION_SERVICE_TAG, sbM4621m.toString());
            }
            return !zIsChangeEnabled;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final int getStripViewSizeLimit(Context context) {
        return context.getResources().getInteger(R.integer.config_screen_rotation_fade_in);
    }

    public final int getWarnViewSizeLimit(Context context) {
        return context.getResources().getInteger(R.integer.config_screen_rotation_fade_in_delay);
    }
}
