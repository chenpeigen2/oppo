package com.oplus.systemui.notification.lockscreen.notification;

import android.app.Notification;
import android.app.WallpaperColors;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.widget.PeopleHelper;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.view.OplusView;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleNotificationUtils {
    public static final CapsuleNotificationUtils INSTANCE = new CapsuleNotificationUtils();
    private static final String TAG = "CapsuleNotificationIconUtils";
    private static PeopleHelper mPeopleHelper;

    public static final Drawable getBadgedAppIcon(Context context, String str, int i) {
        Object objM10817constructorimpl;
        try {
            PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(context, i);
            objM10817constructorimpl = Result.m10817constructorimpl(packageManagerForUser.getUserBadgedIcon(packageManagerForUser.getApplicationIcon(str), UserHandle.of(i)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "loadBadgedAppIcon failed: pkg=", str, " userId=", ", ");
            sbM4621m.append(thM10818exceptionOrNullimpl);
            LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, sbM4621m.toString(), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        return (Drawable) objM10817constructorimpl;
    }

    public static final int getIconColor(Context context, Drawable drawable) {
        int argb = WallpaperColors.fromDrawable(drawable).getPrimaryColor().toArgb();
        int i = UxWallpaperColors.COLOR_MIDDLE_GRAY;
        return new Material3ColorManager().getUxSn(context, argb, false, 70.0d, MaterialStyle.CONTENT).intValue();
    }

    public static final NotificationEntry getLatestEntry(List<? extends PipelineEntry> list) {
        Object obj;
        List<NotificationEntry> listEmptyList;
        ArrayList arrayList = new ArrayList();
        for (PipelineEntry pipelineEntry : list) {
            if (pipelineEntry instanceof NotificationEntry) {
                listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(pipelineEntry);
            } else if (pipelineEntry instanceof GroupEntry) {
                NotificationEntry summary = ((GroupEntry) pipelineEntry).getSummary();
                if (summary == null || (listEmptyList = summary.getAttachedNotifChildren()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long updateTime = ((NotificationEntry) next).mNotificationEntryEx.getUpdateTime();
                do {
                    Object next2 = it.next();
                    long updateTime2 = ((NotificationEntry) next2).mNotificationEntryEx.getUpdateTime();
                    if (updateTime < updateTime2) {
                        next = next2;
                        updateTime = updateTime2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (NotificationEntry) obj;
    }

    public static final boolean isAutoSummary(NotificationEntry notificationEntry) {
        Notification notification;
        Notification notification2 = notificationEntry.getSbn().getNotification();
        return notification2 != null && (notification2.flags & 1024) > 0 && (notification = notificationEntry.getSbn().getNotification()) != null && notification.isGroupSummary();
    }

    public static final void setElevationToViewFromOPlusView(View view, float f, int i, float f2, float f3, float f4, float f5, float f6) {
        view.setOutlineAmbientShadowColor(i);
        view.setOutlineSpotShadowColor(i);
        view.setElevation(f);
        try {
            new OplusView(view).setOverrideLightSourceGeometry(f2, f3, f4, f5, f6);
        } catch (Exception e) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, TAG, FileProvider$$ExternalSyntheticOutline0.m("setOverrideLightSourceGeometry error:", e.getMessage()), null, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable tryLoadMessagingAvatar(android.content.Context r8, com.android.systemui.statusbar.notification.collection.NotificationEntry r9) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationUtils.tryLoadMessagingAvatar(android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry):android.graphics.drawable.Drawable");
    }

    public static final Drawable wrapWithWhiteBg(Drawable drawable, Context context, float f) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new ColorDrawable(-1), drawable});
        int iDp2px = DeviceUtil.dp2px(context, f);
        layerDrawable.setLayerInset(1, iDp2px, iDp2px, iDp2px, iDp2px);
        return layerDrawable;
    }
}
