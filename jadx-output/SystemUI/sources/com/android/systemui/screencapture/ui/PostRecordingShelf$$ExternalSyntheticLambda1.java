package com.android.systemui.screencapture.ui;

import com.android.systemui.screencapture.ui.PostRecordingShelf;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordingShelf$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PostRecordingShelf f$0;

    public /* synthetic */ PostRecordingShelf$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PostRecordingShelf postRecordingShelf = this.f$0;
        switch (i) {
            case 0:
                return PostRecordingShelf.m6625$r8$lambda$bZV_g2D_cUW6kEWiOdESfhFqi8(postRecordingShelf);
            default:
                PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
                postRecordingShelf.hide();
                return Unit.INSTANCE;
        }
    }
}
