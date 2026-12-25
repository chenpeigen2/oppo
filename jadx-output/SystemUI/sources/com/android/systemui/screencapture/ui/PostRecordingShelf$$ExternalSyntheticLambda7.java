package com.android.systemui.screencapture.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingImmediateVideoViewModel;
import com.android.systemui.screencapture.ui.PostRecordingShelf;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordingShelf$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ PostRecordingActionsViewModel f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ PostRecordingShelf f$2;
    public /* synthetic */ PostRecordingImmediateVideoViewModel f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PostRecordingActionsViewModel postRecordingActionsViewModel = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        PostRecordingShelf postRecordingShelf = this.f$2;
        PostRecordingImmediateVideoViewModel postRecordingImmediateVideoViewModel = this.f$3;
        MutableState mutableState = this.f$4;
        PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
        PostRecordingShelf$DialogContent$actionButtonItems$1$1$3$1 postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1 = new PostRecordingShelf$DialogContent$actionButtonItems$1$1$3$1();
        postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1.$coroutineScope = coroutineScope;
        postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1.this$0 = postRecordingShelf;
        postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1.$actionsViewModel = postRecordingActionsViewModel;
        postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1.$videoViewModel = postRecordingImmediateVideoViewModel;
        postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1.$isConfirmDeletionDialogShowing$delegate = mutableState;
        VarHandle.storeStoreFence();
        postRecordingActionsViewModel.executeDismissingKeyguard(postRecordingShelf$DialogContent$actionButtonItems$1$1$3$1);
        return Unit.INSTANCE;
    }
}
