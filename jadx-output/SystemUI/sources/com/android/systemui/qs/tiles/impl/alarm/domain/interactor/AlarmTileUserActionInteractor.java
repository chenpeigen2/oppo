package com.android.systemui.qs.tiles.impl.alarm.domain.interactor;

import android.app.PendingIntent;
import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlarmTileUserActionInteractor implements QSTileUserActionInteractor {
    private final QSTileIntentUserInputHandler inputHandler;

    public AlarmTileUserActionInteractor(QSTileIntentUserInputHandler qSTileIntentUserInputHandler) {
        this.inputHandler = qSTileIntentUserInputHandler;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            if (!(qSTileInput.getData() instanceof AlarmTileModel.NextAlarmSet) || ((AlarmTileModel.NextAlarmSet) qSTileInput.getData()).getAlarmClockInfo().getShowIntent() == null) {
                this.inputHandler.handle(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), new Intent("android.intent.action.SHOW_ALARMS"), false);
            } else {
                PendingIntent showIntent = ((AlarmTileModel.NextAlarmSet) qSTileInput.getData()).getAlarmClockInfo().getShowIntent();
                QSTileIntentUserInputHandler qSTileIntentUserInputHandler = this.inputHandler;
                Expandable expandable = ((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable();
                showIntent.getClass();
                qSTileIntentUserInputHandler.handle(expandable, showIntent, true);
            }
        } else if (!(action instanceof QSTileUserAction.LongClick) && !(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
