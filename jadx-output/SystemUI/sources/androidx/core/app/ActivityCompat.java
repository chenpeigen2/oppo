package androidx.core.app;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.core.content.res.ResourcesCompat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ActivityCompat {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface PermissionCompatDelegate {
    }

    public static ColorStateList getColorStateList(int i, Context context) {
        return ResourcesCompat.getColorStateList(context.getTheme(), context.getResources(), i);
    }

    public static PermissionCompatDelegate getPermissionCompatDelegate() {
        return null;
    }

    public static void setPermissionCompatDelegate(PermissionCompatDelegate permissionCompatDelegate) {
    }
}
