package com.android.systemui.qs.tiles.impl.qr.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QRCodeScannerTileMapper implements QSTileDataToStateMapper {
    private final Resources resources;
    private final Resources.Theme theme;

    public static Unit $r8$lambda$TaU8KLf3m4hBkZDcsypDUEJ3UYw(QRCodeScannerTileMapper qRCodeScannerTileMapper, QRCodeScannerTileModel qRCodeScannerTileModel, QSTileState.Builder builder) {
        builder.setLabel(qRCodeScannerTileMapper.resources.getString(R.string.qr_code_scanner_title));
        builder.setContentDescription(builder.getLabel());
        builder.setIcon(new Icon.Loaded(qRCodeScannerTileMapper.resources.getDrawable(R.drawable.ic_qr_code_scanner, qRCodeScannerTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qr_code_scanner), 8));
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.CLICK));
        if (qRCodeScannerTileModel instanceof QRCodeScannerTileModel.Available) {
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(null);
        } else {
            if (!(qRCodeScannerTileModel instanceof QRCodeScannerTileModel.TemporarilyUnavailable)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            builder.setActivationState(QSTileState.ActivationState.UNAVAILABLE);
            builder.setSecondaryLabel(qRCodeScannerTileMapper.resources.getString(R.string.qr_code_scanner_updating_secondary_label));
        }
        return Unit.INSTANCE;
    }

    public QRCodeScannerTileMapper(Resources resources, Resources.Theme theme) {
        this.resources = resources;
        this.theme = theme;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, QRCodeScannerTileModel qRCodeScannerTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        QRCodeScannerTileMapper$$ExternalSyntheticLambda0 qRCodeScannerTileMapper$$ExternalSyntheticLambda0 = new QRCodeScannerTileMapper$$ExternalSyntheticLambda0();
        qRCodeScannerTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        qRCodeScannerTileMapper$$ExternalSyntheticLambda0.f$1 = qRCodeScannerTileModel;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, qRCodeScannerTileMapper$$ExternalSyntheticLambda0);
    }
}
