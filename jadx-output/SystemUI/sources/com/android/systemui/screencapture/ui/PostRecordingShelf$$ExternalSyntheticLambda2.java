package com.android.systemui.screencapture.ui;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.screencapture.ui.PostRecordingShelf;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordingShelf$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ PostRecordingShelf f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ Icon f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Window f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
        this.f$0.DialogContent(this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
