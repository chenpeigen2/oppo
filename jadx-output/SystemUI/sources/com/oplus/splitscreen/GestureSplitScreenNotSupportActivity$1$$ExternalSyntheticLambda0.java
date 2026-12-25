package com.oplus.splitscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.Log;
import com.oplus.splitscreen.GestureSplitScreenNotSupportActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class GestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ GestureSplitScreenNotSupportActivity.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        GestureSplitScreenNotSupportActivity.AnonymousClass1 anonymousClass1 = this.f$0;
        try {
            Intent intent = new Intent();
            Context applicationContext = anonymousClass1.this$0.getApplicationContext();
            int i = GestureSplitScreenNotSupportActivity.$r8$clinit;
            if (applicationContext == null || (packageManager = applicationContext.getPackageManager()) == null) {
                intent.setAction("coloros.colordirectservice.intent.action.COLLECT_DATA");
                intent.setPackage("com.coloros.colordirectservice");
                intent.putExtra("triggerType", 2);
                anonymousClass1.this$0.startForegroundServiceAsUser(intent, new UserHandle(ActivityManager.getCurrentUser()));
            } else {
                try {
                    packageManager.getPackageInfo("com.oplus.gleanerservice", 8192);
                    intent.setAction("oplus.gleanerservice.intent.action.COLLECT_DATA");
                    intent.setPackage("com.oplus.gleanerservice");
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.w("GestureSplitScreenNotSupport", "package name not found");
                }
                intent.putExtra("triggerType", 2);
                anonymousClass1.this$0.startForegroundServiceAsUser(intent, new UserHandle(ActivityManager.getCurrentUser()));
            }
        } catch (Exception e) {
            Log.w("GestureSplitScreenNotSupport", "start colordirectservice failed " + e);
        }
        anonymousClass1.this$0.finish();
    }
}
