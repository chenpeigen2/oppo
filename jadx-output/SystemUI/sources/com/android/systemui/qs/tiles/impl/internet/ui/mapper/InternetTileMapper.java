package com.android.systemui.qs.tiles.impl.internet.ui.mapper;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.widget.Switch;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.internet.domain.model.InternetTileModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.InternetTileIconModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetTileMapper implements QSTileDataToStateMapper {
    private final Context context;
    private final Handler handler;
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$EF_sKTrIIoYI95JUjnU92kJH2us(InternetTileMapper internetTileMapper, InternetTileModel internetTileModel, QSTileState.Builder builder) {
        builder.setLabel(internetTileMapper.resources.getString(R.string.quick_settings_internet_label));
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Switch.class));
        builder.setSecondaryLabel(internetTileModel.getSecondaryLabel() != null ? Text.Companion.loadText(internetTileModel.getSecondaryLabel(), internetTileMapper.context) : internetTileModel.getSecondaryTitle());
        ContentDescription.Companion companion = ContentDescription.Companion;
        builder.setStateDescription(companion.loadContentDescription(internetTileModel.getStateDescription(), internetTileMapper.context));
        builder.setContentDescription(companion.loadContentDescription(internetTileModel.getContentDescription(), internetTileMapper.context));
        InternetTileIconModel icon = internetTileModel.getIcon();
        if (icon instanceof InternetTileIconModel.ResourceId) {
            InternetTileIconModel.ResourceId resourceId = (InternetTileIconModel.ResourceId) icon;
            builder.setIcon(new Icon.Loaded(internetTileMapper.resources.getDrawable(resourceId.getResId(), internetTileMapper.theme), (ContentDescription) null, Integer.valueOf(resourceId.getResId()), 8));
        } else if (icon instanceof InternetTileIconModel.SignalLevel) {
            SignalDrawable signalDrawable = new SignalDrawable(internetTileMapper.context, internetTileMapper.handler);
            signalDrawable.setLevel(((InternetTileIconModel.SignalLevel) icon).getLevel());
            builder.setIcon(new Icon.Loaded(signalDrawable, (ContentDescription) null, (Integer) null, 12));
        } else {
            if (!(icon instanceof InternetTileIconModel.Satellite)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            InternetTileIconModel.Satellite satellite = (InternetTileIconModel.Satellite) icon;
            builder.setIcon(new Icon.Loaded(internetTileMapper.resources.getDrawable(satellite.getResourceIcon().getResId().intValue(), internetTileMapper.theme), (ContentDescription) null, satellite.getResourceIcon().getResId(), 8));
        }
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setActivationState(internetTileModel instanceof InternetTileModel.Active ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE);
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        return Unit.INSTANCE;
    }

    public InternetTileMapper(Resources resources, Resources.Theme theme, Context context, Handler handler) {
        this.resources = resources;
        this.theme = theme;
        this.context = context;
        this.handler = handler;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, InternetTileModel internetTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        InternetTileMapper$$ExternalSyntheticLambda0 internetTileMapper$$ExternalSyntheticLambda0 = new InternetTileMapper$$ExternalSyntheticLambda0();
        internetTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        internetTileMapper$$ExternalSyntheticLambda0.f$1 = internetTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, internetTileMapper$$ExternalSyntheticLambda0);
    }
}
