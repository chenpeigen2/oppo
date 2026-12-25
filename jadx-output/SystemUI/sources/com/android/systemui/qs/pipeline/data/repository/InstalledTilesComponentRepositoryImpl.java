package com.android.systemui.qs.pipeline.data.repository;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.UserHandle;
import com.android.systemui.common.data.repository.PackageChangeRepository;
import com.android.systemui.common.shared.model.PackageChangeModel;
import com.android.systemui.util.kotlin.PackageManagerExtKt;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InstalledTilesComponentRepositoryImpl implements InstalledTilesComponentRepository {
    private final CoroutineScope backgroundScope;
    private final Context context;
    private final PackageChangeRepository packageChangeRepository;
    public static final Companion Companion = new Companion();
    private static final Intent INTENT = new Intent("android.service.quicksettings.action.QS_TILE");
    private static final PackageManager.ResolveInfoFlags FLAGS = PackageManager.ResolveInfoFlags.of(786564);
    private static final PackageManager.ResolveInfoFlags OPLUS_FLAGS = PackageManager.ResolveInfoFlags.of(1074528260);
    private final Map<Integer, StateFlow> userMap = new LinkedHashMap();
    private final MutableSharedFlow reloadEvent = SharedFlowKt.MutableSharedFlow(1, 0, BufferOverflow.DROP_LATEST);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public InstalledTilesComponentRepositoryImpl(Context context, CoroutineScope coroutineScope, PackageChangeRepository packageChangeRepository) {
        this.context = context;
        this.backgroundScope = coroutineScope;
        this.packageChangeRepository = packageChangeRepository;
    }

    public static final List access$reloadComponents(InstalledTilesComponentRepositoryImpl installedTilesComponentRepositoryImpl, int i, PackageManager packageManager) {
        boolean zIsComponentActuallyEnabled;
        FeatureOption.INSTANCE.getClass();
        List listQueryIntentServicesAsUser = packageManager.queryIntentServicesAsUser(INTENT, FeatureOption.isSupportAppFrozen() ? OPLUS_FLAGS : FLAGS, i);
        ArrayList arrayList = new ArrayList();
        Iterator it = listQueryIntentServicesAsUser.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            if (serviceInfo != null) {
                arrayList.add(serviceInfo);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (Intrinsics.areEqual(((ServiceInfo) obj).permission, "android.permission.BIND_QUICK_SETTINGS_TILE")) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            try {
                zIsComponentActuallyEnabled = PackageManagerExtKt.isComponentActuallyEnabled(packageManager, (ServiceInfo) obj2);
            } catch (IllegalArgumentException unused) {
                zIsComponentActuallyEnabled = false;
            }
            if (zIsComponentActuallyEnabled) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    public final StateFlow getForUserLocked(int i) {
        Map<Integer, StateFlow> map = this.userMap;
        Integer numValueOf = Integer.valueOf(i);
        StateFlow stateFlowStateIn = map.get(numValueOf);
        if (stateFlowStateIn == null) {
            int userId = this.context.getUserId();
            Context context = this.context;
            PackageManager packageManager = userId == i ? context.getPackageManager() : context.createContextAsUser(UserHandle.of(i), 0).getPackageManager();
            Flow flowOnStart = FlowKt.onStart(FlowKt.merge(this.reloadEvent, this.packageChangeRepository.packageChanged(UserHandle.of(i))), new InstalledTilesComponentRepositoryImpl$getForUserLocked$1$1(2, null));
            InstalledTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1 installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1 = new InstalledTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1();
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.this$0 = this;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$userId$inlined = i;
            installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1.$packageManager$inlined = packageManager;
            VarHandle.storeStoreFence();
            stateFlowStateIn = FlowKt.stateIn(FlowKt.distinctUntilChanged(installedTilesComponentRepositoryImpl$getForUserLocked$lambda$5$$inlined$map$1), this.backgroundScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
            map.put(numValueOf, stateFlowStateIn);
        }
        return stateFlowStateIn;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository
    public Flow getInstalledTilesComponents(int i) {
        StateFlow forUserLocked;
        synchronized (this.userMap) {
            forUserLocked = getForUserLocked(i);
        }
        InstalledTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1 installedTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1 = new InstalledTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1();
        installedTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1.$this_unsafeTransform$inlined = forUserLocked;
        VarHandle.storeStoreFence();
        return installedTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository
    public List<ServiceInfo> getInstalledTilesServiceInfos(int i) {
        List<ServiceInfo> list;
        synchronized (this.userMap) {
            list = (List) getForUserLocked(i).getValue();
        }
        return list;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepository
    public Object reloadInstalledTilesComponent(Continuation continuation) {
        Object objEmit = this.reloadEvent.emit(PackageChangeModel.Empty.INSTANCE, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
