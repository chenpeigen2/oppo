package com.android.wm.shell.common.pip;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Pair;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipAppOpsListener {
    private final AppOpsManager mAppOpsManager;
    private Callback mCallback;
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private Function1 mTopPipActivityInfoSupplier = new PipAppOpsListener$mTopPipActivityInfoSupplier$1(PipUtils.INSTANCE);
    private final AppOpsManager.OnOpChangedListener mAppOpsChangedListener = new AppOpsManager.OnOpChangedListener() { // from class: com.android.wm.shell.common.pip.PipAppOpsListener$mAppOpsChangedListener$1
        @Override // android.app.AppOpsManager.OnOpChangedListener
        public final void onOpChanged(String str, String str2) {
            final PipAppOpsListener.Callback callback;
            try {
                Pair pair = (Pair) this.this$0.mTopPipActivityInfoSupplier.invoke(this.this$0.mContext);
                ComponentName componentName = (ComponentName) pair.first;
                if (componentName == null) {
                    return;
                }
                Integer num = (Integer) pair.second;
                PackageManager packageManager = this.this$0.mContext.getPackageManager();
                num.getClass();
                ApplicationInfo applicationInfoAsUser = packageManager.getApplicationInfoAsUser(str2, 0, num.intValue());
                if (!Intrinsics.areEqual(applicationInfoAsUser.packageName, componentName.getPackageName()) || this.this$0.mAppOpsManager.checkOpNoThrow(67, applicationInfoAsUser.uid, str2) == 0 || (callback = this.this$0.mCallback) == null) {
                    return;
                }
                this.this$0.mMainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.common.pip.PipAppOpsListener$mAppOpsChangedListener$1$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.dismissPip();
                    }
                });
            } catch (PackageManager.NameNotFoundException unused) {
                this.this$0.unregisterAppOpsListener();
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void dismissPip();
    }

    public PipAppOpsListener(Context context, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mAppOpsManager = (AppOpsManager) context.getSystemService("appops");
    }

    private final void registerAppOpsListener(String str) {
        this.mAppOpsManager.startWatchingMode(67, str, this.mAppOpsChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterAppOpsListener() {
        this.mAppOpsManager.stopWatchingMode(this.mAppOpsChangedListener);
    }

    public final void onActivityPinned(String str) {
        registerAppOpsListener(str);
    }

    public final void onActivityUnpinned() {
        unregisterAppOpsListener();
    }

    public final void setCallback(Callback callback) {
        this.mCallback = callback;
    }

    @VisibleForTesting
    public final void setTopPipActivityInfoSupplier(Function1 function1) {
        this.mTopPipActivityInfoSupplier = function1;
    }
}
