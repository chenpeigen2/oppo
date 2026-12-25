package com.android.systemui.qs.tiles.impl.work.ui.mapper;

import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WorkModeTileMapper implements QSTileDataToStateMapper {
    private final DevicePolicyManager devicePolicyManager;
    private final Resources resources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.work.ui.mapper.WorkModeTileMapper$getTileLabel$1, reason: invalid class name */
    public final class AnonymousClass1 implements Supplier {
        public /* synthetic */ WorkModeTileMapper this$0;

        @Override // java.util.function.Supplier
        public final String get() {
            return this.this$0.resources.getString(R.string.quick_settings_work_mode_label);
        }
    }

    public static Unit $r8$lambda$NRDb1X2BaF5NsYCieOyulj820tY(WorkModeTileMapper workModeTileMapper, WorkModeTileModel workModeTileModel, QSTileState.Builder builder) {
        CharSequence tileLabel = workModeTileMapper.getTileLabel();
        tileLabel.getClass();
        builder.setLabel(tileLabel);
        builder.setContentDescription(builder.getLabel());
        boolean z = workModeTileModel instanceof WorkModeTileModel.HasActiveProfile;
        int i = (z && ((WorkModeTileModel.HasActiveProfile) workModeTileModel).isEnabled) ? R.drawable.qs_work_mode_icon_on : R.drawable.qs_work_mode_icon_off;
        builder.setIcon(new Icon.Loaded(workModeTileMapper.resources.getDrawable(i, workModeTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        if (z) {
            if (((WorkModeTileModel.HasActiveProfile) workModeTileModel).isEnabled) {
                builder.setActivationState(QSTileState.ActivationState.ACTIVE);
                builder.setSecondaryLabel("");
            } else {
                builder.setActivationState(QSTileState.ActivationState.INACTIVE);
                builder.setSecondaryLabel(workModeTileMapper.resources.getString(R.string.quick_settings_work_mode_paused_state));
            }
            builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        } else {
            if (!(workModeTileModel instanceof WorkModeTileModel.NoActiveProfile)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
            builder.setSecondaryLabel(workModeTileMapper.resources.getStringArray(R.array.tile_states_work)[0]);
            builder.setSupportedActions(SetsKt__SetsKt.emptySet());
        }
        builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
        return Unit.INSTANCE;
    }

    public WorkModeTileMapper(Resources resources, Resources.Theme theme, DevicePolicyManager devicePolicyManager) {
        this.resources = resources;
        this.theme = theme;
        this.devicePolicyManager = devicePolicyManager;
    }

    private final CharSequence getTileLabel() {
        DevicePolicyResourcesManager resources = this.devicePolicyManager.getResources();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return resources.getString("SystemUi.QS_WORK_PROFILE_LABEL", anonymousClass1);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, WorkModeTileModel workModeTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        WorkModeTileMapper$$ExternalSyntheticLambda0 workModeTileMapper$$ExternalSyntheticLambda0 = new WorkModeTileMapper$$ExternalSyntheticLambda0();
        workModeTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        workModeTileMapper$$ExternalSyntheticLambda0.f$1 = workModeTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, workModeTileMapper$$ExternalSyntheticLambda0);
    }
}
