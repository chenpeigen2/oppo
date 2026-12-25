package com.android.systemui.notetask;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Icon;
import android.os.PersistableBundle;
import android.os.UserHandle;
import com.android.systemui.R;
import com.android.systemui.notetask.shortcut.LaunchNoteTaskActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskRoleManagerExt {
    public static final NoteTaskRoleManagerExt INSTANCE = new NoteTaskRoleManagerExt();

    public final ShortcutInfo createNoteShortcutInfoAsUser(RoleManager roleManager, Context context, UserHandle userHandle) {
        String string;
        Object objM10817constructorimpl;
        String defaultRoleHolderAsUser = getDefaultRoleHolderAsUser(roleManager, "android.app.role.NOTES", userHandle);
        PersistableBundle persistableBundle = new PersistableBundle();
        if (defaultRoleHolderAsUser != null) {
            persistableBundle.putString(NoteTaskController.EXTRA_SHORTCUT_BADGE_OVERRIDE_PACKAGE, defaultRoleHolderAsUser);
        }
        String string2 = context.getString(R.string.note_task_button_label);
        PackageManager packageManager = context.getPackageManager();
        String string3 = null;
        if (defaultRoleHolderAsUser != null) {
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(defaultRoleHolderAsUser, 0);
                applicationInfo.getClass();
                objM10817constructorimpl = Result.m10817constructorimpl(applicationInfo);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = null;
            }
            ApplicationInfo applicationInfo2 = (ApplicationInfo) objM10817constructorimpl;
            if (applicationInfo2 != null) {
                string3 = packageManager.getApplicationLabel(applicationInfo2).toString();
            }
        }
        if (string3 == null) {
            string = string2;
        } else {
            string = context.getString(R.string.note_task_shortcut_long_label, string3);
            string.getClass();
        }
        Icon iconCreateWithResource = Icon.createWithResource(context, R.drawable.ic_note_task_shortcut_widget);
        ShortcutInfo.Builder builder = new ShortcutInfo.Builder(context, NoteTaskController.SHORTCUT_ID);
        LaunchNoteTaskActivity.Companion companion = LaunchNoteTaskActivity.Companion;
        return builder.setIntent(companion.createIntent(context)).setActivity(companion.createComponent(context)).setShortLabel(string2).setLongLabel(string).setLongLived(true).setIcon(iconCreateWithResource).setExtras(persistableBundle).build();
    }

    public final String getDefaultRoleHolderAsUser(RoleManager roleManager, String str, UserHandle userHandle) {
        return (String) CollectionsKt___CollectionsKt.firstOrNull(roleManager.getRoleHoldersAsUser(str, userHandle));
    }
}
