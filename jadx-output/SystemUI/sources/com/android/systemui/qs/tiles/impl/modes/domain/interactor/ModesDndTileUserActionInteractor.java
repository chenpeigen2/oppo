package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Intent;
import android.util.Log;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ModesDndTileUserActionInteractor implements QSTileUserActionInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ModesDndTileUserActionInteractor";
    private final ModesDialogDelegate dialogDelegate;
    private final ModesDialogEventLogger dialogEventLogger;
    private final CoroutineContext mainContext;
    private final QSTileIntentUserInputHandler qsTileIntentUserInputHandler;
    private final QSSettingsPackageRepository settingsPackageRepository;
    private final ZenModeInteractor zenModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor$handleClick$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDndTileUserActionInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ModesDndTileUserActionInteractor.this.dialogDelegate.makeDndDurationDialog().show();
            return Unit.INSTANCE;
        }
    }

    public ModesDndTileUserActionInteractor(CoroutineContext coroutineContext, QSTileIntentUserInputHandler qSTileIntentUserInputHandler, ModesDialogDelegate modesDialogDelegate, ZenModeInteractor zenModeInteractor, ModesDialogEventLogger modesDialogEventLogger, QSSettingsPackageRepository qSSettingsPackageRepository) {
        this.mainContext = coroutineContext;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandler;
        this.dialogDelegate = modesDialogDelegate;
        this.zenModeInteractor = zenModeInteractor;
        this.dialogEventLogger = modesDialogEventLogger;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    public final Intent getSettingsIntent() {
        ZenMode zenMode = (ZenMode) this.zenModeInteractor.m6863getDndMode().getValue();
        if (zenMode != null) {
            return new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", zenMode.getId()).setPackage(this.settingsPackageRepository.getSettingsPackageName());
        }
        Log.wtf(TAG, "No DND!?");
        return null;
    }

    public final Object handleClick(Continuation continuation) {
        ZenMode zenMode = (ZenMode) this.zenModeInteractor.m6863getDndMode().getValue();
        if (zenMode == null) {
            Log.wtf(TAG, "No DND!?");
            return Unit.INSTANCE;
        }
        if (zenMode.isActive()) {
            this.dialogEventLogger.logModeOff(zenMode);
            this.zenModeInteractor.deactivateMode(zenMode);
        } else {
            boolean zShouldAskForZenDuration = this.zenModeInteractor.shouldAskForZenDuration(zenMode);
            ModesDialogEventLogger modesDialogEventLogger = this.dialogEventLogger;
            if (zShouldAskForZenDuration) {
                modesDialogEventLogger.logOpenDurationDialog(zenMode);
                Object objWithContext = BuildersKt.withContext(this.mainContext, new AnonymousClass2(null), continuation);
                return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
            modesDialogEventLogger.logModeOn(zenMode);
            this.zenModeInteractor.activateMode(zenMode);
        }
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if ((action instanceof QSTileUserAction.Click) || (action instanceof QSTileUserAction.ToggleClick)) {
            Object objHandleClick = handleClick(continuation);
            if (objHandleClick == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objHandleClick;
            }
        } else {
            if (!(action instanceof QSTileUserAction.LongClick)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Expandable expandable = ((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable();
            Intent settingsIntent = getSettingsIntent();
            if (settingsIntent != null) {
                this.qsTileIntentUserInputHandler.handle(expandable, settingsIntent, false);
            }
        }
        return Unit.INSTANCE;
    }
}
