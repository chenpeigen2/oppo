package com.android.launcher3.icons;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.os.BuildCompat;
import com.android.systemui.R;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class IconProvider {
    public static final boolean ATLEAST_T;
    public final ComponentName mCalendar;
    public final ComponentName mClock;
    public final Context mContext;

    static {
        BuildCompat buildCompat = BuildCompat.INSTANCE;
        ATLEAST_T = true;
    }

    public IconProvider(Context context) {
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = "";
        }
        this.mContext = context;
        String string = context.getString(R.string.calendar_component_name);
        this.mCalendar = TextUtils.isEmpty(string) ? null : ComponentName.unflattenFromString(string);
        String string2 = context.getString(R.string.clock_component_name);
        this.mClock = TextUtils.isEmpty(string2) ? null : ComponentName.unflattenFromString(string2);
    }

    private static int getDay() {
        return Calendar.getInstance().get(5) - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[Catch: NameNotFoundException | NotFoundException -> 0x008e, NameNotFoundException | NotFoundException -> 0x008e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NameNotFoundException | NotFoundException -> 0x008e, blocks: (B:27:0x006e, B:29:0x007a, B:31:0x007e, B:34:0x0086, B:34:0x0086, B:36:0x008a, B:36:0x008a), top: B:51:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getIcon(android.content.pm.ComponentInfo r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.densityDpi
            android.content.pm.ApplicationInfo r1 = r7.applicationInfo
            java.lang.String r2 = r7.packageName
            android.content.ComponentName r3 = r6.mCalendar
            r4 = 0
            if (r3 == 0) goto L32
            java.lang.String r3 = r3.getPackageName()
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L32
            android.graphics.drawable.Drawable r2 = r6.loadCalendarDrawable(r0)     // Catch: java.lang.Exception -> L24
            goto L4e
        L24:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Could not loadCalendarDrawable, e: "
            r3.<init>(r5)
            java.lang.String r5 = "IconProvider"
            com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0.m(r2, r3, r5)
            goto L4d
        L32:
            android.content.ComponentName r3 = r6.mClock
            if (r3 == 0) goto L4d
            java.lang.String r3 = r3.getPackageName()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L4d
            android.content.Context r2 = r6.mContext
            android.content.ComponentName r3 = r6.mClock
            java.lang.String r3 = r3.getPackageName()
            com.android.launcher3.icons.ClockDrawableWrapper r2 = com.android.launcher3.icons.ClockDrawableWrapper.forPackage(r2, r3, r0)
            goto L4e
        L4d:
            r2 = r4
        L4e:
            if (r2 != 0) goto La7
            androidx.core.os.BuildCompat r2 = androidx.core.os.BuildCompat.INSTANCE
            boolean r2 = r7.isArchived
            if (r2 == 0) goto L61
            android.content.Context r2 = r6.mContext
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.graphics.drawable.Drawable r2 = r7.loadIcon(r2)
            goto L62
        L61:
            r2 = r4
        L62:
            if (r2 != 0) goto L8f
            if (r0 == 0) goto L8f
            int r3 = r7.icon
            if (r3 != 0) goto L6e
            int r3 = r1.icon
            if (r3 == 0) goto L8f
        L6e:
            android.content.Context r6 = r6.mContext     // Catch: java.lang.Throwable -> L8e
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L8e
            android.content.res.Resources r6 = r6.getResourcesForApplication(r1)     // Catch: java.lang.Throwable -> L8e
            if (r7 == r1) goto L86
            int r7 = r7.icon     // Catch: java.lang.Throwable -> L8e
            if (r7 == 0) goto L86
            android.graphics.drawable.Drawable r7 = r6.getDrawableForDensity(r7, r0)     // Catch: android.content.res.Resources.NotFoundException -> L86 java.lang.Throwable -> L8e
            if (r7 == 0) goto L86
            r4 = r7
            goto L8e
        L86:
            int r7 = r1.icon     // Catch: java.lang.Throwable -> L8e java.lang.Throwable -> L8e
            if (r7 == 0) goto L8e
            android.graphics.drawable.Drawable r4 = r6.getDrawableForDensity(r7, r0)     // Catch: java.lang.Throwable -> L8e java.lang.Throwable -> L8e
        L8e:
            r2 = r4
        L8f:
            if (r2 == 0) goto L92
            goto La1
        L92:
            android.content.res.Resources r6 = android.content.res.Resources.getSystem()
            r7 = 17301651(0x1080093, float:2.4979667E-38)
            android.graphics.drawable.Drawable r6 = r6.getDrawableForDensity(r7, r0)
            java.util.Objects.requireNonNull(r6)
            r2 = r6
        La1:
            boolean r6 = com.android.launcher3.icons.IconProvider.ATLEAST_T
            if (r6 == 0) goto La7
            boolean r6 = r2 instanceof android.graphics.drawable.AdaptiveIconDrawable
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.launcher3.icons.IconProvider.getIcon(android.content.pm.ComponentInfo):android.graphics.drawable.Drawable");
    }

    public final Drawable loadCalendarDrawable(int i) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = this.mContext.getPackageManager();
        try {
            Bundle bundle = packageManager.getActivityInfo(this.mCalendar, 8320).metaData;
            Resources resourcesForApplication = packageManager.getResourcesForApplication(this.mCalendar.getPackageName());
            int resourceId = 0;
            if (bundle != null) {
                int i2 = bundle.getInt(this.mCalendar.getPackageName() + ".dynamic_icons", 0);
                if (i2 != 0) {
                    try {
                        resourceId = resourcesForApplication.obtainTypedArray(i2).getResourceId(getDay(), 0);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            }
            if (resourceId != 0) {
                Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(resourceId, i, null);
                if (ATLEAST_T) {
                    boolean z = drawableForDensity instanceof AdaptiveIconDrawable;
                }
                return drawableForDensity;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return null;
    }
}
