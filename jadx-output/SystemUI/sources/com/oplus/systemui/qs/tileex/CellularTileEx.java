package com.oplus.systemui.qs.tileex;

import android.content.ComponentName;
import android.os.customize.OplusCustomizeRestrictionManager;
import android.os.customize.OplusCustomizeSecurityManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.telephony.OplusTelephonyManager;
import android.telephony.SubscriptionManager;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.JankUtils;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CellularTileEx extends QSTileExImpl {
    public static final Companion Companion = new Companion();
    private final Lazy customizeRestrictionManager$delegate;
    private final Lazy customizeSecurityManager$delegate;
    public final OplusTelephonyManager oplusTelephonyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public CellularTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
        CellularTileEx$$ExternalSyntheticLambda0 cellularTileEx$$ExternalSyntheticLambda0 = new CellularTileEx$$ExternalSyntheticLambda0(0);
        cellularTileEx$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.customizeRestrictionManager$delegate = LazyKt__LazyJVMKt.lazy(cellularTileEx$$ExternalSyntheticLambda0);
        CellularTileEx$$ExternalSyntheticLambda0 cellularTileEx$$ExternalSyntheticLambda02 = new CellularTileEx$$ExternalSyntheticLambda0(1);
        cellularTileEx$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.customizeSecurityManager$delegate = LazyKt__LazyJVMKt.lazy(cellularTileEx$$ExternalSyntheticLambda02);
        this.oplusTelephonyManager = OplusTelephonyManager.getInstance(getContext());
    }

    private final OplusCustomizeRestrictionManager getCustomizeRestrictionManager() {
        return (OplusCustomizeRestrictionManager) this.customizeRestrictionManager$delegate.getValue();
    }

    private final OplusCustomizeSecurityManager getCustomizeSecurityManager() {
        return (OplusCustomizeSecurityManager) this.customizeSecurityManager$delegate.getValue();
    }

    public final int getMobileCommSettings(String str) {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(getCustomizeSecurityManager().getMobileCommSettings((ComponentName) null, str, "BLOCK").getInt("BLOCK", -1)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_QS, getTAG(), FileProvider$$ExternalSyntheticOutline0.m("getMobileCommSettings: fail due to ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = -1;
        }
        return ((Number) objM10817constructorimpl).intValue();
    }

    public final int getSlotState(ComponentName componentName) {
        boolean[] simInsertedStatus = OplusQSCarrierTextController.getSimInsertedStatus();
        int slot2DataConnectivityDisabled = -1;
        if (!simInsertedStatus[0] && !simInsertedStatus[1]) {
            return -1;
        }
        int phoneId = SubscriptionManager.getPhoneId(SubscriptionManager.getDefaultDataSubscriptionId());
        if (phoneId == 0) {
            slot2DataConnectivityDisabled = getCustomizeRestrictionManager().getSlot1DataConnectivityDisabled(componentName);
        } else if (1 == phoneId) {
            slot2DataConnectivityDisabled = getCustomizeRestrictionManager().getSlot2DataConnectivityDisabled(componentName);
        }
        if (this.oplusTelephonyManager.getCardType(phoneId) == 1) {
            if (getMobileCommSettings("CT-DATA") == 2) {
                return 1;
            }
            if (getMobileCommSettings("CT-DATA") == 0) {
                return 0;
            }
        } else if (getMobileCommSettings("NCT-DATA") == 0) {
            return 0;
        }
        return slot2DataConnectivityDisabled;
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isClickForbidden() {
        Object objM10817constructorimpl;
        int slotState;
        try {
            int mobileDataMode = getCustomizeRestrictionManager().getMobileDataMode(getComponentName());
            boolean z = true;
            if (mobileDataMode != 0 && mobileDataMode != 1 && (slotState = getSlotState(getComponentName())) != 0 && slotState != 1) {
                z = false;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, getTAG(), FileProvider$$ExternalSyntheticOutline0.m("forbiddenForEnterpriseVersion: e=", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        Boolean bool = Boolean.FALSE;
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = bool;
        }
        return ((Boolean) objM10817constructorimpl).booleanValue();
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isTileDisable() {
        Object objM10817constructorimpl;
        try {
            boolean z = true;
            if (getCustomizeRestrictionManager().getMobileDataMode(getComponentName()) != 0 && getSlotState(getComponentName()) != 0) {
                z = false;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, getTAG(), FileProvider$$ExternalSyntheticOutline0.m("isTileDisable: exception due to ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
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
        JankUtils.cellularSwitchSceneBegin(getContext());
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public void resetIconForDisable(QSTile.State state) {
        super.resetIconForDisable(state);
        state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_data_unavailable);
    }
}
