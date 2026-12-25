package com.android.wm.shell.desktopmode.common;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.util.SparseArray;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DefaultHomePackageSupplier extends BroadcastReceiver implements Supplier<String> {
    private final Context context;
    private final SparseArray<String> defaultHomePackageUserMap = new SparseArray<>();
    private final Handler mainHandler;
    private final ShellController shellController;

    public DefaultHomePackageSupplier(Context context, ShellInit shellInit, ShellController shellController, @ShellMainThread Handler handler) {
        this.context = context;
        this.shellController = shellController;
        this.mainHandler = handler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier.1
            @Override // java.lang.Runnable
            public final void run() {
                new C06371(DefaultHomePackageSupplier.this);
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier$1$1, reason: invalid class name and collision with other inner class name */
            final /* synthetic */ class C06371 extends FunctionReferenceImpl implements Function0 {
                public C06371(Object obj) {
                    super(0, obj, DefaultHomePackageSupplier.class, "onInit", "onInit()V", 0);
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m7557invoke() {
                    ((DefaultHomePackageSupplier) this.receiver).onInit();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m7557invoke();
                    return Unit.INSTANCE;
                }
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.context.registerReceiverForAllUsers(this, new IntentFilter("android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED"), null, this.mainHandler);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String updateDefaultHomePackage() {
        /*
            r6 = this;
            com.android.wm.shell.sysui.ShellController r0 = r6.shellController
            int r0 = r0.getCurrentUserId()
            android.content.Context r1 = r6.context
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.MAIN"
            r2.<init>(r3)
            java.lang.String r3 = "android.intent.category.HOME"
            android.content.Intent r2 = r2.addCategory(r3)
            r3 = 0
            android.content.pm.ResolveInfo r1 = r1.resolveActivityAsUser(r2, r3, r0)
            r2 = 0
            if (r1 == 0) goto L30
            int r3 = r1.priority
            if (r3 < 0) goto L26
            goto L27
        L26:
            r1 = r2
        L27:
            if (r1 == 0) goto L30
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            if (r1 == 0) goto L30
            java.lang.String r1 = r1.packageName
            goto L31
        L30:
            r1 = r2
        L31:
            if (r1 == 0) goto L52
            android.content.Context r3 = r6.context
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            android.content.Intent r4 = r4.setPackage(r1)
            java.lang.String r5 = "android.intent.category.SETUP_WIZARD"
            android.content.Intent r4 = r4.addCategory(r5)
            r5 = 1049088(0x100200, float:1.470085E-39)
            android.content.pm.ResolveInfo r3 = r3.resolveActivityAsUser(r4, r5, r0)
            if (r3 == 0) goto L52
            goto L53
        L52:
            r2 = r1
        L53:
            android.util.SparseArray<java.lang.String> r6 = r6.defaultHomePackageUserMap
            r6.put(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier.updateDefaultHomePackage():java.lang.String");
    }

    @Override // java.util.function.Supplier
    public String get() {
        String str = this.defaultHomePackageUserMap.get(this.shellController.getCurrentUserId());
        return str == null ? updateDefaultHomePackage() : str;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        updateDefaultHomePackage();
    }
}
