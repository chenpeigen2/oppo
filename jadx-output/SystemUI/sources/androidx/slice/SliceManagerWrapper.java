package androidx.slice;

import android.net.Uri;
import android.os.Process;
import android.os.UserHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceManagerWrapper extends SliceManager {
    public android.app.slice.SliceManager mManager;

    private int getCurrentUserId() {
        UserHandle userHandleMyUserHandle = Process.myUserHandle();
        try {
            Class[] clsArr = new Class[0];
            return ((Integer) userHandleMyUserHandle.getClass().getDeclaredMethod("getIdentifier", null).invoke(userHandleMyUserHandle, null)).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return 0;
        }
    }

    @Override // androidx.slice.SliceManager
    public List<Uri> getPinnedSlices() {
        return this.mManager.getPinnedSlices();
    }
}
