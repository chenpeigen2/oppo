package com.oplus.systemui.qs.tileex;

import android.os.Bundle;
import android.os.customize.OplusCustomizeCommonManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MicrophoneToggleTileEx extends QSTileExImpl {
    public static final Companion Companion = new Companion();
    private static final String MIC_PERMISSION_POLICY = "MIC_PERMISSION_POLICY";
    private final Lazy customizeCommonManager$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MicrophoneToggleTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
        MicrophoneToggleTileEx$$ExternalSyntheticLambda0 microphoneToggleTileEx$$ExternalSyntheticLambda0 = new MicrophoneToggleTileEx$$ExternalSyntheticLambda0();
        microphoneToggleTileEx$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.customizeCommonManager$delegate = LazyKt__LazyJVMKt.lazy(microphoneToggleTileEx$$ExternalSyntheticLambda0);
    }

    private final OplusCustomizeCommonManager getCustomizeCommonManager() {
        return (OplusCustomizeCommonManager) this.customizeCommonManager$delegate.getValue();
    }

    private final int getMicPermissionPolicy() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(getCustomizeCommonManager().getPolicy(18012, new Bundle()).getInt(MIC_PERMISSION_POLICY, -1)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, getTAG(), FileProvider$$ExternalSyntheticOutline0.m("getMicPermissionPolicy: exception due to ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = -1;
        }
        return ((Number) objM10817constructorimpl).intValue();
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isClickForbidden() {
        Object objM10817constructorimpl;
        try {
            int micPermissionPolicy = getMicPermissionPolicy();
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(micPermissionPolicy == 2 || micPermissionPolicy == 3));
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

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isTileDisable() {
        return getMicPermissionPolicy() == 3;
    }
}
