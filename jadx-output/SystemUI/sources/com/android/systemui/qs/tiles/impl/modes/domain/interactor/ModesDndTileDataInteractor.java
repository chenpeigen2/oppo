package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Context;
import android.os.UserHandle;
import android.text.TextUtils;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModeDescriptions;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesDndTileModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesDndTileDataInteractor implements QSTileDataInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final ZenModeDescriptions zenModeDescriptions;
    private final ZenModeInteractor zenModeInteractor;

    public ModesDndTileDataInteractor(Context context, ZenModeInteractor zenModeInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.zenModeInteractor = zenModeInteractor;
        this.bgDispatcher = coroutineDispatcher;
        this.zenModeDescriptions = new ZenModeDescriptions(context);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.FALSE);
    }

    public final ModesDndTileModel buildTileData(ZenMode zenMode) {
        return new ModesDndTileModel(zenMode.isActive(), TextUtils.nullIfEmpty(this.zenModeDescriptions.getTriggerDescription(zenMode)));
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public final Context getContext() {
        return this.context;
    }

    public final ModesDndTileModel getCurrentTileModel() {
        return buildTileData(this.zenModeInteractor.getDndMode());
    }

    public final ZenModeInteractor getZenModeInteractor() {
        return this.zenModeInteractor;
    }

    public final Flow tileData() {
        Flow flowFilterNotNull = FlowKt.filterNotNull(this.zenModeInteractor.m6863getDndMode());
        ModesDndTileDataInteractor$tileData$$inlined$map$1 modesDndTileDataInteractor$tileData$$inlined$map$1 = new ModesDndTileDataInteractor$tileData$$inlined$map$1();
        modesDndTileDataInteractor$tileData$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterNotNull;
        modesDndTileDataInteractor$tileData$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowExtKt.flowName(modesDndTileDataInteractor$tileData$$inlined$map$1, "tileData"), this.bgDispatcher));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return tileData();
    }
}
