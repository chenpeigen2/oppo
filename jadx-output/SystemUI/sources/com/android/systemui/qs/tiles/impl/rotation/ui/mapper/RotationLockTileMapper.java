package com.android.systemui.qs.tiles.impl.rotation.ui.mapper;

import android.content.res.Resources;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.rotation.domain.model.RotationLockTileModel;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.util.Utils;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RotationLockTileMapper implements QSTileDataToStateMapper {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String EMPTY_SECONDARY_STRING = "";
    private final DevicePostureController devicePostureController;
    private final DeviceStateManager deviceStateManager;
    private final Resources resources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$bTiSu0FZ4kGt0RyN1T9HGv0GlRc(RotationLockTileMapper rotationLockTileMapper, RotationLockTileModel rotationLockTileModel, QSTileState.Builder builder) {
        int i;
        builder.setLabel(rotationLockTileMapper.resources.getString(R.string.quick_settings_rotation_unlocked_label));
        builder.setContentDescription(rotationLockTileMapper.resources.getString(R.string.accessibility_quick_settings_rotation));
        if (rotationLockTileModel.isRotationLocked) {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel("");
            i = R.drawable.qs_auto_rotate_icon_off;
        } else {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            builder.setSecondaryLabel(rotationLockTileModel.isCameraRotationEnabled ? rotationLockTileMapper.resources.getString(R.string.rotation_lock_camera_rotation_on) : "");
            i = R.drawable.qs_auto_rotate_icon_on;
        }
        builder.setIcon(new Icon.Loaded(rotationLockTileMapper.resources.getDrawable(i, rotationLockTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8));
        if (Utils.isDeviceFoldable(rotationLockTileMapper.deviceStateManager)) {
            String str = rotationLockTileMapper.resources.getStringArray(R.array.tile_states_rotation)[builder.getActivationState() == QSTileState.ActivationState.ACTIVE ? (char) 2 : (char) 1];
            int devicePosture = rotationLockTileMapper.devicePostureController.getDevicePosture();
            Resources resources = rotationLockTileMapper.resources;
            String string = devicePosture == 1 ? resources.getString(R.string.quick_settings_rotation_posture_folded) : resources.getString(R.string.quick_settings_rotation_posture_unfolded);
            string.getClass();
            builder.setSecondaryLabel(rotationLockTileMapper.resources.getString(R.string.rotation_tile_with_posture_secondary_label_template, str, string));
        }
        builder.setStateDescription(builder.getSecondaryLabel());
        builder.setSideViewIcon(QSTileState.SideViewIcon.None.INSTANCE);
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public RotationLockTileMapper(Resources resources, Resources.Theme theme, DevicePostureController devicePostureController, DeviceStateManager deviceStateManager) {
        this.resources = resources;
        this.theme = theme;
        this.devicePostureController = devicePostureController;
        this.deviceStateManager = deviceStateManager;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, RotationLockTileModel rotationLockTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        RotationLockTileMapper$$ExternalSyntheticLambda0 rotationLockTileMapper$$ExternalSyntheticLambda0 = new RotationLockTileMapper$$ExternalSyntheticLambda0();
        rotationLockTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        rotationLockTileMapper$$ExternalSyntheticLambda0.f$1 = rotationLockTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, rotationLockTileMapper$$ExternalSyntheticLambda0);
    }
}
