package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.graphics.res.AnimatedVectorPainterResources_androidKt;
import androidx.compose.animation.graphics.res.AnimatedVectorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.Dp;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.ContentDescriptionKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda40 implements Function3 {
    public /* synthetic */ MediaPlayPauseActionViewModel f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Painter painterRememberDrawablePainter;
        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = this.f$0;
        long j = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(493580811, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.PlayPauseAction.<anonymous>.<anonymous> (Media.kt:1630)");
            }
            MediaSessionState state = mediaPlayPauseActionViewModel.getState();
            if ((state instanceof MediaSessionState.Playing) || (state instanceof MediaSessionState.Paused)) {
                composer.startReplaceGroup(-1701913694);
                Icon icon = mediaPlayPauseActionViewModel.getIcon();
                String strLoad = null;
                if (icon instanceof Icon.Resource) {
                    composer.startReplaceGroup(1884766884);
                    painterRememberDrawablePainter = AnimatedVectorPainterResources_androidKt.rememberAnimatedVectorPainter(AnimatedVectorResources_androidKt.animatedVectorResource(AnimatedImageVector.Companion, ((Icon.Resource) mediaPlayPauseActionViewModel.getIcon()).getResId().intValue(), composer, 6), Intrinsics.areEqual(mediaPlayPauseActionViewModel.getState(), MediaSessionState.Playing.INSTANCE), composer, 0);
                    composer.endReplaceGroup();
                } else if (icon instanceof Icon.Loaded) {
                    composer.startReplaceGroup(1884781115);
                    painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(((Icon.Loaded) mediaPlayPauseActionViewModel.getIcon()).getDrawable(), composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (icon != null) {
                        throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1884763822);
                    }
                    composer.startReplaceGroup(-1701244622);
                    composer.endReplaceGroup();
                    painterRememberDrawablePainter = null;
                }
                if (painterRememberDrawablePainter == null) {
                    composer.startReplaceGroup(-1701167556);
                } else {
                    composer.startReplaceGroup(-1701167555);
                    Icon icon2 = mediaPlayPauseActionViewModel.getIcon();
                    ContentDescription contentDescription = icon2 != null ? icon2.getContentDescription() : null;
                    if (contentDescription == null) {
                        composer.startReplaceGroup(-1091221038);
                    } else {
                        composer.startReplaceGroup(1765914639);
                        strLoad = ContentDescriptionKt.load(contentDescription, composer, 0);
                    }
                    composer.endReplaceGroup();
                    IconKt.m1371Iconww6aTOc(painterRememberDrawablePainter, strLoad, SysuiTestTagKt.sysuiResTag(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), "actionPlayPause"), j, composer, 392, 0);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                if (!(state instanceof MediaSessionState.Buffering)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1884758732);
                }
                composer.startReplaceGroup(-1700732222);
                ProgressIndicatorKt.m1535CircularProgressIndicator4lLiAd8(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), j, 0.0f, 0L, 0, 0.0f, composer, 6, 60);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
