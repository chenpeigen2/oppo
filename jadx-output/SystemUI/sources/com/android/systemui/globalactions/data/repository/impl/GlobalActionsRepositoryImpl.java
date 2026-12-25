package com.android.systemui.globalactions.data.repository.impl;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.globalactions.data.repository.GlobalActionsRepository;
import com.android.systemui.globalactions.shared.model.GlobalActionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlobalActionsRepositoryImpl implements GlobalActionsRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "GlobalActionsRepositoryImpl";
    private final MutableStateFlow _isVisible;
    private final Context context;
    private final StateFlow isVisible;
    private final List<GlobalActionType> lockedDeviceStateBlockList;
    private final List<GlobalActionType> possibleGlobalActions;
    private final List<GlobalActionType> unprovisionedDeviceStateBlockList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public GlobalActionsRepositoryImpl(Context context) throws Resources.NotFoundException {
        this.context = context;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isVisible = MutableStateFlow;
        this.isVisible = FlowKt.asStateFlow(MutableStateFlow);
        String[] stringArray = context.getResources().getStringArray(R.array.config_minimumBrightnessCurveLux);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            GlobalActionType.Companion companion = GlobalActionType.Companion;
            str.getClass();
            GlobalActionType globalActionTypeFromConfigKey = companion.fromConfigKey(str);
            if (globalActionTypeFromConfigKey == null) {
                Log.e(TAG, "Invalid global action key in config_globalActionsList: " + str);
            }
            if (globalActionTypeFromConfigKey != null) {
                arrayList.add(globalActionTypeFromConfigKey);
            }
        }
        this.possibleGlobalActions = arrayList;
        GlobalActionType globalActionType = GlobalActionType.AIRPLANE;
        GlobalActionType globalActionType2 = GlobalActionType.BUGREPORT;
        GlobalActionType globalActionType3 = GlobalActionType.SILENT;
        GlobalActionType globalActionType4 = GlobalActionType.USERS;
        GlobalActionType globalActionType5 = GlobalActionType.LOCKDOWN;
        GlobalActionType globalActionType6 = GlobalActionType.LOCK;
        this.unprovisionedDeviceStateBlockList = CollectionsKt__CollectionsKt.listOf((Object[]) new GlobalActionType[]{globalActionType, globalActionType2, globalActionType3, globalActionType4, globalActionType5, globalActionType6, GlobalActionType.SCREENSHOT, GlobalActionType.LOGOUT, GlobalActionType.SYSTEM_UPDATE});
        this.lockedDeviceStateBlockList = CollectionsKt__CollectionsJVMKt.listOf(globalActionType6);
    }

    @Override // com.android.systemui.globalactions.data.repository.GlobalActionsRepository
    public List<GlobalActionType> getLockedDeviceStateBlockList() {
        return this.lockedDeviceStateBlockList;
    }

    @Override // com.android.systemui.globalactions.data.repository.GlobalActionsRepository
    public List<GlobalActionType> getPossibleGlobalActions() {
        return this.possibleGlobalActions;
    }

    @Override // com.android.systemui.globalactions.data.repository.GlobalActionsRepository
    public List<GlobalActionType> getUnprovisionedDeviceStateBlockList() {
        return this.unprovisionedDeviceStateBlockList;
    }

    @Override // com.android.systemui.globalactions.data.repository.GlobalActionsRepository
    public StateFlow isVisible() {
        return this.isVisible;
    }

    @Override // com.android.systemui.globalactions.data.repository.GlobalActionsRepository
    public void setVisible(boolean z) {
        this._isVisible.setValue(Boolean.valueOf(z));
    }
}
