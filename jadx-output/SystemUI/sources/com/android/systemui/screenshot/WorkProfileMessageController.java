package com.android.systemui.screenshot;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkProfileMessageController {
    public static final Companion Companion = new Companion();
    public static final String PREFERENCE_KEY = "work_profile_first_run";
    public static final String SHARED_PREFERENCES_NAME = "com.android.systemui.screenshot";
    public static final String TAG = "WorkProfileMessageCtrl";
    private final Context context;
    private final PackageManager packageManager;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WorkProfileFirstRunData {
        private final CharSequence appName;
        private final Drawable icon;

        public WorkProfileFirstRunData(CharSequence charSequence, Drawable drawable) {
            this.appName = charSequence;
            this.icon = drawable;
        }

        public final CharSequence component1() {
            return this.appName;
        }

        public final Drawable component2() {
            return this.icon;
        }

        public final WorkProfileFirstRunData copy(CharSequence charSequence, Drawable drawable) {
            return new WorkProfileFirstRunData(charSequence, drawable);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WorkProfileFirstRunData)) {
                return false;
            }
            WorkProfileFirstRunData workProfileFirstRunData = (WorkProfileFirstRunData) obj;
            return Intrinsics.areEqual(this.appName, workProfileFirstRunData.appName) && Intrinsics.areEqual(this.icon, workProfileFirstRunData.icon);
        }

        public final CharSequence getAppName() {
            return this.appName;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final int hashCode() {
            int iHashCode = this.appName.hashCode() * 31;
            Drawable drawable = this.icon;
            return iHashCode + (drawable == null ? 0 : drawable.hashCode());
        }

        public String toString() {
            CharSequence charSequence = this.appName;
            return "WorkProfileFirstRunData(appName=" + ((Object) charSequence) + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.WorkProfileMessageController$populateView$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Function0 $animateOut;
        public /* synthetic */ WorkProfileMessageController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$animateOut.invoke();
            SharedPreferences.Editor editorEdit = this.this$0.sharedPreference().edit();
            editorEdit.putBoolean("work_profile_first_run", true);
            editorEdit.apply();
        }
    }

    public WorkProfileMessageController(Context context, UserManager userManager, PackageManager packageManager) {
        this.context = context;
        this.userManager = userManager;
        this.packageManager = packageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.systemui.screenshot.WorkProfileMessageController.WorkProfileFirstRunData onScreenshotTaken(android.os.UserHandle r7) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L5
            goto L83
        L5:
            android.os.UserManager r1 = r6.userManager
            int r2 = r7.getIdentifier()
            boolean r1 = r1.isManagedProfile(r2)
            if (r1 == 0) goto L83
            android.content.SharedPreferences r1 = r6.sharedPreference()
            java.lang.String r2 = "work_profile_first_run"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            if (r1 != 0) goto L83
            android.content.Context r1 = r6.context
            r2 = 2131952730(0x7f13045a, float:1.954191E38)
            java.lang.String r1 = r1.getString(r2)
            android.content.ComponentName r1 = android.content.ComponentName.unflattenFromString(r1)
            r2 = 2131956154(0x7f1311ba, float:1.9548856E38)
            if (r1 != 0) goto L3d
            com.android.systemui.screenshot.WorkProfileMessageController$WorkProfileFirstRunData r7 = new com.android.systemui.screenshot.WorkProfileMessageController$WorkProfileFirstRunData
            android.content.Context r6 = r6.context
            java.lang.String r6 = r6.getString(r2)
            r7.<init>(r6, r0)
            return r7
        L3d:
            android.content.pm.PackageManager r3 = r6.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            r4 = 0
            android.content.pm.PackageManager$ComponentInfoFlags r4 = android.content.pm.PackageManager.ComponentInfoFlags.of(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.content.pm.ActivityInfo r3 = r3.getActivityInfo(r1, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.content.pm.PackageManager r4 = r6.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.graphics.drawable.Drawable r4 = r4.getActivityIcon(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.content.pm.PackageManager r5 = r6.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.graphics.drawable.Drawable r7 = r5.getUserBadgedIcon(r4, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.content.pm.PackageManager r4 = r6.packageManager     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5d
            java.lang.CharSequence r0 = r3.loadLabel(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5d
            goto L75
        L5c:
            r7 = r0
        L5d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Component "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " not found"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r3 = "WorkProfileMessageCtrl"
            android.util.Log.w(r3, r1)
        L75:
            com.android.systemui.screenshot.WorkProfileMessageController$WorkProfileFirstRunData r1 = new com.android.systemui.screenshot.WorkProfileMessageController$WorkProfileFirstRunData
            if (r0 != 0) goto L7f
            android.content.Context r6 = r6.context
            java.lang.String r0 = r6.getString(r2)
        L7f:
            r1.<init>(r0, r7)
            return r1
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.WorkProfileMessageController.onScreenshotTaken(android.os.UserHandle):com.android.systemui.screenshot.WorkProfileMessageController$WorkProfileFirstRunData");
    }

    public final void populateView(ViewGroup viewGroup, WorkProfileFirstRunData workProfileFirstRunData, Function0 function0) {
        if (workProfileFirstRunData.getIcon() != null) {
            ((ImageView) viewGroup.requireViewById(R.id.screenshot_message_icon)).setImageDrawable(workProfileFirstRunData.getIcon());
        }
        ((TextView) viewGroup.requireViewById(R.id.screenshot_message_content)).setText(viewGroup.getContext().getString(R.string.screenshot_work_profile_notification, workProfileFirstRunData.getAppName()));
        View viewRequireViewById = viewGroup.requireViewById(R.id.message_dismiss_button);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$animateOut = function0;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(anonymousClass1);
    }

    public final SharedPreferences sharedPreference() {
        return this.context.getSharedPreferences("com.android.systemui.screenshot", 0);
    }
}
