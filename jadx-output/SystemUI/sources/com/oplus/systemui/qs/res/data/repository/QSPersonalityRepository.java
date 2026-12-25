package com.oplus.systemui.qs.res.data.repository;

import android.content.Context;
import android.graphics.Path;
import android.util.PathParser;
import android.util.SparseArray;
import com.android.systemui.R;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.coui.appcompat.COUIMaterialStateManager;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.model.ShapeConfig;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSPersonalityRepository {
    public static final Companion Companion = new Companion();
    private static final String STROKE_ENABLE_KEY = "system_material_stroke_enable";
    private static final String TAG = "QSPersonalityRepository";
    private final Context context;
    private final StateFlow couiSpotLightEnabled;
    private final ShapeConfig defaultConfig;
    private final ShapeConfig defaultMediaConfig;
    private final Flow detailPanelRadius;
    private final StateFlow featureSpotLightConfig;
    private final StateFlow isHighlightDefaultShape;
    private final Flow isOneHandedEnable;
    private final StateFlow isSupportStrokeCorner;
    private final SecureSettings secureSettings;
    private final Flow sepMediaPanelRadiusRes;
    private final Flow sepSupportFluidGlass;
    private final Flow sepSupportSpotLight;
    private final StateFlow sepSupportStrokeCorner;
    private final String settingsKey = CommonSettingsValueProxy.KEY_QS_PERSONALITY_SHAPE_TYPE;
    private final SparseArray<ShapeConfig> shapeConfigs;
    private final StateFlow shapeType;
    private final Flow stdMediaTileShapeConfig;
    private final Flow stdSupportFluidGlass;
    private final Flow stdSupportSpotLight;
    private final StateFlow stdSupportStrokeCorner;
    private final Flow stdTileShapeConfig;
    private final SystemSettings systemSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Path getPath(Context context, int i) {
            return PathParser.createPathFromPathData(context.getString(i));
        }
    }

    public QSPersonalityRepository(Context context, SystemSettings systemSettings, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor) {
        this.context = context;
        this.systemSettings = systemSettings;
        this.secureSettings = secureSettings;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new QSPersonalityRepository$couiSpotLightEnabled$1(this, null));
        QSPersonalityRepository$special$$inlined$map$1 qSPersonalityRepository$special$$inlined$map$1 = new QSPersonalityRepository$special$$inlined$map$1();
        qSPersonalityRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        qSPersonalityRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        CoroutineScope settingsScope = systemSettings.getSettingsScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        cOUIMaterialStateManager.getClass();
        this.couiSpotLightEnabled = FlowKt.stateIn(qSPersonalityRepository$special$$inlined$map$1, settingsScope, eagerly, Boolean.valueOf(!COUIMaterialStateManager.materialVersionCheck() ? false : cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release()));
        Companion companion2 = Companion;
        ShapeConfig shapeConfig = new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_circle), R.dimen.qs_hl_tile_corner_radius_circle, true, 32);
        this.defaultConfig = shapeConfig;
        this.defaultMediaConfig = shapeConfig.copy(shapeConfig.path, R.dimen.qs_hl_media_tile_corner_radius_circle, shapeConfig.stdWidth, shapeConfig.stdHeight, shapeConfig.circleShape, shapeConfig.supportSmoothRound);
        SparseArray<ShapeConfig> sparseArray = new SparseArray<>();
        sparseArray.put(0, new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_square), R.dimen.qs_hl_tile_corner_radius_square, false, 16));
        sparseArray.put(1, new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_round_rectangle), R.dimen.qs_hl_tile_corner_radius_round_rect, false, 16));
        sparseArray.put(2, shapeConfig);
        sparseArray.put(3, new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_polygon), R.dimen.qs_hl_tile_corner_radius_circle, false, 48));
        sparseArray.put(4, new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_semicircle), R.dimen.qs_hl_tile_corner_radius_semicircle, false, 48));
        sparseArray.put(5, new ShapeConfig(companion2.getPath(context, R.string.quick_settings_shape_type_flower), R.dimen.qs_hl_tile_corner_radius_square, false, 48));
        this.shapeConfigs = sparseArray;
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new QSPersonalityRepository$special$$inlined$flatMapLatest$1(this, null)), systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 2);
        this.shapeType = stateFlowStateIn;
        this.detailPanelRadius = FlowKt.flowOf(Integer.valueOf(R.dimen.qs_detail_bg_corner_radius));
        this.sepMediaPanelRadiusRes = FlowKt.flowOf(Integer.valueOf(R.dimen.oplus_qs_media_panel_bg_corner_radius));
        Flow flowMapLatest = FlowKt.mapLatest(stateFlowStateIn, new QSPersonalityRepository$stdTileShapeConfig$1(this, null));
        this.stdTileShapeConfig = flowMapLatest;
        QSPersonalityRepository$special$$inlined$map$2 qSPersonalityRepository$special$$inlined$map$2 = new QSPersonalityRepository$special$$inlined$map$2();
        qSPersonalityRepository$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(qSPersonalityRepository$special$$inlined$map$2, systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.TRUE);
        this.isHighlightDefaultShape = stateFlowStateIn2;
        this.stdMediaTileShapeConfig = FlowKt.combine(stateFlowStateIn, stateFlowStateIn2, new QSPersonalityRepository$stdMediaTileShapeConfig$1(this, null));
        this.featureSpotLightConfig = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Boolean.valueOf(FeatureOption.getEnableLightFeature())));
        Flow flowTransformLatest = FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new QSPersonalityRepository$special$$inlined$flatMapLatest$2(this, null));
        CoroutineScope settingsScope2 = systemSettings.getSettingsScope();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(flowTransformLatest, settingsScope2, sharingStartedWhileSubscribed$default, bool);
        this.isSupportStrokeCorner = stateFlowStateIn3;
        BaseQSResPool baseQSResPool = BaseQSResPool.INSTANCE;
        this.sepSupportStrokeCorner = FlowKt.stateIn(FlowKt.transformLatest(baseQSResPool.isMixColorSupport(), new QSPersonalityRepository$special$$inlined$flatMapLatest$3(this, null)), systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.stdSupportStrokeCorner = FlowKt.stateIn(FlowKt.transformLatest(baseQSResPool.isMixColorSupport(), new QSPersonalityRepository$special$$inlined$flatMapLatest$4(this, null)), systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.stdSupportSpotLight = FlowKt.transformLatest(baseQSResPool.isMixColorSupport(), new QSPersonalityRepository$special$$inlined$flatMapLatest$5(this, null));
        this.sepSupportSpotLight = FlowKt.transformLatest(baseQSResPool.isMixColorSupport(), new QSPersonalityRepository$special$$inlined$flatMapLatest$6(this, null));
        this.isOneHandedEnable = FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new QSPersonalityRepository$special$$inlined$flatMapLatest$7(this, null));
        this.sepSupportFluidGlass = FlowKt.transformLatest(stateFlowStateIn3, new QSPersonalityRepository$special$$inlined$flatMapLatest$8(3, null));
        this.stdSupportFluidGlass = FlowKt.combine(stateFlowStateIn3, flowMapLatest, new QSPersonalityRepository$stdSupportFluidGlass$1(3, null));
    }

    public static final boolean access$iSupportStrokeSettingEnabled(QSPersonalityRepository qSPersonalityRepository, int i) {
        return qSPersonalityRepository.systemSettings.getIntForUser("system_material_stroke_enable", 0, i) == 1;
    }

    public static final boolean access$isOneHandedEnabled(QSPersonalityRepository qSPersonalityRepository, int i) {
        return qSPersonalityRepository.secureSettings.getIntForUser("one_handed_mode_activated", 0, i) == 1;
    }

    public final StateFlow getCouiSpotLightEnabled() {
        return this.couiSpotLightEnabled;
    }

    public final ShapeConfig getDefaultConfig() {
        return this.defaultConfig;
    }

    public final ShapeConfig getDefaultMediaConfig() {
        return this.defaultMediaConfig;
    }

    public final Flow getDetailPanelRadius() {
        return this.detailPanelRadius;
    }

    public final StateFlow getFeatureSpotLightConfig() {
        return this.featureSpotLightConfig;
    }

    public final Flow getSepMediaPanelRadiusRes() {
        return this.sepMediaPanelRadiusRes;
    }

    public final Flow getSepSupportFluidGlass() {
        return this.sepSupportFluidGlass;
    }

    public final Flow getSepSupportSpotLight() {
        return this.sepSupportSpotLight;
    }

    public final StateFlow getSepSupportStrokeCorner() {
        return this.sepSupportStrokeCorner;
    }

    public final Flow getStdMediaTileShapeConfig() {
        return this.stdMediaTileShapeConfig;
    }

    public final Flow getStdSupportFluidGlass() {
        return this.stdSupportFluidGlass;
    }

    public final Flow getStdSupportSpotLight() {
        return this.stdSupportSpotLight;
    }

    public final StateFlow getStdSupportStrokeCorner() {
        return this.stdSupportStrokeCorner;
    }

    public final Flow getStdTileShapeConfig() {
        return this.stdTileShapeConfig;
    }

    public final StateFlow isHighlightDefaultShape() {
        return this.isHighlightDefaultShape;
    }

    public final Flow isOneHandedEnable() {
        return this.isOneHandedEnable;
    }

    public final StateFlow isSupportStrokeCorner() {
        return this.isSupportStrokeCorner;
    }

    public final void resetQSShapeType() {
        this.systemSettings.putIntForUser(this.settingsKey, 2, -2);
    }
}
