package com.android.systemui.qs.tiles.impl.internet.domain.interactor;

import android.content.Intent;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetTileUserActionInteractor implements QSTileUserActionInteractor {
    private final AccessPointController accessPointController;
    private final InternetDialogManager internetDialogManager;
    private final CoroutineContext mainContext;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;

    public InternetTileUserActionInteractor(CoroutineContext coroutineContext, InternetDialogManager internetDialogManager, AccessPointController accessPointController, QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.mainContext = coroutineContext;
        this.internetDialogManager = internetDialogManager;
        this.accessPointController = accessPointController;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            Object objWithContext = BuildersKt.withContext(this.mainContext, new InternetTileUserActionInteractor$handleInput$2$1(this, qSTileInput, null), continuation);
            if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objWithContext;
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.WIFI_SETTINGS"), false);
        }
        return Unit.INSTANCE;
    }
}
