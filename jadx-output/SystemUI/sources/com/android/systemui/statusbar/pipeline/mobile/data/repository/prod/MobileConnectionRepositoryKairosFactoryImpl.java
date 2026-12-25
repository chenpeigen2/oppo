package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.Context;
import android.telephony.TelephonyManager;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryKairosImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosFactoryImpl implements MobileConnectionsRepositoryKairosImpl.ConnectionRepoFactory {
    public static final Companion Companion = new Companion();
    private final CarrierConfigRepository carrierConfigRepo;
    private final MobileConnectionsRepositoryKairosImpl connectionsRepo;
    private final NetworkNameModel.Default defaultNetworkName;
    private final TableLogBufferFactory logFactory;
    private final CarrierMergedConnectionRepositoryKairos.Factory mergedRepoFactory;
    private final MobileConnectionRepositoryKairosImpl.Factory mobileRepoFactory;
    private final String networkNameSeparator;
    private final TelephonyManager telephonyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String tableBufferLogName(int i) {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "MobileConnectionLog[", "]");
        }
    }

    public MobileConnectionRepositoryKairosFactoryImpl(Context context, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, TableLogBufferFactory tableLogBufferFactory, CarrierConfigRepository carrierConfigRepository, TelephonyManager telephonyManager, MobileConnectionRepositoryKairosImpl.Factory factory, CarrierMergedConnectionRepositoryKairos.Factory factory2) {
        this.connectionsRepo = mobileConnectionsRepositoryKairosImpl;
        this.logFactory = tableLogBufferFactory;
        this.carrierConfigRepo = carrierConfigRepository;
        this.telephonyManager = telephonyManager;
        this.mobileRepoFactory = factory;
        this.mergedRepoFactory = factory2;
        this.networkNameSeparator = context.getString(R.string.status_bar_network_name_separator);
        this.defaultNetworkName = new NetworkNameModel.Default(context.getString(android.R.string.mobile_provisioning_apn));
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryKairosImpl.ConnectionRepoFactory
    public Function1 create(int i) {
        MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        return mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0;
    }
}
