package com.android.systemui.media.remedia.ui.compose;

import android.content.Context;
import androidx.compose.animation.core.Animatable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda39 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda39(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = (MediaPlayPauseActionViewModel) this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                Animatable animatable = (Animatable) this.f$2;
                Function0 onClick = mediaPlayPauseActionViewModel.getOnClick();
                if (onClick != null) {
                    onClick.invoke();
                    BuildersKt.launch$default(coroutineScope, null, null, new MediaKt$PlayPauseAction$2$1$1$1$1(animatable, null), 3);
                }
                return Unit.INSTANCE;
            default:
                return ((MediaViewModel.Factory) this.f$0).create((Context) this.f$1, ((MediaUiBehavior) this.f$2).getCarouselVisibility());
        }
    }
}
