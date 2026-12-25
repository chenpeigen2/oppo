package com.android.systemui.qs.tiles.impl.flashlight.ui.mapper;

import android.content.res.Resources;
import android.widget.Button;
import android.widget.Switch;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.flashlight.shared.model.FlashlightModel$Unavailable$Permanently$NotSupported;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightTileMapper implements QSTileDataToStateMapper {
    private final FlashlightLogger logger;
    private final Resources res;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$aAcrCRGdKSR3zOXWoNHU9dWyAYY(FlashlightModel flashlightModel, FlashlightTileMapper flashlightTileMapper, QSTileState.Builder builder) {
        if (flashlightModel instanceof FlashlightModel.Available.Binary) {
            flashlightTileMapper.buildAvailableState(builder, ((FlashlightModel.Available.Binary) flashlightModel).getEnabled(), false);
        } else if (flashlightModel instanceof FlashlightModel.Available.Level) {
            flashlightTileMapper.buildAvailableState(builder, ((FlashlightModel.Available.Level) flashlightModel).getEnabled(), true);
        } else {
            if (!(flashlightModel instanceof FlashlightModel.Unavailable.Temporarily.Loading) && !Intrinsics.areEqual(flashlightModel, FlashlightModel.Unavailable.Temporarily.CameraInUse.INSTANCE) && !Intrinsics.areEqual(flashlightModel, FlashlightModel.Unavailable.Temporarily.NotFound.INSTANCE) && !Intrinsics.areEqual(flashlightModel, FlashlightModel$Unavailable$Permanently$NotSupported.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            FlashlightModel.Unavailable unavailable = (FlashlightModel.Unavailable) flashlightModel;
            if (unavailable instanceof FlashlightModel$Unavailable$Permanently$NotSupported) {
                flashlightTileMapper.logger.w("FlashlightMapper should not have received permanently unavailable state.");
            } else if (unavailable instanceof FlashlightModel.Unavailable.Temporarily.CameraInUse) {
                builder.setSecondaryLabel(flashlightTileMapper.res.getString(R.string.quick_settings_flashlight_camera_in_use));
            }
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
            builder.setIcon(new Icon.Loaded(flashlightTileMapper.res.getDrawable(R.drawable.qs_flashlight_icon_off, flashlightTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_flashlight_icon_off), 8));
            builder.setSupportedActions(SetsKt__SetsKt.emptySet());
            builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Switch.class));
        }
        builder.setContentDescription(builder.getLabel());
        builder.setStateDescription(builder.getSecondaryLabel());
        return Unit.INSTANCE;
    }

    public FlashlightTileMapper(Resources resources, Resources.Theme theme, FlashlightLogger flashlightLogger) {
        this.res = resources;
        this.theme = theme;
        this.logger = flashlightLogger;
    }

    public final void buildAvailableState(QSTileState.Builder builder, boolean z, boolean z2) {
        if (z) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setIcon(new Icon.Loaded(this.res.getDrawable(R.drawable.qs_flashlight_icon_on, this.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_flashlight_icon_on), 8));
        } else {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setIcon(new Icon.Loaded(this.res.getDrawable(R.drawable.qs_flashlight_icon_off, this.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_flashlight_icon_off), 8));
        }
        if (z2) {
            builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.TOGGLE_CLICK}));
            builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Button.class));
        } else {
            builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.CLICK));
            builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Switch.class));
        }
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, FlashlightModel flashlightModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.res;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        FlashlightTileMapper$$ExternalSyntheticLambda0 flashlightTileMapper$$ExternalSyntheticLambda0 = new FlashlightTileMapper$$ExternalSyntheticLambda0();
        flashlightTileMapper$$ExternalSyntheticLambda0.f$0 = flashlightModel;
        flashlightTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, flashlightTileMapper$$ExternalSyntheticLambda0);
    }
}
