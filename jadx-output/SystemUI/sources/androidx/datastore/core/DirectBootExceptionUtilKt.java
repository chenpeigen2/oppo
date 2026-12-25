package androidx.datastore.core;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DirectBootExceptionUtilKt {
    private static final String TAG = "DirectBootExceptionUtil";

    public static final boolean isDeviceUnlocked(Throwable th) {
        int i;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            try {
                Parcel parcelObtain = Parcel.obtain();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d(TAG, "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            return Intrinsics.areEqual((String) method.invoke(null, "sys.user." + i + ".ce_available", "false"), "true");
        } catch (Throwable th2) {
            ExceptionsKt__ExceptionsKt.addSuppressed(th, th2);
            return false;
        }
    }

    public static final Exception wrapExceptionIfDueToDirectBoot(String str, Exception exc) {
        if (isDeviceUnlocked(exc) || str == null) {
            return exc;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return exc;
        } catch (IOException unused) {
            return new DirectBootUsageException(exc);
        } finally {
            file.delete();
        }
    }
}
