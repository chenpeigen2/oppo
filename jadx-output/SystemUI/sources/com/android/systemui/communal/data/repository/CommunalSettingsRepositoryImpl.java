package com.android.systemui.communal.data.repository;

import android.R;
import android.app.admin.DevicePolicyManager;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.shared.model.WhenToStartHub;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class CommunalSettingsRepositoryImpl implements CommunalSettingsRepository {
    public static final Companion Companion = new Companion();
    public static final String GLANCEABLE_HUB_BACKGROUND_SETTING = "glanceable_hub_background";
    private final MutableStateFlow _suppressionReasons;
    private final CoroutineDispatcher bgDispatcher;
    private final BroadcastDispatcher broadcastDispatcher;
    private final CommunalBackgroundType defaultBackgroundType;
    private final DevicePolicyManager devicePolicyManager;
    private final FeatureFlagsClassic featureFlagsClassic;
    private final Lazy hubEnabledByUserDefault$delegate;
    private final Resources resources;
    private final SecureSettingsRepository secureSettingsRepository;
    private final Lazy whenToStartHubByDefault$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public static int $r8$lambda$gMEJsvbnvqrCR4Bnu9ZXumKmUqM(CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl) {
        return communalSettingsRepositoryImpl.resources.getBoolean(R.bool.config_noHomeScreen) ? 1 : 0;
    }

    public CommunalSettingsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, Resources resources, FeatureFlagsClassic featureFlagsClassic, SecureSettingsRepository secureSettingsRepository, BroadcastDispatcher broadcastDispatcher, DevicePolicyManager devicePolicyManager, CommunalBackgroundType communalBackgroundType) {
        this.bgDispatcher = coroutineDispatcher;
        this.resources = resources;
        this.featureFlagsClassic = featureFlagsClassic;
        this.secureSettingsRepository = secureSettingsRepository;
        this.broadcastDispatcher = broadcastDispatcher;
        this.devicePolicyManager = devicePolicyManager;
        this.defaultBackgroundType = communalBackgroundType;
        CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 communalSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0(0);
        communalSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.whenToStartHubByDefault$delegate = LazyKt__LazyJVMKt.lazy(communalSettingsRepositoryImpl$$ExternalSyntheticLambda0);
        CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 communalSettingsRepositoryImpl$$ExternalSyntheticLambda02 = new CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0(1);
        communalSettingsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.hubEnabledByUserDefault$delegate = LazyKt__LazyJVMKt.lazy(communalSettingsRepositoryImpl$$ExternalSyntheticLambda02);
        this._suppressionReasons = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsJVMKt.listOf(new SuppressionReason.ReasonUnknown(7)));
    }

    public static final CommunalBackgroundType access$toCommunalBackgroundType(CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl, int i) {
        Object next;
        Iterator<E> it = CommunalBackgroundType.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CommunalBackgroundType) next).getValue() == i) {
                break;
            }
        }
        CommunalBackgroundType communalBackgroundType = (CommunalBackgroundType) next;
        return communalBackgroundType == null ? communalSettingsRepositoryImpl.defaultBackgroundType : communalBackgroundType;
    }

    private final int getHubEnabledByUserDefault() {
        return ((Number) this.hubEnabledByUserDefault$delegate.getValue()).intValue();
    }

    private final int getWhenToStartHubByDefault() {
        return ((Number) this.whenToStartHubByDefault$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public Flow getAllowedByDevicePolicy(UserInfo userInfo) {
        Flow flowOnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(this.broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.ALL, 0, (String) null, 12), new CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$emitOnStart$1(2, null));
        CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1 communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1();
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.this$0 = this;
        communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1.$user$inlined = userInfo;
        VarHandle.storeStoreFence();
        return communalSettingsRepositoryImpl$getAllowedByDevicePolicy$$inlined$map$1;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public Flow getBackground() {
        Flow flowIntSetting = this.secureSettingsRepository.intSetting(GLANCEABLE_HUB_BACKGROUND_SETTING, this.defaultBackgroundType.getValue());
        CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1 communalSettingsRepositoryImpl$getBackground$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1(0);
        communalSettingsRepositoryImpl$getBackground$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        communalSettingsRepositoryImpl$getBackground$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(communalSettingsRepositoryImpl$getBackground$$inlined$map$1, this.bgDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public boolean getFlagEnabled() {
        return getV2FlagEnabled() || this.featureFlagsClassic.isEnabled(Flags.COMMUNAL_SERVICE_ENABLED);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public Flow getSettingEnabledByUser() {
        Flow flowIntSetting = this.secureSettingsRepository.intSetting("glanceable_hub_enabled", getHubEnabledByUserDefault());
        CommunalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1 communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1();
        communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1, this.bgDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public boolean getV2FlagEnabled() {
        return this.resources.getBoolean(R.bool.config_nightDisplayAvailable);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public Flow getWhenToStartHubState() {
        if (!getV2FlagEnabled()) {
            return StateFlowKt.MutableStateFlow(WhenToStartHub.NEVER);
        }
        Flow flowIntSetting = this.secureSettingsRepository.intSetting("when_to_start_glanceable_hub", getWhenToStartHubByDefault());
        CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1 communalSettingsRepositoryImpl$getBackground$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1(1);
        communalSettingsRepositoryImpl$getBackground$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        communalSettingsRepositoryImpl$getBackground$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(communalSettingsRepositoryImpl$getBackground$$inlined$map$1, this.bgDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public Flow isEnabled(int i) {
        MutableStateFlow mutableStateFlow = this._suppressionReasons;
        CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1 communalSettingsRepositoryImpl$isEnabled$$inlined$map$1 = new CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1();
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$1.$this_unsafeTransform$inlined = mutableStateFlow;
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$1.$feature$inlined = i;
        VarHandle.storeStoreFence();
        return communalSettingsRepositoryImpl$isEnabled$$inlined$map$1;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSettingsRepository
    public void setSuppressionReasons(List<? extends SuppressionReason> list) {
        this._suppressionReasons.setValue(list);
    }
}
