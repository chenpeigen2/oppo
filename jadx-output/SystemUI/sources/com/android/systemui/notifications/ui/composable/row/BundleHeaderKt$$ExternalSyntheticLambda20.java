package com.android.systemui.notifications.ui.composable.row;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda20 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ ContentScope f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        ContentScope contentScope = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1908287841, iIntValue, -1, "com.android.systemui.notifications.ui.composable.row.BundlePreviewIcons.<anonymous> (BundleHeader.kt:260)");
            }
            List listReversed = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.take(list, 3));
            Drawable drawable = (Drawable) listReversed.get(0);
            Modifier.Companion companion = Modifier.Companion;
            BundleHeader$Elements bundleHeader$Elements = BundleHeader$Elements.INSTANCE;
            BundleHeaderKt.m6161PreviewIcon6a0pyJM(drawable, SizeKt.m504size3ABfNKs(contentScope.element(companion, bundleHeader$Elements.getPreviewIcon1()), f), f2, composer, 384);
            if (listReversed.size() < 2) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            BundleHeaderKt.m6161PreviewIcon6a0pyJM((Drawable) listReversed.get(1), SizeKt.m504size3ABfNKs(contentScope.element(companion, bundleHeader$Elements.getPreviewIcon2()), f), f2, composer, 384);
            if (listReversed.size() < 3) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                return Unit.INSTANCE;
            }
            BundleHeaderKt.m6161PreviewIcon6a0pyJM((Drawable) listReversed.get(2), SizeKt.m504size3ABfNKs(contentScope.element(companion, bundleHeader$Elements.getPreviewIcon3()), f), f2, composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
