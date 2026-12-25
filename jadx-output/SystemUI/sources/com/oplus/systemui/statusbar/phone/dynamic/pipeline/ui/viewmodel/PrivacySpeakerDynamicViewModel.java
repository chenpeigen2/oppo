package com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.privacyspeaker.PrivacySpeakerRepository;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.DynamicIconModel;
import com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.model.IconSource;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacySpeakerDynamicViewModel implements DynamicIconViewModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PrivacySpeakerDynamicViewModel";
    private final ConfigurationController configurationController;
    private final Flow configurationFlow;
    private final DynamicIconModel defaultIconModel;
    private final StateFlow iconModel;
    public long lastTimeStamp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PrivacySpeakerDynamicViewModel(Context context, CoroutineScope coroutineScope, PrivacySpeakerRepository privacySpeakerRepository, ConfigurationController configurationController) {
        this.configurationController = configurationController;
        this.defaultIconModel = new DynamicIconModel(1, 20, context.getResources().getString(R.string.oplus_call_privacy_protection), 3000L, new IconSource.ResourceIconSource(R.drawable.stat_high_light_privacy_call, false), context.getResources().getString(R.string.status_bar_privacy_call), context.getResources().getString(R.string.oplus_call_privacy_protection));
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new PrivacySpeakerDynamicViewModel$configurationFlow$1(this, context, null)));
        this.configurationFlow = flowDistinctUntilChanged;
        this.iconModel = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(privacySpeakerRepository.getCallPrivacyMode(), flowDistinctUntilChanged, new PrivacySpeakerDynamicViewModel$iconModel$1(this, context, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    @Override // com.oplus.systemui.statusbar.phone.dynamic.pipeline.ui.viewmodel.DynamicIconViewModel
    public StateFlow getIconModel() {
        return this.iconModel;
    }
}
