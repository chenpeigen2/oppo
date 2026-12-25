package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda77 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ MediaViewModel f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                int i = 2;
                Expandable expandable = this.f$0;
                MediaViewModel mediaViewModel = this.f$1;
                int i2 = this.f$2;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$3;
                ContentScope contentScope = (ContentScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    if (composer.changed(contentScope)) {
                        i = 4;
                    }
                    iIntValue |= i;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(175087611, iIntValue, -1, "com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:457)");
                    }
                    MediaKt.CardForeground(i2, 1769472 | (iIntValue & 14), composer, null, contentScope, expandable, mediaKt$rememberAnimatedColorScheme$1$1, mediaViewModel, true, false);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                Expandable expandable2 = this.f$0;
                MediaViewModel mediaViewModel2 = this.f$1;
                int i3 = 2;
                int i4 = this.f$2;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = this.f$3;
                ContentScope contentScope2 = (ContentScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    if (composer2.changed(contentScope2)) {
                        i3 = 4;
                    }
                    iIntValue2 |= i3;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1664976476, iIntValue2, -1, "com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:468)");
                    }
                    MediaKt.CardForeground(i4, 1769472 | (iIntValue2 & 14), composer2, null, contentScope2, expandable2, mediaKt$rememberAnimatedColorScheme$1$12, mediaViewModel2, true, true);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                Expandable expandable3 = this.f$0;
                MediaViewModel mediaViewModel3 = this.f$1;
                int i5 = this.f$2;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$13 = this.f$3;
                ContentScope contentScope3 = (ContentScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(contentScope3) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1352870269, iIntValue3, -1, "com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:479)");
                    }
                    MediaKt.CardForeground(i5, (iIntValue3 & 14) | 1769472, composer3, null, contentScope3, expandable3, mediaKt$rememberAnimatedColorScheme$1$13, mediaViewModel3, false, false);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
