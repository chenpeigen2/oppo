package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import android.app.Dialog;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.saver.domain.DataSaverDialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DataSaverTileUserActionInteractor$handleInput$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSTileInput $this_with;
    int label;
    final /* synthetic */ DataSaverTileUserActionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSaverTileUserActionInteractor$handleInput$2$2(DataSaverTileUserActionInteractor dataSaverTileUserActionInteractor, QSTileInput qSTileInput, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dataSaverTileUserActionInteractor;
        this.$this_with = qSTileInput;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DataSaverTileUserActionInteractor$handleInput$2$2(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataSaverTileUserActionInteractor$handleInput$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DialogTransitionAnimator.Controller controllerDialogTransitionController;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SystemUIDialog systemUIDialogCreate = this.this$0.systemUIDialogFactory.create(this.this$0.contextInteractor.getContext(), new DataSaverDialogDelegate(this.this$0.systemUIDialogFactory, this.this$0.contextInteractor, this.this$0.backgroundContext, this.this$0.dataSaverController, this.this$0.getSharedPreferences()));
        Expandable expandable = ((QSTileUserAction.Click) this.$this_with.getAction()).getExpandable();
        if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "start_data_saver"))) == null) {
            systemUIDialogCreate.show();
        } else {
            DataSaverTileUserActionInteractor dataSaverTileUserActionInteractor = this.this$0;
            TransitionAnimator.Companion.getClass();
            DialogTransitionAnimator dialogTransitionAnimator = dataSaverTileUserActionInteractor.dialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            Boxing.boxBoolean(dialogTransitionAnimator.show((Dialog) systemUIDialogCreate, controllerDialogTransitionController, false));
        }
        return Unit.INSTANCE;
    }
}
