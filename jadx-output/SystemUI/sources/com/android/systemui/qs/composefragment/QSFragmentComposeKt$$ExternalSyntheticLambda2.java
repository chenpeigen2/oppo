package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.compose.MediaPresentationStyle;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaHost f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ MediaViewModel.Factory f$3;
    public /* synthetic */ MediaPresentationStyle f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ MediaUiBehavior f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ Media.Location f$8;
    public /* synthetic */ Function0 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        MediaHost mediaHost = this.f$1;
        Modifier modifier = this.f$2;
        MediaViewModel.Factory factory = this.f$3;
        MediaPresentationStyle mediaPresentationStyle = this.f$4;
        Function0 function0 = this.f$5;
        MediaUiBehavior mediaUiBehavior = this.f$6;
        Function0 function02 = this.f$7;
        Media.Location location = this.f$8;
        Function0 function03 = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).getClass();
        QSFragmentComposeKt.MediaObject(contentScope, mediaHost, modifier, factory, mediaPresentationStyle, function0, mediaUiBehavior, function02, location, function03, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
