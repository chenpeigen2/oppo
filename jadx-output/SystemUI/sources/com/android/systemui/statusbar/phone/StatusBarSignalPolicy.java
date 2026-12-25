package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.os.Handler;
import android.util.ArraySet;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarSignalPolicy implements SecurityController.SecurityControllerCallback, TunerService.Tunable, CoreStartable {
    public final AirplaneModeInteractor mAirplaneModeInteractor;
    public final Context mContext;
    public final EthernetInteractor mEthernetInteractor;
    public final Handler mHandler = Handler.getMain();
    public boolean mHideAirplane;
    public boolean mHideEthernet;
    public boolean mHideMobile;
    public final StatusBarIconController mIconController;
    public final JavaAdapter mJavaAdapter;
    public final SecurityController mSecurityController;
    public final String mSlotAirplane;
    public final String mSlotEthernet;
    public final String mSlotMobile;
    public final String mSlotVpn;
    public final TunerService mTunerService;

    public StatusBarSignalPolicy(Context context, StatusBarIconController statusBarIconController, SecurityController securityController, TunerService tunerService, JavaAdapter javaAdapter, AirplaneModeInteractor airplaneModeInteractor, EthernetInteractor ethernetInteractor) {
        this.mContext = context;
        this.mIconController = statusBarIconController;
        this.mJavaAdapter = javaAdapter;
        this.mSecurityController = securityController;
        this.mTunerService = tunerService;
        this.mAirplaneModeInteractor = airplaneModeInteractor;
        this.mEthernetInteractor = ethernetInteractor;
        this.mSlotAirplane = context.getString(17042133);
        this.mSlotMobile = context.getString(17042152);
        this.mSlotEthernet = context.getString(17042145);
        this.mSlotVpn = context.getString(17042169);
    }

    @Override // com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback
    public final void onStateChanged() {
        StatusBarSignalPolicy$$ExternalSyntheticLambda0 statusBarSignalPolicy$$ExternalSyntheticLambda0 = new StatusBarSignalPolicy$$ExternalSyntheticLambda0();
        statusBarSignalPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHandler.post(statusBarSignalPolicy$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY.equals(str)) {
            ArraySet iconHideList = StatusBarIconController.getIconHideList(this.mContext, str2);
            boolean zContains = iconHideList.contains(this.mSlotAirplane);
            boolean zContains2 = iconHideList.contains(this.mSlotMobile);
            boolean zContains3 = iconHideList.contains(this.mSlotEthernet);
            if (zContains == this.mHideAirplane && zContains2 == this.mHideMobile && zContains3 == this.mHideEthernet) {
                return;
            }
            this.mHideAirplane = zContains;
            this.mHideMobile = zContains2;
            this.mHideEthernet = zContains3;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mTunerService.addTunable(this, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
        ((SecurityControllerImpl) this.mSecurityController).addCallback(this);
        StateFlow stateFlowIsAirplaneMode = this.mAirplaneModeInteractor.isAirplaneMode();
        StatusBarSignalPolicy$$ExternalSyntheticLambda1 statusBarSignalPolicy$$ExternalSyntheticLambda1 = new StatusBarSignalPolicy$$ExternalSyntheticLambda1(0);
        statusBarSignalPolicy$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(stateFlowIsAirplaneMode, statusBarSignalPolicy$$ExternalSyntheticLambda1);
        Flow icon = this.mEthernetInteractor.getIcon();
        StatusBarSignalPolicy$$ExternalSyntheticLambda1 statusBarSignalPolicy$$ExternalSyntheticLambda12 = new StatusBarSignalPolicy$$ExternalSyntheticLambda1(1);
        statusBarSignalPolicy$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(icon, statusBarSignalPolicy$$ExternalSyntheticLambda12);
    }
}
