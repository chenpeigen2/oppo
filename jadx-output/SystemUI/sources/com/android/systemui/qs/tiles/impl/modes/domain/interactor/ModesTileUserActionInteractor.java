package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Intent;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesTileUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ModesTileUserActionInteractor";
    private final ModesTileDataInteractor dataInteractor;
    private final ModesDialogDelegate dialogDelegate;
    private final ModesDialogEventLogger dialogEventLogger;
    private final Intent longClickIntent = new Intent("android.settings.ZEN_MODE_SETTINGS");
    private final CoroutineContext mainContext;
    private final QSTileIntentUserInputHandler qsTileIntentUserInputHandler;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ModesTileUserActionInteractor(CoroutineContext coroutineContext, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, ModesDialogDelegate modesDialogDelegate, ZenModeInteractor zenModeInteractor, ModesTileDataInteractor modesTileDataInteractor, ModesDialogEventLogger modesDialogEventLogger) {
        this.mainContext = coroutineContext;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandler;
        this.dialogDelegate = modesDialogDelegate;
        this.zenModeInteractor = zenModeInteractor;
        this.dataInteractor = modesTileDataInteractor;
        this.dialogEventLogger = modesDialogEventLogger;
    }

    public final Intent getLongClickIntent() {
        return this.longClickIntent;
    }

    public final Object handleClick(Expandable expandable, Continuation continuation) {
        Object objShowDialog = this.dialogDelegate.showDialog(expandable, continuation);
        return objShowDialog == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowDialog : Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            Object objHandleClick = handleClick(((QSTileUserAction.Click) qSTileInput.getAction()).getExpandable(), continuation);
            if (objHandleClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objHandleClick;
            }
        } else if (action instanceof QSTileUserAction.ToggleClick) {
            Object objHandleToggleClick = handleToggleClick((ModesTileModel) qSTileInput.getData(), continuation);
            if (objHandleToggleClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objHandleToggleClick;
            }
        } else {
            if (!(action instanceof QSTileUserAction.LongClick)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            handleLongClick(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable());
        }
        return Unit.INSTANCE;
    }

    public final void handleLongClick(Expandable expandable) {
        this.qsTileIntentUserInputHandler.handle(expandable, this.longClickIntent, false);
    }

    public final Object handleToggleClick(ModesTileModel modesTileModel, Continuation continuation) {
        Object objWithContext;
        if (!modesTileModel.getActiveModes().isEmpty()) {
            ModesTileDataInteractor modesTileDataInteractor = this.dataInteractor;
            List<ModesTileModel.ActiveMode> activeModes = modesTileModel.getActiveModes();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(activeModes, 10));
            Iterator<T> it = activeModes.iterator();
            while (it.hasNext()) {
                arrayList.add(((ModesTileModel.ActiveMode) it.next()).getId());
            }
            modesTileDataInteractor.setQuickModeOverride(arrayList);
            this.zenModeInteractor.deactivateAllModes();
            return Unit.INSTANCE;
        }
        ZenMode quickMode = modesTileModel.getQuickMode();
        if (quickMode.isManualDnd() && this.zenModeInteractor.shouldAskForZenDuration(quickMode)) {
            this.dialogEventLogger.logOpenDurationDialog(quickMode);
            objWithContext = BuildersKt.withContext(this.mainContext, new ModesTileUserActionInteractor$activateMode$2(this, null), continuation);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
        } else {
            this.dialogEventLogger.logModeOn(quickMode);
            this.zenModeInteractor.activateMode(quickMode);
            objWithContext = Unit.INSTANCE;
        }
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
