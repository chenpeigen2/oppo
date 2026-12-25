package com.coe.syseffect;

import android.util.Log;
import android.view.SurfaceControl;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.oplus.vfxsdk.common.Utils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VFXMethodWrapper {
    public static final Companion Companion = new Companion();
    public static final String TAG = "VFXMethodWrapper";
    private Method mVfxMethod = getVfxMethod();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    private final Method getVfxMethod() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = SurfaceControl.Transaction.class.getDeclaredMethod("setVfxAnimation", SurfaceControl.class, List.class);
            Log.d(Utils.TAG, "VFXMethodWrapper=>find method:" + declaredMethod);
            return declaredMethod;
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("VFXMethodWrapper=>getVfxMethod error:", Utils.TAG, e);
            return null;
        }
    }

    public final boolean setVfxParams(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, List<? extends List<Float>> list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.mVfxMethod;
        if (method != null) {
            if (method != null) {
                try {
                    method.invoke(transaction, surfaceControl, list);
                } catch (Exception e) {
                    if (Utils.Companion.getDebugLog()) {
                        PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("VFXMethodWrapper=>setVfxParams:", Utils.TAG, e);
                    }
                }
            }
            transaction.apply();
            return true;
        }
        try {
            transaction.apply();
            return true;
        } catch (Exception e2) {
            if (!Utils.Companion.getDebugLog()) {
                return false;
            }
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("VFXMethodWrapper=>setVfxParams:", Utils.TAG, e2);
            return false;
        }
    }
}
