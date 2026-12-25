package com.android.systemui.qs.tiles.impl.notes.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandler;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotesTileUserActionInteractor implements QSTileUserActionInteractor {
    private final ActivityStarter activityStarter;
    private final Intent longClickIntent = NoteTaskController.Companion.createNotesRoleHolderSettingsIntent();
    private final NoteTaskController noteTaskController;
    private final PanelInteractor panelInteractor;
    private final QSTileIntentUserInputHandler qsTileIntentUserInputHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.notes.domain.interactor.NotesTileUserActionInteractor$handleClick$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotesTileUserActionInteractor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.noteTaskController.showNoteTask(NoteTaskEntryPoint.QS_NOTES_TILE);
            ((PanelInteractorImpl) this.this$0.panelInteractor).collapsePanels();
        }
    }

    public NotesTileUserActionInteractor(QSTileIntentUserInputHandler qSTileIntentUserInputHandler, PanelInteractor panelInteractor, NoteTaskController noteTaskController, ActivityStarter activityStarter) {
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandler;
        this.panelInteractor = panelInteractor;
        this.noteTaskController = noteTaskController;
        this.activityStarter = activityStarter;
    }

    public final Intent getLongClickIntent() {
        return this.longClickIntent;
    }

    public final void handleClick() {
        ActivityStarter activityStarter = this.activityStarter;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.postQSRunnableDismissingKeyguard(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction action = qSTileInput.getAction();
        if (action instanceof QSTileUserAction.Click) {
            handleClick();
        } else if (action instanceof QSTileUserAction.LongClick) {
            handleLongClick(((QSTileUserAction.LongClick) qSTileInput.getAction()).getExpandable());
        } else if (!(action instanceof QSTileUserAction.ToggleClick)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        return Unit.INSTANCE;
    }

    public final void handleLongClick(Expandable expandable) {
        this.qsTileIntentUserInputHandler.handle(expandable, this.longClickIntent, false);
    }
}
