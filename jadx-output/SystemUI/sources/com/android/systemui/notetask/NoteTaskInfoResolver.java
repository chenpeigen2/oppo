package com.android.systemui.notetask;

import android.app.role.RoleManager;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.Log;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskInfoResolver {
    public static final Companion Companion = new Companion();
    private static final PackageManager.ApplicationInfoFlags EMPTY_APPLICATION_INFO_FLAGS;
    private static final String TAG;
    private final PackageManager packageManager;
    private final RoleManager roleManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskInfoResolver.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
        PackageManager.ApplicationInfoFlags applicationInfoFlagsOf = PackageManager.ApplicationInfoFlags.of(0L);
        applicationInfoFlagsOf.getClass();
        EMPTY_APPLICATION_INFO_FLAGS = applicationInfoFlagsOf;
    }

    public NoteTaskInfoResolver(RoleManager roleManager, PackageManager packageManager) {
        this.roleManager = roleManager;
        this.packageManager = packageManager;
    }

    public final NoteTaskInfo resolveInfo(NoteTaskEntryPoint noteTaskEntryPoint, boolean z, UserHandle userHandle) {
        int i;
        String defaultRoleHolderAsUser = NoteTaskRoleManagerExt.INSTANCE.getDefaultRoleHolderAsUser(this.roleManager, "android.app.role.NOTES", userHandle);
        if (defaultRoleHolderAsUser == null || defaultRoleHolderAsUser.length() == 0) {
            return null;
        }
        Companion companion = Companion;
        PackageManager packageManager = this.packageManager;
        companion.getClass();
        try {
            i = packageManager.getApplicationInfoAsUser(defaultRoleHolderAsUser, EMPTY_APPLICATION_INFO_FLAGS, userHandle).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Couldn't find notes app UID", e);
            i = 0;
        }
        return new NoteTaskInfo(defaultRoleHolderAsUser, i, userHandle, noteTaskEntryPoint, z);
    }
}
