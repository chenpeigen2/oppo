package com.oplus.systemui.qs.tileex;

import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.util.JankUtils;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RotationLockTileEx extends QSTileExImpl {
    private static final String AUTO_ROTATE_POLICY = "persist.sys.auto_rotate_policy";
    public static final Companion Companion = new Companion();
    private static final String ROTATION_LOCK_FORCE_OFF = "4";
    private static final String ROTATION_LOCK_FORCE_ON = "3";
    public final OplusDevicepolicyManager devicePolicyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RotationLockTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
        this.devicePolicyManager = OplusDevicepolicyManager.getInstance();
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isClickForbidden() {
        Object objM10817constructorimpl;
        try {
            boolean z = true;
            String data = this.devicePolicyManager.getData(AUTO_ROTATE_POLICY, 1);
            if (!"4".equals(data) && !"3".equals(data)) {
                z = false;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, getTAG(), FileProvider$$ExternalSyntheticOutline0.m("forbiddenForEnterpriseVersion: exception due to ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl, com.android.systemui.qs.tile.QSTileEx
    public final void onClick() {
        QSTileExImpl.requestUxForTileThread();
        JankUtils.rotationSwitchSceneBegin(getContext());
    }
}
