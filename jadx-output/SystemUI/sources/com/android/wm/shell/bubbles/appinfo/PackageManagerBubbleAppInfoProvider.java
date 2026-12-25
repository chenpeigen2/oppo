package com.android.wm.shell.bubbles.appinfo;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PackageManagerBubbleAppInfoProvider implements BubbleAppInfoProvider {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String TAG = "PackageManagerBubbleAppInfoProvider";

    @Override // com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider
    public Icon getActivityInfoIcon(PackageManager packageManager, Intent intent) {
        ComponentName component;
        if (intent != null && (component = intent.getComponent()) != null) {
            String packageName = component.getPackageName();
            try {
                return getActivityInfoIcon(packageManager.getActivityInfo(component, 0), packageName);
            } catch (Exception e) {
                Log.w(TAG, "Error resolving getting icon for package: " + packageName, e);
            }
        }
        return null;
    }

    @Override // com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider
    public BubbleAppInfo resolveAppInfo(Context context, Bubble bubble) throws PackageManager.NameNotFoundException {
        PackageManager packageManagerForUser = BubbleController.getPackageManagerForUser(context, bubble.getUser().getIdentifier());
        try {
            ApplicationInfo applicationInfo = packageManagerForUser.getApplicationInfo(bubble.getPackageName(), 795136);
            CharSequence applicationLabel = packageManagerForUser.getApplicationLabel(applicationInfo);
            String string = applicationLabel != null ? applicationLabel.toString() : null;
            Drawable drawableLoadUnbadgedIcon = applicationInfo.loadUnbadgedIcon(packageManagerForUser);
            Intent intent = bubble.getIntent();
            ComponentName component = intent != null ? intent.getComponent() : null;
            if (intent != null && component != null) {
                ActivityInfo activityInfo = packageManagerForUser.getActivityInfo(component, 0);
                CharSequence charSequenceLoadLabel = activityInfo.loadLabel(packageManagerForUser);
                String string2 = charSequenceLoadLabel != null ? charSequenceLoadLabel.toString() : null;
                Icon activityInfoIcon = getActivityInfoIcon(activityInfo, bubble.getPackageName());
                Drawable drawableLoadDrawable = activityInfoIcon != null ? activityInfoIcon.loadDrawable(context) : null;
                if (string2 != null && drawableLoadDrawable != null) {
                    drawableLoadUnbadgedIcon.getClass();
                    return new BubbleAppInfo(string2, drawableLoadDrawable, drawableLoadUnbadgedIcon, bubble.getUser());
                }
            }
            drawableLoadUnbadgedIcon.getClass();
            return new BubbleAppInfo(string, drawableLoadUnbadgedIcon, drawableLoadUnbadgedIcon, bubble.getUser());
        } catch (PackageManager.NameNotFoundException unused) {
            MotionLayout$$ExternalSyntheticOutline0.m("Unable to find package: ", bubble.getPackageName(), TAG);
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider
    public Icon getActivityInfoIcon(ActivityInfo activityInfo, String str) {
        try {
            int iconResource = activityInfo.getIconResource();
            if (iconResource != 0) {
                return Icon.createWithResource(str, iconResource);
            }
            int logoResource = activityInfo.getLogoResource();
            if (logoResource != 0) {
                return Icon.createWithResource(str, logoResource);
            }
            return null;
        } catch (Exception e) {
            Log.w(TAG, "Error getting activity icon for package: " + str, e);
            return null;
        }
    }
}
