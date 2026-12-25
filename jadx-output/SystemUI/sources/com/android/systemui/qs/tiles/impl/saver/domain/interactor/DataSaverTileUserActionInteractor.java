package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.saver.domain.model.DataSaverTileModel;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DataSaverController;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DataSaverTileUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    public static final String DIALOG_SHOWN = "data_saver_dialog_shown";
    private static final String INTERACTION_JANK_TAG = "start_data_saver";
    public static final String PREFS = "data_saver";
    private final CoroutineContext backgroundContext;
    private final Context context;
    private final ShadeDialogContextInteractor contextInteractor;
    private final CoroutineContext coroutineContext;
    private final DataSaverController dataSaverController;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final QSTileIntentUserInputHandler qsTileIntentUserActionHandler;
    private final SharedPreferences sharedPreferences;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DataSaverTileUserActionInteractor(Context context, ShadeDialogContextInteractor shadeDialogContextInteractor, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, DataSaverController dataSaverController, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory, UserFileManager userFileManager) {
        this.context = context;
        this.contextInteractor = shadeDialogContextInteractor;
        this.coroutineContext = coroutineContext;
        this.backgroundContext = coroutineContext2;
        this.dataSaverController = dataSaverController;
        this.qsTileIntentUserActionHandler = qSTileIntentUserInputHandler;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.systemUIDialogFactory = factory;
        this.sharedPreferences = userFileManager.getSharedPreferences(PREFS, 0, context.getUserId());
    }

    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            boolean z = ((DataSaverTileModel) qSTileInput.getData()).isEnabled;
            if (z || this.sharedPreferences.getBoolean(DIALOG_SHOWN, false)) {
                Object objWithContext = BuildersKt.withContext(this.backgroundContext, new DataSaverTileUserActionInteractor$handleInput$2$1(this, z, null), continuation);
                if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext;
                }
            } else {
                Object objWithContext2 = BuildersKt.withContext(this.coroutineContext, new DataSaverTileUserActionInteractor$handleInput$2$2(this, qSTileInput, null), continuation);
                if (objWithContext2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objWithContext2;
                }
            }
        } else if (action instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.handle(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable(), new Intent("android.settings.DATA_SAVER_SETTINGS"), false);
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }
}
