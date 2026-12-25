package com.oplus.keyguard.compat.content;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.oplus.keyguard.compat.ColorOSCompat;
import com.oplus.wrapper.content.Context;
import com.oplus.wrapper.os.UserHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CompatContext {
    public static final CompatContext INSTANCE = new CompatContext();

    static {
        ColorOSCompat.INSTANCE.getClass();
        if (ColorOSCompat.check(38, 34)) {
            String str = Context.DEVICE_STATE_SERVICE;
        }
    }

    public static final android.content.Context createPackageContextAsUser(android.content.Context context, String str, int i, int i2) {
        ColorOSCompat.INSTANCE.getClass();
        if (ColorOSCompat.check(37, 7)) {
            android.content.Context contextCreatePackageContextAsUser = Context.createPackageContextAsUser(context, str, i, UserHandle.of(i2));
            contextCreatePackageContextAsUser.getClass();
            return contextCreatePackageContextAsUser;
        }
        android.content.Context contextCreatePackageContextAsUser2 = new Context(context).createPackageContextAsUser(str, i, UserHandle.of(i2));
        contextCreatePackageContextAsUser2.getClass();
        return contextCreatePackageContextAsUser2;
    }

    public static final int getUserId(android.content.Context context) {
        ColorOSCompat.INSTANCE.getClass();
        return ColorOSCompat.check(38, 30) ? Context.getUserId(context) : context.getUserId();
    }

    public static final Intent registerReceiverAsUser(android.content.Context context, BroadcastReceiver broadcastReceiver, int i, IntentFilter intentFilter, String str, Handler handler) {
        ColorOSCompat.INSTANCE.getClass();
        return ColorOSCompat.check(37, 7) ? Context.registerReceiverAsUser(context, broadcastReceiver, UserHandle.of(i), intentFilter, str, handler) : new Context(context).registerReceiverAsUser(broadcastReceiver, UserHandle.of(i), intentFilter, str, handler);
    }
}
