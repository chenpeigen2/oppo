package com.oplus.systemui.qs.tileex;

import android.os.customize.OplusCustomizeConnectivityManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.util.JankUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BluetoothTileEx extends QSTileExImpl {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Lazy customizeConnectivityManager$delegate;

    public BluetoothTileEx(QSTileExParams qSTileExParams) {
        super(qSTileExParams);
        BluetoothTileEx$$ExternalSyntheticLambda0 bluetoothTileEx$$ExternalSyntheticLambda0 = new BluetoothTileEx$$ExternalSyntheticLambda0();
        bluetoothTileEx$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.customizeConnectivityManager$delegate = LazyKt__LazyJVMKt.lazy(bluetoothTileEx$$ExternalSyntheticLambda0);
    }

    private final OplusCustomizeConnectivityManager getCustomizeConnectivityManager() {
        return (OplusCustomizeConnectivityManager) this.customizeConnectivityManager$delegate.getValue();
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isClickForbidden() {
        try {
            int bluetoothPolicies = getCustomizeConnectivityManager().getBluetoothPolicies();
            return bluetoothPolicies == 0 || bluetoothPolicies == 3;
        } catch (Throwable th) {
            Object objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_QS, this.getTAG(), FileProvider$$ExternalSyntheticOutline0.m("forbiddenForEnterpriseVersion: exception due to ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
            }
            Boolean bool = Boolean.FALSE;
            if (objM10817constructorimpl instanceof Result.Failure) {
                objM10817constructorimpl = bool;
            }
            return ((Boolean) objM10817constructorimpl).booleanValue();
        }
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public final boolean isTileDisable() {
        Object objM10817constructorimpl;
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Boolean.valueOf(getCustomizeConnectivityManager().getBluetoothPolicies() == 0));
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

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public TileUiFirst newUiFirstInteractor() {
        return TileUiFirstHelper.INSTANCE;
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl, com.android.systemui.qs.tile.QSTileEx
    public final void onClick() {
        QSTileExImpl.requestUxForTileThread();
        JankUtils.bluetoothSwitchSceneBegin(getContext());
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl, com.android.systemui.qs.tile.QSTileEx
    public final void onSecondaryClick() {
        QSTileExImpl.requestUxForTileThread();
        JankUtils.bluetoothPanelSceneBegin(getContext());
    }

    @Override // com.oplus.systemui.qs.tileex.QSTileExImpl
    public void resetIconForDisable(QSTile.State state) {
        super.resetIconForDisable(state);
        state.icon = QSTileImpl.ResourceIcon.get(R.drawable.status_bar_qs_bluetooth_unavailable);
    }
}
