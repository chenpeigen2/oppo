package com.android.systemui.qs.tiles.impl.notes.ui.mapper;

import android.content.res.Resources;
import android.widget.Button;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.notes.domain.model.NotesTileModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotesTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$w_GBEf_1TRrUuBkdoGs4M7rtKWY(NotesTileMapper notesTileMapper, QSTileState.Builder builder) {
        builder.setIcon(new Icon.Loaded(notesTileMapper.resources.getDrawable(R.drawable.ic_qs_notes, notesTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_notes), 8));
        builder.setContentDescription(builder.getLabel());
        builder.setActivationState(QSTileState.ActivationState.INACTIVE);
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setSupportedActions(SetsKt__SetsKt.setOf((Object[]) new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK}));
        builder.setExpandedAccessibilityClass(Reflection.getOrCreateKotlinClass(Button.class));
        return Unit.INSTANCE;
    }

    public NotesTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, NotesTileModel notesTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        NotesTileMapper$$ExternalSyntheticLambda0 notesTileMapper$$ExternalSyntheticLambda0 = new NotesTileMapper$$ExternalSyntheticLambda0();
        notesTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, notesTileMapper$$ExternalSyntheticLambda0);
    }
}
