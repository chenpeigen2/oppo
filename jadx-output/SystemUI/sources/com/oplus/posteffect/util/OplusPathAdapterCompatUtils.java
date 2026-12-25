package com.oplus.posteffect.util;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.graphics.OplusPathAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPathAdapterCompatUtils {
    public static final OplusPathAdapterCompatUtils INSTANCE = new OplusPathAdapterCompatUtils();
    private static final String TAG = "OplusPathAdapterCompat";

    public final boolean addSmoothRoundRect(Object obj, RectF rectF, float[] fArr, Path.Direction direction, float f) {
        try {
            OplusPathAdapter oplusPathAdapter = obj instanceof OplusPathAdapter ? (OplusPathAdapter) obj : null;
            if (oplusPathAdapter == null) {
                return false;
            }
            oplusPathAdapter.addSmoothRoundRect(rectF, fArr, direction, f);
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Exception: " + e);
            return false;
        } catch (NoClassDefFoundError unused) {
            if (Log.DEBUG) {
                Log.d(TAG, "Class not found: OplusPathAdapter");
            }
            return false;
        } catch (Throwable th) {
            Log.e(TAG, "Throwable: " + th);
            return false;
        }
    }

    public final Object create(Path path) {
        try {
            return new OplusPathAdapter(path, 1);
        } catch (Exception e) {
            Log.e(TAG, "Exception: " + e);
            return null;
        } catch (NoClassDefFoundError unused) {
            if (!Log.DEBUG) {
                return null;
            }
            Log.d(TAG, "Class not found: OplusPathAdapter");
            return null;
        } catch (Throwable th) {
            Log.e(TAG, "Throwable: " + th);
            return null;
        }
    }
}
