package com.android.systemui.screencapture.ui;

import android.net.Uri;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.ui.PostRecordingShelf;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordingShelf$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ PostRecordingShelf f$1;

    public /* synthetic */ PostRecordingShelf$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PostRecordingActionsViewModel postRecordingActionsViewModel = (PostRecordingActionsViewModel) this.f$0;
                PostRecordingShelf postRecordingShelf = this.f$1;
                PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
                postRecordingActionsViewModel.share();
                postRecordingShelf.hide();
                return Unit.INSTANCE;
            case 1:
                PostRecordingActionsViewModel postRecordingActionsViewModel2 = (PostRecordingActionsViewModel) this.f$0;
                PostRecordingShelf postRecordingShelf2 = this.f$1;
                PostRecordingShelf.Companion companion2 = PostRecordingShelf.Companion;
                postRecordingActionsViewModel2.startVideoActivity("android.intent.action.VIEW", null, false, "video/mp4", postRecordingActionsViewModel2.videoUri);
                postRecordingShelf2.hide();
                return Unit.INSTANCE;
            case 2:
                PostRecordingActionsViewModel postRecordingActionsViewModel3 = (PostRecordingActionsViewModel) this.f$0;
                PostRecordingShelf postRecordingShelf3 = this.f$1;
                PostRecordingShelf.Companion companion3 = PostRecordingShelf.Companion;
                Uri parentUri = postRecordingActionsViewModel3.getParentUri();
                if (parentUri != null) {
                    postRecordingActionsViewModel3.startVideoActivity("android.intent.action.VIEW", null, false, "vnd.android.document/directory", parentUri);
                }
                postRecordingShelf3.hide();
                return Unit.INSTANCE;
            default:
                PostRecordingShelf postRecordingShelf4 = this.f$1;
                return postRecordingShelf4.actionsViewModelFactory.create((Uri) this.f$0, postRecordingShelf4.display.getDisplayId());
        }
    }
}
