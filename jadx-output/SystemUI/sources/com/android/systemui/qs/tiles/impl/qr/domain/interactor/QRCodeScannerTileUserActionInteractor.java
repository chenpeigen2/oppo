package com.android.systemui.qs.tiles.impl.qr.domain.interactor;

import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.qr.domain.model.QRCodeScannerTileModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QRCodeScannerTileUserActionInteractor implements QSTileUserActionInteractor {
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    public QRCodeScannerTileUserActionInteractor(QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            QRCodeScannerTileModel qRCodeScannerTileModel = (QRCodeScannerTileModel) qSTileInput.getData();
            if (qRCodeScannerTileModel instanceof QRCodeScannerTileModel.Available) {
                this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), ((QRCodeScannerTileModel.Available) qSTileInput.getData()).getIntent(), true);
            } else if (!(qRCodeScannerTileModel instanceof QRCodeScannerTileModel.TemporarilyUnavailable)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        } else if (!(action instanceof QSTileUserAction.LongClick) && !(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
