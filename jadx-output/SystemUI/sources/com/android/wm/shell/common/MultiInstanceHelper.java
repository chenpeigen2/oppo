package com.android.wm.shell.common;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.os.UserHandle;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.wm.shell.R;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiInstanceHelper implements ShellCommandHandler.ShellCommandActionHandler {
    public static final Companion Companion = new Companion(null);
    private final Context context;
    private final PackageManager packageManager;
    private final ShellCommandHandler shellCommandHandler;
    private final String[] staticAppsSupportingMultiInstance;

    public /* synthetic */ MultiInstanceHelper(Context context, PackageManager packageManager, String[] strArr, ShellInit shellInit, ShellCommandHandler shellCommandHandler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, packageManager, (i & 4) != 0 ? context.getResources().getStringArray(R.array.config_appsSupportMultiInstancesSplit) : strArr, shellInit, shellCommandHandler);
    }

    private final boolean dumpSupportedApps(PrintWriter printWriter) {
        printWriter.println("Static allow list (for all users):");
        for (String str : this.staticAppsSupportingMultiInstance) {
            printWriter.println("  " + str);
        }
        List<PackageManager.Property> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.plus((Collection) this.packageManager.queryApplicationProperty("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI"), (Iterable) this.packageManager.queryActivityProperty("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI")), new Comparator<PackageManager.Property>() { // from class: com.android.wm.shell.common.MultiInstanceHelper$dumpSupportedApps$appsWithProperty$1
            @Override // java.util.Comparator
            public int compare(PackageManager.Property property, PackageManager.Property property2) {
                String className;
                if (!Intrinsics.areEqual(property != null ? property.getPackageName() : null, property2 != null ? property2.getPackageName() : null)) {
                    String packageName = property != null ? property.getPackageName() : null;
                    packageName.getClass();
                    className = property2 != null ? property2.getPackageName() : null;
                    className.getClass();
                    return packageName.compareTo(className);
                }
                if ((property != null ? property.getClassName() : null) != null) {
                    String className2 = property.getClassName();
                    className2.getClass();
                    className = property2 != null ? property2.getClassName() : null;
                    className.getClass();
                    return className2.compareTo(className);
                }
                if ((property2 != null ? property2.getClassName() : null) == null) {
                    return 0;
                }
                String className3 = property2.getClassName();
                className3.getClass();
                className = property != null ? property.getClassName() : null;
                className.getClass();
                return -className3.compareTo(className);
            }
        });
        if (listSortedWith.isEmpty()) {
            return true;
        }
        printWriter.println("Apps (User " + this.context.getUserId() + "):");
        for (PackageManager.Property property : listSortedWith) {
            if (property.isBoolean() && property.getBoolean()) {
                if (property.getClassName() != null) {
                    printWriter.println("  " + property.getPackageName() + "/" + property.getClassName());
                } else {
                    ActionReceiver$$ExternalSyntheticOutline1.m("  ", property.getPackageName(), printWriter);
                }
            }
        }
        return true;
    }

    public static final ComponentName getComponent(PendingIntent pendingIntent) {
        return Companion.getComponent(pendingIntent);
    }

    public static final ComponentName getShortcutComponent(String str, String str2, UserHandle userHandle, LauncherApps launcherApps) {
        return Companion.getShortcutComponent(str, str2, userHandle, launcherApps);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellCommandHandler.addCommandCallback("multi-instance", this, this);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (printWriter == null || strArr == null || strArr.length == 0 || !Intrinsics.areEqual(strArr[0], "list")) {
            return false;
        }
        return dumpSupportedApps(printWriter);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
        printWriter.println(str + "list");
        printWriter.println(str + "   Lists all the packages that support the multiinstance property");
    }

    public final boolean supportsMultiInstanceSplit(ComponentName componentName, int i) {
        PackageManager.Property propertyAsUser;
        if (componentName != null && componentName.getPackageName() != null) {
            String packageName = componentName.getPackageName();
            for (String str : this.staticAppsSupportingMultiInstance) {
                if (Intrinsics.areEqual(str, packageName)) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "application=%s in allowlist supports multi-instance", new Object[]{packageName});
                    return true;
                }
            }
            try {
                propertyAsUser = this.packageManager.getPropertyAsUser("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", componentName.getPackageName(), componentName.getClassName(), i);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (propertyAsUser.isBoolean()) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "activity=%s supports multi-instance", new Object[]{componentName});
                return propertyAsUser.getBoolean();
            }
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "Warning: property=android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI for activity=%s has non-bool type=%d", new Object[]{packageName, Integer.valueOf(propertyAsUser.getType())});
            try {
                PackageManager.Property propertyAsUser2 = this.packageManager.getPropertyAsUser("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", packageName, null, i);
                if (propertyAsUser2.isBoolean()) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "application=%s supports multi-instance", new Object[]{packageName});
                    return propertyAsUser2.getBoolean();
                }
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "Warning: property=android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI for application=%s has non-bool type=%d", new Object[]{packageName, Integer.valueOf(propertyAsUser2.getType())});
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ComponentName getComponent(PendingIntent pendingIntent) {
            Intent intent;
            if (pendingIntent == null || (intent = pendingIntent.getIntent()) == null) {
                return null;
            }
            return intent.getComponent();
        }

        public final ComponentName getShortcutComponent(String str, String str2, UserHandle userHandle, LauncherApps launcherApps) {
            LauncherApps.ShortcutQuery shortcutQuery = new LauncherApps.ShortcutQuery();
            shortcutQuery.setPackage(str);
            shortcutQuery.setShortcutIds(Arrays.asList(str2));
            shortcutQuery.setQueryFlags(1051);
            List<ShortcutInfo> shortcuts = launcherApps.getShortcuts(shortcutQuery, userHandle);
            ShortcutInfo shortcutInfo = (shortcuts == null || shortcuts.size() <= 0) ? null : shortcuts.get(0);
            if (shortcutInfo != null) {
                return shortcutInfo.getActivity();
            }
            return null;
        }

        private Companion() {
        }
    }

    public MultiInstanceHelper(Context context, PackageManager packageManager, String[] strArr, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        this.context = context;
        this.packageManager = packageManager;
        this.staticAppsSupportingMultiInstance = strArr;
        this.shellCommandHandler = shellCommandHandler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.common.MultiInstanceHelper.1
            @Override // java.lang.Runnable
            public final void run() {
                MultiInstanceHelper.this.onInit();
            }
        }, this);
    }

    public MultiInstanceHelper(Context context, PackageManager packageManager, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        this(context, packageManager, null, shellInit, shellCommandHandler, 4, null);
    }
}
