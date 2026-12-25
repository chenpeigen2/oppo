package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardListener$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardListener f$0;

    public /* synthetic */ ClipboardListener$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context contextCreateContextAsUser;
        int i = this.$r8$classId;
        ClipboardListener clipboardListener = this.f$0;
        switch (i) {
            case 0:
                if (clipboardListener.mClipboardManagerForUser.hasPrimaryClip()) {
                    String primaryClipSource = clipboardListener.mClipboardManagerForUser.getPrimaryClipSource();
                    ClipData primaryClip = clipboardListener.mClipboardManagerForUser.getPrimaryClip();
                    if (!ClipboardListener.shouldSuppressOverlay(primaryClip, primaryClipSource, Build.IS_EMULATOR)) {
                        int i2 = 0;
                        if (!clipboardListener.mKeyguardManagerForUser.isDeviceLocked()) {
                            try {
                                contextCreateContextAsUser = clipboardListener.mContext.createContextAsUser(clipboardListener.mUserTracker.getUserHandle(), 0);
                            } catch (IllegalStateException unused) {
                                contextCreateContextAsUser = clipboardListener.mContext;
                            }
                            int i3 = 1;
                            if (Settings.Secure.getInt(contextCreateContextAsUser.getContentResolver(), "user_setup_complete", 0) == 1 && primaryClip != null && primaryClip.getItemCount() != 0) {
                                Executor executor = clipboardListener.mMainExecutor;
                                ClipboardListener$$ExternalSyntheticLambda1 clipboardListener$$ExternalSyntheticLambda1 = new ClipboardListener$$ExternalSyntheticLambda1(i3);
                                clipboardListener$$ExternalSyntheticLambda1.f$0 = clipboardListener;
                                clipboardListener$$ExternalSyntheticLambda1.f$2 = primaryClipSource;
                                clipboardListener$$ExternalSyntheticLambda1.f$1 = primaryClip;
                                VarHandle.storeStoreFence();
                                executor.execute(clipboardListener$$ExternalSyntheticLambda1);
                                break;
                            }
                        }
                        Executor executor2 = clipboardListener.mMainExecutor;
                        ClipboardListener$$ExternalSyntheticLambda1 clipboardListener$$ExternalSyntheticLambda12 = new ClipboardListener$$ExternalSyntheticLambda1(i2);
                        clipboardListener$$ExternalSyntheticLambda12.f$0 = clipboardListener;
                        clipboardListener$$ExternalSyntheticLambda12.f$1 = primaryClip;
                        clipboardListener$$ExternalSyntheticLambda12.f$2 = primaryClipSource;
                        VarHandle.storeStoreFence();
                        executor2.execute(clipboardListener$$ExternalSyntheticLambda12);
                        break;
                    } else {
                        Log.i("ClipboardListener", "Clipboard overlay suppressed.");
                        break;
                    }
                }
                break;
            default:
                clipboardListener.mClipboardOverlay = null;
                break;
        }
    }
}
